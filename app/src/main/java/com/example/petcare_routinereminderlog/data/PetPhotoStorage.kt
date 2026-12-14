
package com.example.petcare_routinereminderlog.data

import android.content.Context
import android.net.Uri
import android.webkit.MimeTypeMap
import java.io.File
import java.util.UUID

object PetPhotoStorage {

    fun saveImage(
        context: Context,
        uri: Uri,
        petId: Long
    ): String {

        val petDirectory = File(
            context.filesDir,
            "pet_photos/$petId"
        )

        if (!petDirectory.exists()) {
            petDirectory.mkdirs()
        }

        val mimeType = context.contentResolver.getType(uri)

        val extension = MimeTypeMap.getSingleton()
            .getExtensionFromMimeType(mimeType)
            ?: "jpg"

        val fileName = "${UUID.randomUUID()}.$extension"

        val destinationFile = File(petDirectory, fileName)

        context.contentResolver.openInputStream(uri).use { inputStream ->
            requireNotNull(inputStream) {
                "Unable to open selected image."
            }

            destinationFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        return destinationFile.absolutePath
    }

    fun deleteImage(imagePath: String): Boolean {
        val imageFile = File(imagePath)

        return if (imageFile.exists()) {
            imageFile.delete()
        } else {
            false
        }
    }
}
