
package com.example.petcare_routinereminderlog

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.petcare_routinereminderlog.data.Pet
import com.example.petcare_routinereminderlog.data.CareTask
import com.example.petcare_routinereminderlog.ui.ReminderScreen
import com.example.petcare_routinereminderlog.ui.theme.CatFactScreen
import java.io.File

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()
            val petViewModel: PetViewModel = viewModel()

            // NOTIFICATION PERMISSION
            val notificationPermissionLauncher =
                rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission()
                ) { }

            LaunchedEffect(Unit) {
                if (
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    ContextCompat.checkSelfPermission(
                        this@MainActivity,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) != PackageManager.PERMISSION_GRANTED
                ) {
                    notificationPermissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                    )
                }
            }

            val pets by petViewModel.allPets.collectAsStateWithLifecycle()

            var selectedPet by remember {
                mutableStateOf<Pet?>(null)
            }

            var selectedCareTask by remember {
                mutableStateOf<CareTask?>(null)
            }

            // PHOTO PICKER
            val photoPickerLauncher =
                rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.GetContent()
                ) { uri ->
                    if (uri != null && selectedPet != null) {
                        petViewModel.addPetPhoto(
                            petId = selectedPet!!.id,
                            imageUri = uri
                        )
                    }
                }

            // CAMERA URI
            var cameraImageUri by remember {
                mutableStateOf<Uri?>(null)
            }

            // CAMERA LAUNCHER
            val cameraLauncher =
                rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.TakePicture()
                ) { success ->
                    if (
                        success &&
                        cameraImageUri != null &&
                        selectedPet != null
                    ) {
                        petViewModel.addPetPhoto(
                            petId = selectedPet!!.id,
                            imageUri = cameraImageUri!!
                        )
                    }
                }

            // TAKE PHOTO
            fun takePetPhoto() {
                val pet = selectedPet ?: return

                val photoDirectory = File(
                    cacheDir,
                    "pet_photos"
                )

                if (!photoDirectory.exists()) {
                    photoDirectory.mkdirs()
                }

                val photoFile = File.createTempFile(
                    "pet_${pet.id}_",
                    ".jpg",
                    photoDirectory
                )

                val photoUri = FileProvider.getUriForFile(
                    this@MainActivity,
                    "${packageName}.fileprovider",
                    photoFile
                )

                cameraImageUri = photoUri
                cameraLauncher.launch(photoUri)
            }

            // NAVIGATION WITH VISIBLE ANIMATIONS
            NavHost(
                navController = navController,
                startDestination = "home",

                // Opening a screen
                enterTransition = {
                    fadeIn(
                        animationSpec = tween(600)
                    ) + slideInHorizontally(
                        initialOffsetX = { it },
                        animationSpec = tween(600)
                    )
                },

                // Leaving a screen
                exitTransition = {
                    fadeOut(
                        animationSpec = tween(600)
                    ) + slideOutHorizontally(
                        targetOffsetX = { -it },
                        animationSpec = tween(600)
                    )
                },

                // Returning to the previous screen
                popEnterTransition = {
                    fadeIn(
                        animationSpec = tween(600)
                    ) + slideInHorizontally(
                        initialOffsetX = { -it },
                        animationSpec = tween(600)
                    )
                },

                popExitTransition = {
                    fadeOut(
                        animationSpec = tween(600)
                    ) + slideOutHorizontally(
                        targetOffsetX = { it },
                        animationSpec = tween(600)
                    )
                }
            ) {

                // HOME
                composable("home") {
                    PetCareHomeScreen(
                        pets = pets,
                        onAddPet = {
                            navController.navigate("addPet")
                        },
                        onDeletePet = { pet ->
                            petViewModel.deletePet(pet)
                        },
                        onSelectPet = { pet ->
                            selectedPet = pet
                            navController.navigate("tasks")
                        },
                        onOpenCatFacts = {
                            navController.navigate("catFacts")
                        }
                    )
                }

                // ADD PET
                composable("addPet") {
                    AddPetScreen(
                        onSavePet = { name, type, age ->
                            val validAge = age.toIntOrNull()

                            if (
                                name.isNotBlank() &&
                                validAge != null &&
                                validAge >= 0
                            ) {
                                petViewModel.addPet(
                                    name = name.trim(),
                                    type = type,
                                    age = validAge
                                )
                                navController.popBackStack()
                            }
                        },
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }

                // CARE TASKS AND PHOTO GALLERY
                composable("tasks") {
                    selectedPet?.let { pet ->

                        val taskFlow = remember(pet.id) {
                            petViewModel.getTasksForPet(pet.id)
                        }

                        val tasks by taskFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        val photoFlow = remember(pet.id) {
                            petViewModel.getPhotosForPet(pet.id)
                        }

                        val photos by photoFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        PetTasksScreen(
                            petName = pet.name,
                            petId = pet.id,
                            tasks = tasks,
                            photos = photos,

                            onAddTask = {
                                navController.navigate("addTask")
                            },

                            onCompleteTask = { task ->
                                petViewModel.completeTask(task)
                            },

                            onViewHistory = {
                                navController.navigate("history")
                            },

                            onManageReminders = { task ->
                                selectedCareTask = task
                                navController.navigate("reminders")
                            },

                            onViewVetVisits = {
                                navController.navigate("vetVisits")
                            },

                            onViewVaccinations = {
                                navController.navigate("vaccinations")
                            },

                            onAddPhoto = {
                                photoPickerLauncher.launch("image/*")
                            },

                            onTakePhoto = {
                                takePetPhoto()
                            },

                            onDeletePhoto = { photo ->
                                petViewModel.deletePetPhoto(photo)
                            },

                            onSetProfilePhoto = { photo ->
                                petViewModel.setProfilePhoto(photo)
                            },

                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // ADD CARE TASK
                composable("addTask") {
                    selectedPet?.let { pet ->
                        AddCareTaskScreen(
                            petName = pet.name,
                            onSaveTask = { title, category, frequency ->
                                petViewModel.addTask(
                                    petId = pet.id,
                                    title = title,
                                    category = category,
                                    frequency = frequency
                                )
                                navController.popBackStack()
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // ACTIVITY HISTORY
                composable("history") {
                    selectedPet?.let { pet ->

                        val historyFlow = remember(pet.id) {
                            petViewModel.getActivityHistory(pet.id)
                        }

                        val historyLogs by historyFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        ActivityHistoryScreen(
                            petName = pet.name,
                            logs = historyLogs,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // VET VISITS
                composable("vetVisits") {
                    selectedPet?.let { pet ->

                        val vetVisitsFlow = remember(pet.id) {
                            petViewModel.getVetVisitsForPet(pet.id)
                        }

                        val vetVisits by vetVisitsFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        VetVisitsScreen(
                            petName = pet.name,
                            visits = vetVisits,
                            onAddVisit = {
                                    veterinarianName,
                                    appointmentDateTime,
                                    notes ->

                                petViewModel.addVetVisit(
                                    petId = pet.id,
                                    veterinarianName = veterinarianName,
                                    appointmentDateTime = appointmentDateTime,
                                    notes = notes
                                )

                                ReminderScheduler.scheduleVetVisitReminder(
                                    context = this@MainActivity,
                                    petId = pet.id,
                                    petName = pet.name,
                                    veterinarianName = veterinarianName,
                                    appointmentDateTime = appointmentDateTime
                                )
                            },
                            onDeleteVisit = { visit ->
                                petViewModel.deleteVetVisit(visit)
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // VACCINATIONS
                composable("vaccinations") {
                    selectedPet?.let { pet ->

                        val vaccinationFlow = remember(pet.id) {
                            petViewModel.getVaccinationsForPet(pet.id)
                        }

                        val vaccinationRecords by vaccinationFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        VaccinationScreen(
                            petName = pet.name,
                            records = vaccinationRecords,
                            onAddVaccination = {
                                    vaccineName,
                                    vaccinationDate,
                                    nextDueDate ->

                                petViewModel.addVaccination(
                                    petId = pet.id,
                                    vaccineName = vaccineName,
                                    vaccinationDate = vaccinationDate,
                                    nextDueDate = nextDueDate
                                )
                            },
                            onDeleteVaccination = { record ->
                                petViewModel.deleteVaccination(record)
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // REMINDERS
                composable("reminders") {
                    selectedCareTask?.let { task ->

                        val reminderFlow = remember(task.id) {
                            petViewModel.getRemindersForTask(task.id)
                        }

                        val reminders by reminderFlow.collectAsStateWithLifecycle(
                            initialValue = emptyList()
                        )

                        ReminderScreen(
                            taskTitle = task.title,
                            reminders = reminders,
                            onAddReminder = { dateTime ->
                                petViewModel.addReminder(
                                    careTaskId = task.id,
                                    reminderDateTime = dateTime
                                )

                                ReminderScheduler.scheduleReminder(
                                    context = this@MainActivity,
                                    careTaskId = task.id,
                                    taskTitle = task.title,
                                    reminderDateTime = dateTime
                                )
                            },
                            onDeleteReminder = { reminder ->
                                ReminderScheduler.cancelReminder(
                                    context = this@MainActivity,
                                    careTaskId = reminder.careTaskId,
                                    reminderDateTime = reminder.reminderDateTime
                                )
                                petViewModel.deleteReminder(reminder)
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }

                // CAT FACTS
                composable("catFacts") {
                    CatFactScreen(
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}

// HOME SCREEN
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetCareHomeScreen(
    pets: List<Pet>,
    onAddPet: () -> Unit,
    onDeletePet: (Pet) -> Unit,
    onSelectPet: (Pet) -> Unit,
    onOpenCatFacts: () -> Unit
) {
    val cream = Color(0xFFFAF8F2)
    val sage = Color(0xFF879B80)
    val darkGreen = Color(0xFF405746)
    val beige = Color(0xFFEDE8DC)
    val charcoal = Color(0xFF303A32)

    Scaffold(
        containerColor = cream,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "🐾 PetCare",
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = cream
                )
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(cream),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = sage
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = "WELCOME TO PETCARE",
                            color = Color.White.copy(alpha = 0.85f),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Your Pets,\nYour Care! 🐾",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Everything your furry friends need, all in one place.",
                            color = Color.White.copy(alpha = 0.9f),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Quick Actions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onAddPet,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = darkGreen
                        )
                    ) {
                        Text("＋ Add a Pet")
                    }

                    OutlinedButton(
                        onClick = onOpenCatFacts,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = darkGreen
                        )
                    ) {
                        Text("🐱 Cat Facts")
                    }
                }
            }

            item {
                Text(
                    text = "My Pets",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                Text(
                    text = "Your lovely companions",
                    style = MaterialTheme.typography.bodyMedium,
                    color = charcoal.copy(alpha = 0.65f)
                )
            }

            if (pets.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = beige
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "🐾",
                                style = MaterialTheme.typography.displayMedium
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "No pets yet!",
                                fontWeight = FontWeight.Bold,
                                color = darkGreen
                            )

                            Text(
                                text = "Add your first pet to get started.",
                                color = charcoal
                            )
                        }
                    }
                }
            }

            items(pets, key = { it.id }) { pet ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectPet(pet) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🐾",
                                style = MaterialTheme.typography.headlineMedium
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = pet.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = darkGreen
                                )

                                Text(
                                    text = pet.type,
                                    color = charcoal.copy(alpha = 0.7f)
                                )
                            }

                            Text(
                                text = "${pet.age} years",
                                color = darkGreen,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        HorizontalDivider(color = beige)

                        TextButton(
                            onClick = { onDeletePet(pet) },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text(
                                text = "Delete Pet",
                                color = Color(0xFFB45D55)
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Made with love for your pets ❤️",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = charcoal.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
