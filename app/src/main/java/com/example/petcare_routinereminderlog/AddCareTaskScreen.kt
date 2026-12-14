
package com.example.petcare_routinereminderlog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AddCareTaskScreen(
    petName: String,
    onSaveTask: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Feeding") }
    var frequency by remember { mutableStateOf("Daily") }

    var categoryExpanded by remember { mutableStateOf(false) }
    var frequencyExpanded by remember { mutableStateOf(false) }

    val categories = listOf(
        "Feeding",
        "Grooming",
        "Flea Treatment",
        "Medication",
        "Other"
    )

    val frequencies = listOf(
        "Daily",
        "Weekly",
        "Monthly",
        "One-time"
    )

    val cream = Color(0xFFFAF8F2)
    val sage = Color(0xFF879B80)
    val darkGreen = Color(0xFF405746)
    val beige = Color(0xFFEDE8DC)
    val charcoal = Color(0xFF303A32)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Text(
            text = "Add Care Task 🐾",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Text(
            text = "Create a care routine for $petName.",
            style = MaterialTheme.typography.bodyMedium,
            color = charcoal.copy(alpha = 0.7f)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {

                Text(
                    text = "Task Information",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Task Name") },
                    placeholder = {
                        Text("e.g. Morning Feeding")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
                )

                // CATEGORY
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Category",
                        fontWeight = FontWeight.SemiBold,
                        color = darkGreen
                    )

                    Box {
                        OutlinedButton(
                            onClick = {
                                categoryExpanded = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text(
                                text = "$category     ▼",
                                modifier = Modifier.padding(vertical = 5.dp)
                            )
                        }

                        DropdownMenu(
                            expanded = categoryExpanded,
                            onDismissRequest = {
                                categoryExpanded = false
                            }
                        ) {
                            categories.forEach { item ->
                                DropdownMenuItem(
                                    text = { Text(item) },
                                    onClick = {
                                        category = item
                                        categoryExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                // FREQUENCY
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Frequency",
                        fontWeight = FontWeight.SemiBold,
                        color = darkGreen
                    )

                    Box {
                        OutlinedButton(
                            onClick = {
                                frequencyExpanded = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text(
                                text = "$frequency     ▼",
                                modifier = Modifier.padding(vertical = 5.dp)
                            )
                        }

                        DropdownMenu(
                            expanded = frequencyExpanded,
                            onDismissRequest = {
                                frequencyExpanded = false
                            }
                        ) {
                            frequencies.forEach { item ->
                                DropdownMenuItem(
                                    text = { Text(item) },
                                    onClick = {
                                        frequency = item
                                        frequencyExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = beige
            )
        ) {
            Text(
                text = "Small daily routines make a big difference in your pet's happiness. ❤️",
                modifier = Modifier.padding(18.dp),
                color = darkGreen,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = {
                if (title.isNotBlank()) {
                    onSaveTask(
                        title.trim(),
                        category,
                        frequency
                    )
                }
            },
            enabled = title.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = darkGreen,
                disabledContainerColor = sage.copy(alpha = 0.4f)
            )
        ) {
            Text(
                text = "Save Task",
                fontWeight = FontWeight.Bold
            )
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = darkGreen
            )
        ) {
            Text("Cancel")
        }
    }
}
