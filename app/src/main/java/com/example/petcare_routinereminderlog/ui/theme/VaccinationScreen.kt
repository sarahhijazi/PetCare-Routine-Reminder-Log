
package com.example.petcare_routinereminderlog

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.petcare_routinereminderlog.data.VaccinationRecord
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun VaccinationScreen(
    petName: String,
    records: List<VaccinationRecord>,
    onAddVaccination: (String, Long, Long?) -> Unit,
    onDeleteVaccination: (VaccinationRecord) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var vaccineName by remember { mutableStateOf("") }

    var vaccinationDate by remember {
        mutableLongStateOf(System.currentTimeMillis())
    }

    var nextDueDate by remember {
        mutableStateOf<Long?>(null)
    }

    val dateFormat = SimpleDateFormat(
        "MMM dd, yyyy",
        Locale.getDefault()
    )

    fun showDatePicker(
        initialDate: Long,
        onDateSelected: (Long) -> Unit
    ) {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = initialDate
        }

        DatePickerDialog(
            context,
            { _, year, month, day ->
                val updated = Calendar.getInstance().apply {
                    timeInMillis = initialDate
                    set(Calendar.YEAR, year)
                    set(Calendar.MONTH, month)
                    set(Calendar.DAY_OF_MONTH, day)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }

                onDateSelected(updated.timeInMillis)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Vaccination Records",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Pet: $petName")

        OutlinedTextField(
            value = vaccineName,
            onValueChange = { vaccineName = it },
            label = { Text("Vaccine Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                showDatePicker(vaccinationDate) {
                    vaccinationDate = it
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Vaccination Date: ${
                    dateFormat.format(Date(vaccinationDate))
                }"
            )
        }

        Button(
            onClick = {
                showDatePicker(nextDueDate ?: vaccinationDate) {
                    nextDueDate = it
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                nextDueDate?.let {
                    "Next Due Date: ${dateFormat.format(Date(it))}"
                } ?: "Choose Next Due Date (Optional)"
            )
        }

        if (nextDueDate != null) {
            TextButton(
                onClick = { nextDueDate = null }
            ) {
                Text("Clear Next Due Date")
            }
        }

        Button(
            onClick = {
                onAddVaccination(
                    vaccineName.trim(),
                    vaccinationDate,
                    nextDueDate
                )

                vaccineName = ""
                vaccinationDate = System.currentTimeMillis()
                nextDueDate = null
            },
            enabled = vaccineName.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Vaccination")
        }

        HorizontalDivider()

        Text(
            text = "Vaccination History",
            style = MaterialTheme.typography.titleLarge
        )

        if (records.isEmpty()) {
            Text("No vaccination records yet.")
        } else {
            records.forEach { record ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            record.vaccineName,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            "Vaccination Date: ${
                                dateFormat.format(Date(record.vaccinationDate))
                            }"
                        )

                        Text(
                            record.nextDueDate?.let {
                                "Next Due: ${dateFormat.format(Date(it))}"
                            } ?: "No next due date"
                        )

                        OutlinedButton(
                            onClick = {
                                onDeleteVaccination(record)
                            }
                        ) {
                            Text("Delete Record")
                        }
                    }
                }
            }
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
