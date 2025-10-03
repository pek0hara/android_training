package com.peko.android.androidtraining.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Room Database定義
 */
@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        const val DATABASE_NAME = "task_database"
    }
}
