
package com.example.petcare_routinereminderlog

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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

    val dateFormat = SimpleDateFormat(
        "MMM dd, yyyy",
        Locale.getDefault()
    )

    val timeFormat = SimpleDateFormat(
        "hh:mm a",
        Locale.getDefault()
    )

    val cream = Color(0xFFFAF8F2)
    val sage = Color(0xFF879B80)
    val darkGreen = Color(0xFF405746)
    val beige = Color(0xFFEDE8DC)
    val charcoal = Color(0xFF303A32)
    val red = Color(0xFFB45D55)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // HEADER
        Text(
            text = "Vet Visits 🩺",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Text(
            text = "Keep track of ${petName}'s veterinary appointments.",
            style = MaterialTheme.typography.bodyMedium,
            color = charcoal.copy(alpha = 0.7f)
        )

        // ADD VISIT CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "New Appointment",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                OutlinedTextField(
                    value = veterinarianName,
                    onValueChange = { veterinarianName = it },
                    label = { Text("Veterinarian / Clinic Name") },
                    placeholder = { Text("Enter clinic name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
                )

                // DATE PICKER
                OutlinedButton(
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
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = darkGreen
                    )
                ) {
                    Text(
                        "📅  ${dateFormat.format(Date(selectedDateTime))}"
                    )
                }

                // TIME PICKER
                OutlinedButton(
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
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = darkGreen
                    )
                ) {
                    Text(
                        "🕒  ${timeFormat.format(Date(selectedDateTime))}"
                    )
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Visit Notes") },
                    placeholder = {
                        Text("Add details about the appointment...")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = darkGreen,
                        disabledContainerColor = sage.copy(alpha = 0.4f)
                    )
                ) {
                    Text(
                        "Save Vet Visit",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // VISIT HISTORY
        Text(
            text = "Appointment History",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        if (visits.isEmpty()) {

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
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🩺",
                        style = MaterialTheme.typography.displaySmall
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "No appointments yet",
                        fontWeight = FontWeight.Bold,
                        color = darkGreen,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Your veterinary visits will appear here.",
                        color = charcoal,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

        } else {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                visits.forEach { visit ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {

                            Text(
                                text = visit.veterinarianName,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = darkGreen
                            )

                            HorizontalDivider(color = beige)

                            Text(
                                text = "📅  ${dateFormat.format(Date(visit.appointmentDateTime))}",
                                color = charcoal
                            )

                            Text(
                                text = "🕒  ${timeFormat.format(Date(visit.appointmentDateTime))}",
                                color = charcoal
                            )

                            if (visit.notes.isNotBlank()) {
                                Text(
                                    text = "Notes: ${visit.notes}",
                                    color = charcoal.copy(alpha = 0.8f),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            OutlinedButton(
                                onClick = { onDeleteVisit(visit) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = red
                                )
                            ) {
                                Text("Delete Visit")
                            }
                        }
                    }
                }
            }
        }

        // BACK BUTTON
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
            Text("Back to Tasks")
        }
    }
}
