
package com.example.petcare_routinereminderlog.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vaccination_records",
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
data class VaccinationRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val petId: Long,

    val vaccineName: String,

    val vaccinationDate: Long,

    val nextDueDate: Long? = null
)
