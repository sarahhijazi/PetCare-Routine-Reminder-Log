
package com.example.petcare_routinereminderlog.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VaccinationRecordDao {

    @Insert
    suspend fun insertVaccination(record: VaccinationRecord)

    @Update
    suspend fun updateVaccination(record: VaccinationRecord)

    @Delete
    suspend fun deleteVaccination(record: VaccinationRecord)

    @Query(
        """
        SELECT * FROM vaccination_records
        WHERE petId = :petId
        ORDER BY vaccinationDate DESC
        """
    )
    fun getVaccinationsForPet(
        petId: Long
    ): Flow<List<VaccinationRecord>>
}
