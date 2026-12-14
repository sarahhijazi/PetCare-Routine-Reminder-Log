
package com.example.petcare_routinereminderlog.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.petcare_routinereminderlog.data.Reminder
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun ReminderScreen(
    taskTitle: String,
    reminders: List<Reminder>,
    onAddReminder: (Long) -> Unit,
    onDeleteReminder: (Reminder) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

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
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // HEADER
        Text(
            text = "Reminders ⏰",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = darkGreen
        )

        Text(
            text = "Never miss an important care moment.",
            style = MaterialTheme.typography.bodyMedium,
            color = charcoal.copy(alpha = 0.7f)
        )

        // TASK INFORMATION
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = beige
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = "Reminder for",
                    color = charcoal.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = taskTitle,
                    color = darkGreen,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        // SCHEDULING FORM
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Schedule a Reminder",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = darkGreen
                )

                Text(
                    text = "Choose your preferred date and time.",
                    color = charcoal.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.bodyMedium
                )

                // DATE PICKER
                OutlinedButton(
                    onClick = {
                        val calendar = Calendar.getInstance().apply {
                            timeInMillis = selectedDateTime
                        }

                        DatePickerDialog(
                            context,
                            { _, year, month, day ->
                                val updatedCalendar =
                                    Calendar.getInstance().apply {
                                        timeInMillis = selectedDateTime
                                        set(Calendar.YEAR, year)
                                        set(Calendar.MONTH, month)
                                        set(Calendar.DAY_OF_MONTH, day)
                                    }

                                selectedDateTime =
                                    updatedCalendar.timeInMillis
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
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
                        val calendar = Calendar.getInstance().apply {
                            timeInMillis = selectedDateTime
                        }

                        TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                val updatedCalendar =
                                    Calendar.getInstance().apply {
                                        timeInMillis = selectedDateTime
                                        set(Calendar.HOUR_OF_DAY, hour)
                                        set(Calendar.MINUTE, minute)
                                        set(Calendar.SECOND, 0)
                                        set(Calendar.MILLISECOND, 0)
                                    }

                                selectedDateTime =
                                    updatedCalendar.timeInMillis
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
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

                Button(
                    onClick = {
                        onAddReminder(selectedDateTime)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = darkGreen
                    )
                ) {
                    Text(
                        "Save Reminder",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // REMINDER LIST HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Your Reminders",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = darkGreen
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "${reminders.size}",
                color = darkGreen,
                fontWeight = FontWeight.Bold
            )
        }

        if (reminders.isEmpty()) {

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
                        text = "⏰",
                        style = MaterialTheme.typography.displaySmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "No reminders yet",
                        fontWeight = FontWeight.Bold,
                        color = darkGreen,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Your scheduled reminders will appear here.",
                        color = charcoal,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = reminders,
                    key = { it.id }
                ) { reminder ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⏰",
                                    style = MaterialTheme.typography.titleLarge
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = dateFormat.format(
                                            Date(reminder.reminderDateTime)
                                        ),
                                        fontWeight = FontWeight.Bold,
                                        color = darkGreen,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text(
                                        text = timeFormat.format(
                                            Date(reminder.reminderDateTime)
                                        ),
                                        color = charcoal,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = if (reminder.isActive) {
                                        sage.copy(alpha = 0.2f)
                                    } else {
                                        beige
                                    }
                                ) {
                                    Text(
                                        text = if (reminder.isActive) {
                                            "Active"
                                        } else {
                                            "Inactive"
                                        },
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 6.dp
                                        ),
                                        color = if (reminder.isActive) {
                                            darkGreen
                                        } else {
                                            charcoal
                                        },
                                        fontWeight = FontWeight.SemiBold,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }

                            HorizontalDivider(color = beige)

                            OutlinedButton(
                                onClick = {
                                    onDeleteReminder(reminder)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = red
                                )
                            ) {
                                Text("Delete Reminder")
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
