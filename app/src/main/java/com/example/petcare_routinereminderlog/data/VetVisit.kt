
package com.example.petcare_routinereminderlog.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vet_visits",
    foreignKeys = [
        ForeignKey(
            entity = Pet::class,
            parentColumns = ["id"],
            childColumns = ["petId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["petId"])]
)
data class VetVisit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val petId: Long,

    val veterinarianName: String,

    val appointmentDateTime: Long,

    val notes: String = ""
)
