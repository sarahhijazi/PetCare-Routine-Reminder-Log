
package com.example.petcare_routinereminderlog

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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

    val cream = Color(0xFFFAF8F2)
    val sage = Color(0xFF879B80)
    val darkGreen = Color(0xFF405746)
    val beige = Color(0xFFEDE8DC)
    val charcoal = Color(0xFF303A32)
    val red = Color(0xFFB45D55)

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
            .background(cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // HEADER
        Text(
            text = "Vaccination Records 💉",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Text(
            text = "Keep ${petName}'s vaccinations organized and up to date.",
            style = MaterialTheme.typography.bodyMedium,
            color = charcoal.copy(alpha = 0.7f)
        )

        // SUMMARY CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = sage
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Recorded Vaccinations",
                        color = Color.White.copy(alpha = 0.9f),
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "${records.size}",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "💉",
                    style = MaterialTheme.typography.displaySmall
                )
            }
        }

        // ADD VACCINATION FORM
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
                    text = "Add Vaccination",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                OutlinedTextField(
                    value = vaccineName,
                    onValueChange = { vaccineName = it },
                    label = { Text("Vaccine Name") },
                    placeholder = { Text("e.g. Rabies Vaccine") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = sage,
                        focusedLabelColor = darkGreen,
                        cursorColor = sage
                    )
                )

                // VACCINATION DATE
                OutlinedButton(
                    onClick = {
                        showDatePicker(vaccinationDate) {
                            vaccinationDate = it
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = darkGreen
                    )
                ) {
                    Text(
                        "📅  Vaccination Date: ${
                            dateFormat.format(Date(vaccinationDate))
                        }"
                    )
                }

                // NEXT DUE DATE
                OutlinedButton(
                    onClick = {
                        showDatePicker(nextDueDate ?: vaccinationDate) {
                            nextDueDate = it
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = darkGreen
                    )
                ) {
                    Text(
                        nextDueDate?.let {
                            "📅  Next Due Date: ${dateFormat.format(Date(it))}"
                        } ?: "Choose Next Due Date (Optional)"
                    )
                }

                if (nextDueDate != null) {
                    TextButton(
                        onClick = { nextDueDate = null }
                    ) {
                        Text(
                            "Clear Next Due Date",
                            color = red
                        )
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
                        "Save Vaccination",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // VACCINATION HISTORY
        Text(
            text = "Vaccination History",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        if (records.isEmpty()) {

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
                        text = "💉",
                        style = MaterialTheme.typography.displaySmall
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "No vaccinations yet",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )

                    Text(
                        text = "Your pet's vaccination records will appear here.",
                        color = charcoal,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

        } else {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                records.forEach { record ->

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
                                text = record.vaccineName,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = darkGreen
                            )

                            HorizontalDivider(color = beige)

                            Text(
                                text = "Vaccination Date: ${
                                    dateFormat.format(Date(record.vaccinationDate))
                                }",
                                color = charcoal
                            )

                            Text(
                                text = record.nextDueDate?.let {
                                    "Next Due: ${dateFormat.format(Date(it))}"
                                } ?: "No next due date",
                                color = charcoal.copy(alpha = 0.8f)
                            )

                            OutlinedButton(
                                onClick = {
                                    onDeleteVaccination(record)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = red
                                )
                            ) {
                                Text("Delete Record")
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
