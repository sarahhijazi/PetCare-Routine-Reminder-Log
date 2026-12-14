
package com.example.petcare_routinereminderlog

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcare_routinereminderlog.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PetViewModel(application: Application) :
    AndroidViewModel(application) {

    private val database =
        PetDatabase.getDatabase(application)

    private val repository = PetRepository(
        database,
        database.petDao(),
        database.careTaskDao(),
        database.activityLogDao(),
        database.reminderDao(),
        database.vetVisitDao(),
        database.vaccinationRecordDao()
    )

    // PET LIST

    val allPets = repository.allPets.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // PET FUNCTIONS

    fun addPet(name: String, type: String, age: Int) {
        viewModelScope.launch {
            repository.insertPet(
                Pet(name = name, type = type, age = age)
            )
        }
    }

    fun deletePet(pet: Pet) {
        viewModelScope.launch {
            repository.deletePet(pet)
        }
    }

    // CARE TASK FUNCTIONS

    fun getTasksForPet(petId: Long): Flow<List<CareTask>> {
        return repository.getTasksForPet(petId)
    }

    fun addTask(
        petId: Long,
        title: String,
        category: String,
        frequency: String
    ) {
        viewModelScope.launch {
            repository.insertTask(
                CareTask(
                    petId = petId,
                    title = title,
                    category = category,
                    frequency = frequency
                )
            )
        }
    }

    fun updateTask(task: CareTask) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun deleteTask(task: CareTask) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun completeTask(task: CareTask) {
        viewModelScope.launch {
            repository.completeTask(task)
        }
    }

    // ACTIVITY HISTORY

    fun getActivityHistory(petId: Long): Flow<List<ActivityLog>> {
        return repository.getLogsForPet(petId)
    }

    // TASK REMINDERS

    fun addReminder(
        careTaskId: Long,
        reminderDateTime: Long
    ) {
        viewModelScope.launch {
            repository.insertReminder(
                Reminder(
                    careTaskId = careTaskId,
                    reminderDateTime = reminderDateTime
                )
            )
        }
    }

    fun updateReminder(reminder: Reminder) {
        viewModelScope.launch {
            repository.updateReminder(reminder)
        }
    }

    fun deleteReminder(reminder: Reminder) {
        viewModelScope.launch {
            repository.deleteReminder(reminder)
        }
    }

    fun getRemindersForTask(
        careTaskId: Long
    ): Flow<List<Reminder>> {
        return repository.getRemindersForTask(careTaskId)
    }

    // VET VISITS

    fun addVetVisit(
        petId: Long,
        veterinarianName: String,
        appointmentDateTime: Long,
        notes: String
    ) {
        viewModelScope.launch {
            repository.insertVetVisit(
                VetVisit(
                    petId = petId,
                    veterinarianName = veterinarianName,
                    appointmentDateTime = appointmentDateTime,
                    notes = notes
                )
            )
        }
    }

    fun updateVetVisit(visit: VetVisit) {
        viewModelScope.launch {
            repository.updateVetVisit(visit)
        }
    }

    fun deleteVetVisit(visit: VetVisit) {
        viewModelScope.launch {
            repository.deleteVetVisit(visit)
        }
    }

    fun getVetVisitsForPet(
        petId: Long
    ): Flow<List<VetVisit>> {
        return repository.getVetVisitsForPet(petId)
    }

    // VACCINATION RECORDS

    fun addVaccination(
        petId: Long,
        vaccineName: String,
        vaccinationDate: Long,
        nextDueDate: Long?
    ) {
        viewModelScope.launch {
            repository.insertVaccination(
                VaccinationRecord(
                    petId = petId,
                    vaccineName = vaccineName,
                    vaccinationDate = vaccinationDate,
                    nextDueDate = nextDueDate
                )
            )
        }
    }

    fun updateVaccination(record: VaccinationRecord) {
        viewModelScope.launch {
            repository.updateVaccination(record)
        }
    }

    fun deleteVaccination(record: VaccinationRecord) {
        viewModelScope.launch {
            repository.deleteVaccination(record)
        }
    }

    fun getVaccinationsForPet(
        petId: Long
    ): Flow<List<VaccinationRecord>> {
        return repository.getVaccinationsForPet(petId)
    }

    // PET PHOTOS

    private val petPhotoDao = database.petPhotoDao()

    fun getPhotosForPet(petId: Long): Flow<List<PetPhoto>> {
        return petPhotoDao.getPhotosForPet(petId)
    }

    fun addPetPhoto(petId: Long, imageUri: Uri) {
        viewModelScope.launch {
            val imagePath = PetPhotoStorage.saveImage(
                getApplication(),
                imageUri,
                petId
            )

            petPhotoDao.insertPhoto(
                PetPhoto(
                    petId = petId,
                    imagePath = imagePath
                )
            )
        }
    }

    fun deletePetPhoto(photo: PetPhoto) {
        viewModelScope.launch {
            petPhotoDao.deletePhoto(photo)
            PetPhotoStorage.deleteImage(photo.imagePath)
        }
    }

    fun setProfilePhoto(photo: PetPhoto) {
        viewModelScope.launch {
            petPhotoDao.removeProfilePhoto(photo.petId)

            petPhotoDao.setProfilePhoto(
                photoId = photo.id,
                petId = photo.petId
            )
        }
    }
}
