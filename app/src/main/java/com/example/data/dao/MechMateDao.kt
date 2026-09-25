package com.example.data.dao

import androidx.room.*
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MechMateDao {

    // Student Profile
    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    fun getStudentProfile(): Flow<StudentProfile?>

    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    suspend fun getStudentProfileSync(): StudentProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProfile(profile: StudentProfile)

    // Attendance
    @Query("SELECT * FROM attendance_records ORDER BY id ASC")
    fun getAllAttendance(): Flow<List<AttendanceRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(record: AttendanceRecord): Long

    @Update
    suspend fun updateAttendance(record: AttendanceRecord)

    @Delete
    suspend fun deleteAttendance(record: AttendanceRecord)

    // Timetable
    @Query("SELECT * FROM timetable_entries ORDER BY startTime ASC")
    fun getAllTimetable(): Flow<List<TimetableEntry>>

    @Query("SELECT * FROM timetable_entries WHERE dayOfWeek = :day ORDER BY startTime ASC")
    fun getTimetableForDay(day: String): Flow<List<TimetableEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimetable(entry: TimetableEntry): Long

    @Update
    suspend fun updateTimetable(entry: TimetableEntry)

    @Delete
    suspend fun deleteTimetable(entry: TimetableEntry)

    // Study Tasks
    @Query("SELECT * FROM study_tasks ORDER BY timestamp DESC")
    fun getAllTasks(): Flow<List<StudyTask>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: StudyTask): Long

    @Update
    suspend fun updateTask(task: StudyTask)

    @Delete
    suspend fun deleteTask(task: StudyTask)

    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<BookmarkItem>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE itemId = :itemId AND itemType = :type)")
    fun isBookmarked(itemId: String, type: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkItem): Long

    @Query("DELETE FROM bookmarks WHERE itemId = :itemId AND itemType = :type")
    suspend fun deleteBookmark(itemId: String, type: String)

    // Test Records
    @Query("SELECT * FROM test_records ORDER BY timestamp DESC")
    fun getAllTestRecords(): Flow<List<TestRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestRecord(record: TestRecord): Long

    // Study Streak
    @Query("SELECT * FROM study_streak WHERE id = 1 LIMIT 1")
    fun getStreakData(): Flow<StudyStreakData?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateStreak(streak: StudyStreakData)

    // Completed Practicals
    @Query("SELECT practicalId FROM completed_practicals")
    fun getCompletedPracticalIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markPracticalCompleted(completed: CompletedPractical)

    @Query("DELETE FROM completed_practicals WHERE practicalId = :id")
    suspend fun unmarkPracticalCompleted(id: String)

    // Completed Units
    @Query("SELECT * FROM completed_units")
    fun getAllCompletedUnits(): Flow<List<CompletedUnit>>

    @Query("SELECT * FROM completed_units WHERE subjectId = :subjectId")
    fun getCompletedUnitsForSubject(subjectId: String): Flow<List<CompletedUnit>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markUnitCompleted(unit: CompletedUnit)

    @Query("DELETE FROM completed_units WHERE subjectId = :subjectId AND unitNumber = :unitNumber")
    suspend fun unmarkUnitCompleted(subjectId: String, unitNumber: Int)

    // Calculation History
    @Query("SELECT * FROM calculation_history ORDER BY timestamp DESC")
    fun getAllCalculationHistory(): Flow<List<CalculationHistoryEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalculationHistory(entry: CalculationHistoryEntry): Long

    @Query("DELETE FROM calculation_history")
    suspend fun clearCalculationHistory()
}
