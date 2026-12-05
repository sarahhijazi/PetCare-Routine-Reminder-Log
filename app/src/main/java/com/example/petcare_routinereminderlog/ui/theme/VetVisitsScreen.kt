
package com.example.petcare_routinereminderlog

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.petcare_routinereminderlog.data.VetVisit
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun VetVisitsScreen(
    petName: String,
    visits: List<VetVisit>,
    onAddVisit: (String, Long, String) -> Unit,
    onDeleteVisit: (VetVisit) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var veterinarianName by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    var selectedDateTime by remember {
        mutableLongStateOf(System.currentTimeMillis())
    }

    val calendar = Calendar.getInstance().apply {
        timeInMillis = selectedDateTime
    }

    val dateFormat = SimpleDateFormat(
        "MMM dd, yyyy",
        Locale.getDefault()
    )

    val timeFormat = SimpleDateFormat(
        "hh:mm a",
        Locale.getDefault()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Vet Visits",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Pet: $petName")

        OutlinedTextField(
            value = veterinarianName,
            onValueChange = { veterinarianName = it },
            label = { Text("Veterinarian / Clinic Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                val current = Calendar.getInstance().apply {
                    timeInMillis = selectedDateTime
                }

                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        val updated = Calendar.getInstance().apply {
                            timeInMillis = selectedDateTime
                            set(Calendar.YEAR, year)
                            set(Calendar.MONTH, month)
                            set(Calendar.DAY_OF_MONTH, day)
                        }
                        selectedDateTime = updated.timeInMillis
                    },
                    current.get(Calendar.YEAR),
                    current.get(Calendar.MONTH),
                    current.get(Calendar.DAY_OF_MONTH)
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Date: ${dateFormat.format(Date(selectedDateTime))}")
        }

        Button(
            onClick = {
                val current = Calendar.getInstance().apply {
                    timeInMillis = selectedDateTime
                }

                TimePickerDialog(
                    context,
                    { _, hour, minute ->
                        val updated = Calendar.getInstance().apply {
                            timeInMillis = selectedDateTime
                            set(Calendar.HOUR_OF_DAY, hour)
                            set(Calendar.MINUTE, minute)
                            set(Calendar.SECOND, 0)
                            set(Calendar.MILLISECOND, 0)
                        }
                        selectedDateTime = updated.timeInMillis
                    },
                    current.get(Calendar.HOUR_OF_DAY),
                    current.get(Calendar.MINUTE),
                    false
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Time: ${timeFormat.format(Date(selectedDateTime))}")
        }

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Visit Notes") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        Button(
            onClick = {
                onAddVisit(
                    veterinarianName.trim(),
                    selectedDateTime,
                    notes.trim()
                )
                veterinarianName = ""
                notes = ""
            },
            enabled = veterinarianName.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Vet Visit")
        }

        HorizontalDivider()

        Text(
            text = "Visit History",
            style = MaterialTheme.typography.titleLarge
        )

        if (visits.isEmpty()) {
            Text("No vet visits recorded yet.")
        } else {
            visits.forEach { visit ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            visit.veterinarianName,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            dateFormat.format(
                                Date(visit.appointmentDateTime)
                            )
                        )

                        Text(
                            timeFormat.format(
                                Date(visit.appointmentDateTime)
                            )
                        )

                        if (visit.notes.isNotBlank()) {
                            Text("Notes: ${visit.notes}")
                        }

                        OutlinedButton(
                            onClick = { onDeleteVisit(visit) }
                        ) {
                            Text("Delete Visit")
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
