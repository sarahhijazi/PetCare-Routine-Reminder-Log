
package com.example.petcare_routinereminderlog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddPetScreen(
    onSavePet: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var petName by remember { mutableStateOf("") }
    var petType by remember { mutableStateOf("Dog") }
    var petAge by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val petTypes = listOf("Dog", "Cat", "Bird", "Rabbit", "Other")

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
            text = "Add a New Pet 🐾",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Text(
            text = "Let's create a profile for your lovely companion.",
            style = MaterialTheme.typography.bodyMedium,
            color = charcoal.copy(alpha = 0.7f)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text(
                    text = "Pet Information",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                OutlinedTextField(
                    value = petName,
                    onValueChange = { petName = it },
                    label = { Text("Pet Name") },
                    placeholder = { Text("e.g. Max") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Pet Type",
                        fontWeight = FontWeight.SemiBold,
                        color = darkGreen
                    )

                    Box {
                        OutlinedButton(
                            onClick = { expanded = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = darkGreen
                            )
                        ) {
                            Text(
                                text = "$petType     ▼",
                                modifier = Modifier.padding(vertical = 5.dp)
                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            petTypes.forEach { type ->
                                DropdownMenuItem(
                                    text = { Text(type) },
                                    onClick = {
                                        petType = type
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = petAge,
                    onValueChange = { input ->
                        if (input.all { it.isDigit() }) {
                            petAge = input
                        }
                    },
                    label = { Text("Pet Age (years)") },
                    placeholder = { Text("e.g. 3") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = beige)
        ) {
            Text(
                text = "Every pet deserves love, attention, and care. ❤️",
                modifier = Modifier.padding(18.dp),
                color = darkGreen,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = {
                if (petName.isNotBlank() && petAge.isNotBlank()) {
                    onSavePet(petName.trim(), petType, petAge)
                }
            },
            enabled = petName.isNotBlank() && petAge.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = darkGreen,
                disabledContainerColor = sage.copy(alpha = 0.4f)
            )
        ) {
            Text("Save Pet", fontWeight = FontWeight.Bold)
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
