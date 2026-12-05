package com.example.petcare_routinereminderlog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcare_routinereminderlog.data.CareTask

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetTasksScreen(
    petName: String,
    tasks: List<CareTask>,
    onAddTask: () -> Unit,
    onCompleteTask: (CareTask) -> Unit,
    onViewHistory: () -> Unit,
    onManageReminders: (CareTask) -> Unit,
    onViewVetVisits: () -> Unit,
    onViewVaccinations: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("$petName's Care Tasks") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            item {
                Button(
                    onClick = onAddTask,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Care Task")
                }

                OutlinedButton(
                    onClick = onViewHistory,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("View Activity History")
                }

                OutlinedButton(
                    onClick = onViewVetVisits,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Vet Visits")
                }

                OutlinedButton(
                    onClick = onViewVaccinations,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Vaccination Records")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Your Care Tasks",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            if (tasks.isEmpty()) {
                item {
                    Text("No care tasks added yet.")
                }
            }

            items(tasks) { task ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text("Category: ${task.category}")
                        Text("Frequency: ${task.frequency}")

                        Text(
                            text = if (task.isCompleted) {
                                "Status: Completed"
                            } else {
                                "Status: Pending"
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = { onCompleteTask(task) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !task.isCompleted
                        ) {
                            Text(
                                if (task.isCompleted) {
                                    "Completed"
                                } else {
                                    "Mark as Completed"
                                }
                            )
                        }

                        OutlinedButton(
                            onClick = { onManageReminders(task) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Manage Reminders")
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Back to Pets")
                }
            }
        }
    }
}