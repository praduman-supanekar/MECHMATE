package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profile")
data class StudentProfile(
    @PrimaryKey val id: Int = 1,
    val name: String = "",
    val semester: Int = 3,
    val branch: String = "Mechanical Engineering",
    val academicYear: String = "2024-2025",
    val collegeName: String = "",
    val rollNo: String = "",
    val scheme: String = "K-Scheme",
    val isOnboarded: Boolean = false
)

@Entity(tableName = "attendance_records")
data class AttendanceRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectName: String,
    val totalLectures: Int = 0,
    val attendedLectures: Int = 0,
    val targetPercentage: Int = 75
) {
    val percentage: Float
        get() = if (totalLectures > 0) (attendedLectures.toFloat() / totalLectures.toFloat()) * 100f else 0f

    val lecturesNeededForTarget: Int
        get() {
            if (totalLectures <= 0) return 0
            val target = targetPercentage / 100.0
            if (target >= 1.0 || percentage >= targetPercentage) return 0
            val needed = kotlin.math.ceil((target * totalLectures - attendedLectures) / kotlin.math.max(0.001, 1.0 - target)).toInt()
            return if (needed > 0) needed else 0
        }

    val lecturesCanMiss: Int
        get() {
            if (totalLectures <= 0 || percentage < targetPercentage) return 0
            val target = targetPercentage / 100.0
            if (target <= 0.0) return 0
            val canMiss = kotlin.math.floor(attendedLectures / target - totalLectures).toInt()
            return if (canMiss > 0) canMiss else 0
        }
}

@Entity(tableName = "timetable_entries")
data class TimetableEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dayOfWeek: String, // Monday, Tuesday, Wednesday, Thursday, Friday, Saturday
    val subjectName: String,
    val teacherName: String = "",
    val roomNo: String = "",
    val startTime: String, // e.g. "09:00 AM"
    val endTime: String,   // e.g. "10:00 AM"
    val batchOrType: String = "Lecture" // Lecture, Practical, Tutorial
)

@Entity(tableName = "study_tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subjectName: String,
    val topic: String = "",
    val priority: String = "Medium", // High, Medium, Low
    val deadline: String = "",
    val estimatedMinutes: Int = 45,
    val status: String = "TODO", // TODO, IN_PROGRESS, COMPLETED
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemType: String, // NOTE, FORMULA, MCQ, VIVA, PRACTICAL, PROJECT
    val itemId: String,
    val title: String,
    val subtitle: String = "",
    val category: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "test_records")
data class TestRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectName: String,
    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val timeTakenSeconds: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
) {
    val accuracy: Float
        get() = if (totalQuestions > 0) (score.toFloat() / totalQuestions.toFloat()) * 100f else 0f
}

@Entity(tableName = "study_streak")
data class StudyStreakData(
    @PrimaryKey val id: Int = 1,
    val currentStreak: Int = 1,
    val longestStreak: Int = 1,
    val lastActiveDate: String = "",
    val totalMcqsCompleted: Int = 0,
    val totalNotesStudied: Int = 0,
    val totalTasksCompleted: Int = 0
)

@Entity(tableName = "completed_practicals")
data class CompletedPractical(
    @PrimaryKey val practicalId: String,
    val completedDate: Long = System.currentTimeMillis()
)

@Entity(tableName = "completed_units", primaryKeys = ["subjectId", "unitNumber"])
data class CompletedUnit(
    val subjectId: String,
    val unitNumber: Int,
    val completedDate: Long = System.currentTimeMillis()
)

@Entity(tableName = "calculation_history")
data class CalculationHistoryEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String,
    val inputs: String,
    val formulaDisplay: String,
    val substitution: String,
    val calculation: String,
    val answer: String,
    val unit: String,
    val timestamp: Long = System.currentTimeMillis()
)
