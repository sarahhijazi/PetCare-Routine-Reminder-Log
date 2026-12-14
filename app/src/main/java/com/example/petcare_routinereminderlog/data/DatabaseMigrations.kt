
package com.example.petcare_routinereminderlog.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `care_tasks` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `petId` INTEGER NOT NULL,
                `title` TEXT NOT NULL,
                `category` TEXT NOT NULL,
                `frequency` TEXT NOT NULL,
                `isCompleted` INTEGER NOT NULL,
                FOREIGN KEY(`petId`)
                    REFERENCES `pets`(`id`)
                    ON UPDATE NO ACTION
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS
            `index_care_tasks_petId`
            ON `care_tasks` (`petId`)
            """.trimIndent()
        )
    }
}

val MIGRATION_2_3 = object : Migration(2, 3) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `activity_logs` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `petId` INTEGER NOT NULL,
                `taskTitle` TEXT NOT NULL,
                `category` TEXT NOT NULL,
                `completedAt` INTEGER NOT NULL,
                FOREIGN KEY(`petId`)
                    REFERENCES `pets`(`id`)
                    ON UPDATE NO ACTION
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS
            `index_activity_logs_petId`
            ON `activity_logs` (`petId`)
            """.trimIndent()
        )
    }
}

val MIGRATION_3_4 = object : Migration(3, 4) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `reminders` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `careTaskId` INTEGER NOT NULL,
                `reminderDateTime` INTEGER NOT NULL,
                `isActive` INTEGER NOT NULL,
                FOREIGN KEY(`careTaskId`)
                    REFERENCES `care_tasks`(`id`)
                    ON UPDATE NO ACTION
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS
            `index_reminders_careTaskId`
            ON `reminders` (`careTaskId`)
            """.trimIndent()
        )
    }
}

val MIGRATION_4_5 = object : Migration(4, 5) {

    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `vet_visits` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `petId` INTEGER NOT NULL,
                `veterinarianName` TEXT NOT NULL,
                `appointmentDateTime` INTEGER NOT NULL,
                `notes` TEXT NOT NULL,
                FOREIGN KEY(`petId`)
                    REFERENCES `pets`(`id`)
                    ON UPDATE NO ACTION
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS
            `index_vet_visits_petId`
            ON `vet_visits` (`petId`)
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `vaccination_records` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `petId` INTEGER NOT NULL,
                `vaccineName` TEXT NOT NULL,
                `vaccinationDate` INTEGER NOT NULL,
                `nextDueDate` INTEGER,
                FOREIGN KEY(`petId`)
                    REFERENCES `pets`(`id`)
                    ON UPDATE NO ACTION
                    ON DELETE CASCADE
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE INDEX IF NOT EXISTS
            `index_vaccination_records_petId`
            ON `vaccination_records` (`petId`)
            """.trimIndent()
        )
    }
}

val MIGRATION_5_6 = object : Migration(5, 6) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `pet_photos` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `petId` INTEGER NOT NULL,
                `imagePath` TEXT NOT NULL,
                `dateAdded` INTEGER NOT NULL,
                `isProfilePhoto` INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }
}
