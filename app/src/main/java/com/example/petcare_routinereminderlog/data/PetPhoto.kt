
package com.example.petcare_routinereminderlog.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pet_photos")
data class PetPhoto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val petId: Long,

    val imagePath: String,

    val dateAdded: Long = System.currentTimeMillis(),

    val isProfilePhoto: Boolean = false
)
