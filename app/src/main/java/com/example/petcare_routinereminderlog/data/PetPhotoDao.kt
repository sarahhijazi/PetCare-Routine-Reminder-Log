
package com.example.petcare_routinereminderlog.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PetPhotoDao {

    @Insert
    suspend fun insertPhoto(photo: PetPhoto)

    @Query("SELECT * FROM pet_photos WHERE petId = :petId ORDER BY dateAdded DESC")
    fun getPhotosForPet(petId: Long): Flow<List<PetPhoto>>

    @Delete
    suspend fun deletePhoto(photo: PetPhoto)

    @Query("UPDATE pet_photos SET isProfilePhoto = 0 WHERE petId = :petId")
    suspend fun removeProfilePhoto(petId: Long)

    @Query("UPDATE pet_photos SET isProfilePhoto = 1 WHERE id = :photoId AND petId = :petId")
    suspend fun setProfilePhoto(photoId: Int, petId: Long)
}
