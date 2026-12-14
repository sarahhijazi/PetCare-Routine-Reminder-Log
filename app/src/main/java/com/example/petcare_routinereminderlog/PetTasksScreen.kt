
package com.example.petcare_routinereminderlog

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.petcare_routinereminderlog.data.CareTask
import com.example.petcare_routinereminderlog.data.PetPhoto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetTasksScreen(
    petName: String,
    petId: Long,
    tasks: List<CareTask>,
    photos: List<PetPhoto>,
    onAddTask: () -> Unit,
    onCompleteTask: (CareTask) -> Unit,
    onViewHistory: () -> Unit,
    onManageReminders: (CareTask) -> Unit,
    onViewVetVisits: () -> Unit,
    onViewVaccinations: () -> Unit,
    onAddPhoto: () -> Unit,
    onTakePhoto: () -> Unit,
    onDeletePhoto: (PetPhoto) -> Unit,
    onSetProfilePhoto: (PetPhoto) -> Unit,
    onBack: () -> Unit
) {
    var selectedPhoto by remember {
        mutableStateOf<PetPhoto?>(null)
    }

    val cream = Color(0xFFFAF8F2)
    val sage = Color(0xFF879B80)
    val darkGreen = Color(0xFF405746)
    val beige = Color(0xFFEDE8DC)
    val charcoal = Color(0xFF303A32)
    val softRed = Color(0xFFB45D55)

    Scaffold(
        containerColor = cream,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "$petName's Care",
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text(
                            text = "← Back",
                            color = darkGreen
                        )
                    }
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
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // PET INTRODUCTION
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = sage
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {
                        Text(
                            text = "YOUR COMPANION 🐾",
                            color = Color.White.copy(alpha = 0.85f),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Taking care of $petName",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Everything your pet needs, organized in one place.",
                            color = Color.White.copy(alpha = 0.9f),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            // PHOTO GALLERY TITLE
            item {
                Column {
                    Text(
                        text = "Photo Gallery 📸",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )

                    Text(
                        text = "Capture and keep your favorite memories.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = charcoal.copy(alpha = 0.7f)
                    )
                }
            }

            // PHOTO ACTIONS
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onAddPhoto,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = darkGreen
                        )
                    ) {
                        Text("Gallery")
                    }

                    OutlinedButton(
                        onClick = onTakePhoto,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = darkGreen
                        )
                    ) {
                        Text("Camera")
                    }
                }
            }

            // EMPTY GALLERY
            if (photos.isEmpty()) {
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
                                text = "🐾",
                                style = MaterialTheme.typography.displaySmall
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "No photos yet",
                                fontWeight = FontWeight.Bold,
                                color = darkGreen
                            )

                            Text(
                                text = "Add your first memory of $petName!",
                                color = charcoal
                            )
                        }
                    }
                }
            }

            // PHOTO CARDS
            items(
                items = photos,
                key = { it.id }
            ) { photo ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {

                        val bitmap = remember(photo.imagePath) {
                            BitmapFactory.decodeFile(photo.imagePath)
                                ?.asImageBitmap()
                        }

                        if (bitmap != null) {
                            Image(
                                bitmap = bitmap,
                                contentDescription = "Photo of $petName",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(210.dp)
                                    .clickable {
                                        selectedPhoto = photo
                                    },
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .background(beige),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Unable to display this photo.",
                                    color = charcoal
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        if (photo.isProfilePhoto) {
                            Surface(
                                color = sage.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "★ Profile Photo",
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 5.dp
                                    ),
                                    color = darkGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        TextButton(
                            onClick = {
                                selectedPhoto = photo
                            }
                        ) {
                            Text(
                                text = "View Full Photo",
                                color = darkGreen
                            )
                        }

                        if (!photo.isProfilePhoto) {
                            TextButton(
                                onClick = {
                                    onSetProfilePhoto(photo)
                                }
                            ) {
                                Text(
                                    text = "Set as Profile Photo",
                                    color = darkGreen
                                )
                            }
                        }

                        TextButton(
                            onClick = {
                                onDeletePhoto(photo)
                            }
                        ) {
                            Text(
                                text = "Delete Photo",
                                color = softRed
                            )
                        }
                    }
                }
            }

            // CARE TASK SECTION
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Care Management",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )

                    Text(
                        text = "Manage all aspects of $petName's wellbeing.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = charcoal.copy(alpha = 0.7f)
                    )

                    Button(
                        onClick = onAddTask,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = darkGreen
                        )
                    ) {
                        Text(
                            text = "+ Add Care Task",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // OTHER MANAGEMENT OPTIONS
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Pet Records",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = darkGreen
                        )

                        OutlinedButton(
                            onClick = onViewHistory,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text("Activity History")
                        }

                        OutlinedButton(
                            onClick = onViewVetVisits,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text("Vet Visits")
                        }

                        OutlinedButton(
                            onClick = onViewVaccinations,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text("Vaccination Records")
                        }
                    }
                }
            }

            // TASKS TITLE
            item {
                Column {
                    Text(
                        text = "Your Care Tasks",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )

                    Text(
                        text = "${tasks.size} task(s) for $petName",
                        style = MaterialTheme.typography.bodyMedium,
                        color = charcoal.copy(alpha = 0.7f)
                    )
                }
            }

            // EMPTY TASKS
            if (tasks.isEmpty()) {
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
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "📝",
                                style = MaterialTheme.typography.displaySmall
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "No care tasks yet",
                                fontWeight = FontWeight.Bold,
                                color = darkGreen
                            )

                            Text(
                                text = "Add a task to start organizing your pet's routine.",
                                color = charcoal
                            )
                        }
                    }
                }
            }

            // TASK CARDS
            items(tasks) { task ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = darkGreen
                        )

                        Text(
                            text = "Category: ${task.category}",
                            color = charcoal
                        )

                        Text(
                            text = "Frequency: ${task.frequency}",
                            color = charcoal
                        )

                        Surface(
                            color = if (task.isCompleted) {
                                sage.copy(alpha = 0.2f)
                            } else {
                                beige
                            },
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (task.isCompleted) {
                                    "✓ Completed"
                                } else {
                                    "○ Pending"
                                },
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 7.dp
                                ),
                                color = darkGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Button(
                            onClick = {
                                onCompleteTask(task)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            enabled = !task.isCompleted,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = darkGreen,
                                disabledContainerColor = sage.copy(alpha = 0.4f)
                            )
                        ) {
                            Text(
                                text = if (task.isCompleted) {
                                    "Completed"
                                } else {
                                    "Mark as Completed"
                                }
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                onManageReminders(task)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text("Manage Reminders")
                        }
                    }
                }
            }

            // BOTTOM BACK BUTTON
            item {
                Spacer(modifier = Modifier.height(4.dp))

                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = darkGreen
                    )
                ) {
                    Text("Back to Pets")
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    // FULL-SCREEN PHOTO VIEW
    selectedPhoto?.let { photo ->

        Dialog(
            onDismissRequest = {
                selectedPhoto = null
            }
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = cream
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    val bitmap = remember(photo.imagePath) {
                        BitmapFactory.decodeFile(photo.imagePath)
                            ?.asImageBitmap()
                    }

                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap,
                            contentDescription = "Full photo of $petName",
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 500.dp),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Text(
                            text = "Unable to display this photo.",
                            color = charcoal
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    TextButton(
                        onClick = {
                            selectedPhoto = null
                        }
                    ) {
                        Text(
                            text = "Close",
                            color = darkGreen
                        )
                    }
                }
            }
        }
    }
}
