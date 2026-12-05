

package com.example.petcare_routinereminderlog

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

object ReminderScheduler {

    private fun getRequestCode(
        careTaskId: Long,
        reminderDateTime: Long
    ): Int {
        return "task-$careTaskId-$reminderDateTime".hashCode()
    }

    fun scheduleReminder(
        context: Context,
        careTaskId: Long,
        taskTitle: String,
        reminderDateTime: Long
    ) {
        if (reminderDateTime <= System.currentTimeMillis()) return

        val alarmManager = context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("taskTitle", taskTitle)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            getRequestCode(careTaskId, reminderDateTime),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.setAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            reminderDateTime,
            pendingIntent
        )
    }

    fun cancelReminder(
        context: Context,
        careTaskId: Long,
        reminderDateTime: Long
    ) {
        val alarmManager = context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

        val intent = Intent(context, ReminderReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            getRequestCode(careTaskId, reminderDateTime),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        ) ?: return

        alarmManager.cancel(pendingIntent)
        pendingIntent.cancel()
    }

    // Vet appointment reminder: 24 hours before the appointment
    fun scheduleVetVisitReminder(
        context: Context,
        petId: Long,
        petName: String,
        veterinarianName: String,
        appointmentDateTime: Long
    ) {
        val reminderDateTime =
            appointmentDateTime - 24L * 60L * 60L * 1000L

        // Do not schedule an alarm in the past
        if (reminderDateTime <= System.currentTimeMillis()) return

        val alarmManager = context.getSystemService(
            Context.ALARM_SERVICE
        ) as AlarmManager

        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("notificationTitle", "Upcoming Vet Appointment")
            putExtra(
                "notificationText",
                "$petName has a vet appointment with $veterinarianName tomorrow."
            )
        }

        val requestCode =
            "vet-$petId-$appointmentDateTime".hashCode()

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.setAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            reminderDateTime,
            pendingIntent
        )
    }
}

