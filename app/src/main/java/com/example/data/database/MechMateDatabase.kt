package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.dao.MechMateDao
import com.example.data.model.*

@Database(
    entities = [
        StudentProfile::class,
        AttendanceRecord::class,
        TimetableEntry::class,
        StudyTask::class,
        BookmarkItem::class,
        TestRecord::class,
        StudyStreakData::class,
        CompletedPractical::class,
        CompletedUnit::class,
        CalculationHistoryEntry::class
    ],
    version = 2,
    exportSchema = false
)
abstract class MechMateDatabase : RoomDatabase() {

    abstract fun dao(): MechMateDao

    companion object {
        @Volatile
        private var INSTANCE: MechMateDatabase? = null

        fun getDatabase(context: Context): MechMateDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MechMateDatabase::class.java,
                    "mechmate_database"
                )
                    .fallbackToDestructiveMigration(false)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
