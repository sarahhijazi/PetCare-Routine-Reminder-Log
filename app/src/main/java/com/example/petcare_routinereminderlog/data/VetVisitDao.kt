
package com.example.petcare_routinereminderlog.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VetVisitDao {

    @Insert
    suspend fun insertVetVisit(visit: VetVisit): Long

    @Update
    suspend fun updateVetVisit(visit: VetVisit)

    @Delete
    suspend fun deleteVetVisit(visit: VetVisit)

    @Query(
        """
        SELECT * FROM vet_visits
        WHERE petId = :petId
        ORDER BY appointmentDateTime DESC
        """
    )
    fun getVetVisitsForPet(petId: Long): Flow<List<VetVisit>>
}
