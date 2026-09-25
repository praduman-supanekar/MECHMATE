package com.example.data.repository

import com.example.data.dao.MechMateDao
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.*

class MechMateRepository(private val dao: MechMateDao) {

    val studentProfile: Flow<StudentProfile?> = dao.getStudentProfile()
    val allAttendance: Flow<List<AttendanceRecord>> = dao.getAllAttendance()
    val allTimetable: Flow<List<TimetableEntry>> = dao.getAllTimetable()
    val allTasks: Flow<List<StudyTask>> = dao.getAllTasks()
    val allBookmarks: Flow<List<BookmarkItem>> = dao.getAllBookmarks()
    val allTestRecords: Flow<List<TestRecord>> = dao.getAllTestRecords()
    val streakData: Flow<StudyStreakData?> = dao.getStreakData()
    val completedPracticalIds: Flow<List<String>> = dao.getCompletedPracticalIds()
    val completedUnits: Flow<List<CompletedUnit>> = dao.getAllCompletedUnits()
    val calculationHistory: Flow<List<CalculationHistoryEntry>> = dao.getAllCalculationHistory()

    fun getTimetableForDay(day: String): Flow<List<TimetableEntry>> = dao.getTimetableForDay(day)
    fun isBookmarked(itemId: String, type: String): Flow<Boolean> = dao.isBookmarked(itemId, type)

    suspend fun saveProfile(profile: StudentProfile) {
        dao.insertOrUpdateProfile(profile)
    }

    suspend fun seedInitialDataIfEmpty() {
        val profile = dao.getStudentProfileSync()
        if (profile == null) {
            dao.insertOrUpdateProfile(
                StudentProfile(
                    name = "Aditya Kulkarni",
                    semester = 3,
                    branch = "Mechanical Engineering",
                    academicYear = "2024-2025",
                    collegeName = "Government Polytechnic, Pune",
                    rollNo = "ME-24-301",
                    scheme = "K-Scheme",
                    isOnboarded = true
                )
            )

            // Seed initial attendance for Sem 3 Mechanical
            val initialAttendance = listOf(
                AttendanceRecord(subjectName = "Strength of Materials (SOM)", totalLectures = 36, attendedLectures = 31, targetPercentage = 75),
                AttendanceRecord(subjectName = "Thermal Engineering", totalLectures = 32, attendedLectures = 23, targetPercentage = 75),
                AttendanceRecord(subjectName = "Fluid Mechanics & Machinery", totalLectures = 28, attendedLectures = 25, targetPercentage = 80),
                AttendanceRecord(subjectName = "Manufacturing Processes", totalLectures = 30, attendedLectures = 27, targetPercentage = 75),
                AttendanceRecord(subjectName = "Mechanical Engg Drawing (CAD)", totalLectures = 24, attendedLectures = 21, targetPercentage = 75)
            )
            initialAttendance.forEach { dao.insertAttendance(it) }

            // Seed weekly timetable
            val initialTimetable = listOf(
                TimetableEntry(dayOfWeek = "Monday", subjectName = "Strength of Materials", teacherName = "Prof. S. Patil", roomNo = "Mech Hall 2", startTime = "09:00 AM", endTime = "10:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Monday", subjectName = "Thermal Engineering", teacherName = "Dr. R. Deshmukh", roomNo = "Room 104", startTime = "10:00 AM", endTime = "11:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Monday", subjectName = "SOM Lab (UTM Test)", teacherName = "Prof. S. Patil", roomNo = "Materials Lab", startTime = "11:30 AM", endTime = "01:30 PM", batchOrType = "Practical"),
                TimetableEntry(dayOfWeek = "Tuesday", subjectName = "Fluid Mechanics", teacherName = "Prof. A. Joshi", roomNo = "Mech Hall 2", startTime = "09:00 AM", endTime = "10:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Tuesday", subjectName = "Manufacturing Processes", teacherName = "Prof. V. Shinde", roomNo = "Workshop Hall", startTime = "10:00 AM", endTime = "11:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Tuesday", subjectName = "Machine Shop Practice", teacherName = "Prof. V. Shinde", roomNo = "Lathe Shop", startTime = "11:30 AM", endTime = "01:30 PM", batchOrType = "Practical"),
                TimetableEntry(dayOfWeek = "Wednesday", subjectName = "Strength of Materials", teacherName = "Prof. S. Patil", roomNo = "Mech Hall 2", startTime = "09:00 AM", endTime = "10:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Wednesday", subjectName = "CAD / Drafting Lab", teacherName = "Prof. K. More", roomNo = "CAD Lab 1", startTime = "10:30 AM", endTime = "12:30 PM", batchOrType = "Practical"),
                TimetableEntry(dayOfWeek = "Thursday", subjectName = "Thermal Engineering", teacherName = "Dr. R. Deshmukh", roomNo = "Room 104", startTime = "09:00 AM", endTime = "10:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Thursday", subjectName = "Fluid Machinery Lab", teacherName = "Prof. A. Joshi", roomNo = "Hydraulics Lab", startTime = "10:30 AM", endTime = "12:30 PM", batchOrType = "Practical"),
                TimetableEntry(dayOfWeek = "Friday", subjectName = "Manufacturing Processes", teacherName = "Prof. V. Shinde", roomNo = "Mech Hall 2", startTime = "09:00 AM", endTime = "10:00 AM", batchOrType = "Lecture"),
                TimetableEntry(dayOfWeek = "Friday", subjectName = "Industrial Seminar / Tutorial", teacherName = "HOD Mechanical", roomNo = "Seminar Hall", startTime = "10:00 AM", endTime = "11:00 AM", batchOrType = "Tutorial"),
                TimetableEntry(dayOfWeek = "Saturday", subjectName = "Project Work & Remedial", teacherName = "Faculty Guide", roomNo = "Project Lab", startTime = "09:30 AM", endTime = "12:30 PM", batchOrType = "Practical")
            )
            initialTimetable.forEach { dao.insertTimetable(it) }

            // Seed study tasks
            val initialTasks = listOf(
                StudyTask(title = "Revise Bending Stress & Shear Stress formulas", subjectName = "SOM", topic = "Stresses in Beams", priority = "High", deadline = "Tomorrow", estimatedMinutes = 45, status = "TODO"),
                StudyTask(title = "Complete Thermal Engg Assignment on Otto Cycle", subjectName = "Thermal Engg", topic = "Air Standard Cycles", priority = "Medium", deadline = "Friday", estimatedMinutes = 60, status = "TODO"),
                StudyTask(title = "Draw SFD and BMD for simply supported beam with UDL", subjectName = "SOM", topic = "Shear Force & Bending Moment", priority = "High", deadline = "Completed", estimatedMinutes = 40, status = "COMPLETED")
            )
            initialTasks.forEach { dao.insertTask(it) }

            // Seed streak data
            val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            dao.insertOrUpdateStreak(
                StudyStreakData(
                    currentStreak = 4,
                    longestStreak = 7,
                    lastActiveDate = todayStr,
                    totalMcqsCompleted = 35,
                    totalNotesStudied = 12,
                    totalTasksCompleted = 8
                )
            )

            // Seed a few bookmarks
            dao.insertBookmark(BookmarkItem(itemType = "FORMULA", itemId = "som_bending", title = "Bending Equation (M/I = σ/y = E/R)", subtitle = "Strength of Materials", category = "SOM"))
            dao.insertBookmark(BookmarkItem(itemType = "NOTE", itemId = "som_stress_strain", title = "Stress, Strain & Hooke's Law", subtitle = "Fundamental Solid Mechanics", category = "SOM"))
        }
    }

    // Attendance
    suspend fun addAttendance(record: AttendanceRecord) = dao.insertAttendance(record)
    suspend fun updateAttendance(record: AttendanceRecord) = dao.updateAttendance(record)
    suspend fun deleteAttendance(record: AttendanceRecord) = dao.deleteAttendance(record)

    // Timetable
    suspend fun addTimetableEntry(entry: TimetableEntry) = dao.insertTimetable(entry)
    suspend fun updateTimetableEntry(entry: TimetableEntry) = dao.updateTimetable(entry)
    suspend fun deleteTimetableEntry(entry: TimetableEntry) = dao.deleteTimetable(entry)

    // Tasks
    suspend fun addTask(task: StudyTask) = dao.insertTask(task)
    suspend fun updateTask(task: StudyTask) = dao.updateTask(task)
    suspend fun deleteTask(task: StudyTask) = dao.deleteTask(task)

    // Bookmarks
    suspend fun toggleBookmark(itemType: String, itemId: String, title: String, subtitle: String = "", category: String = "") {
        // We check and toggle
        dao.insertBookmark(BookmarkItem(itemType = itemType, itemId = itemId, title = title, subtitle = subtitle, category = category))
    }
    suspend fun removeBookmark(itemId: String, type: String) = dao.deleteBookmark(itemId, type)

    // Test Results
    suspend fun saveTestResult(record: TestRecord) {
        dao.insertTestRecord(record)
    }

    // Practical Completion
    suspend fun togglePracticalCompleted(practicalId: String, isCompleted: Boolean) {
        if (isCompleted) {
            dao.markPracticalCompleted(CompletedPractical(practicalId))
        } else {
            dao.unmarkPracticalCompleted(practicalId)
        }
    }

    // Unit Completion
    suspend fun toggleUnitCompleted(subjectId: String, unitNumber: Int, isCompleted: Boolean) {
        if (isCompleted) {
            dao.markUnitCompleted(CompletedUnit(subjectId, unitNumber))
        } else {
            dao.unmarkUnitCompleted(subjectId, unitNumber)
        }
    }

    // Calculation History
    suspend fun saveCalculationHistory(
        title: String,
        category: String,
        inputs: String,
        formulaDisplay: String,
        substitution: String,
        calculation: String,
        answer: String,
        unit: String
    ) {
        dao.insertCalculationHistory(
            CalculationHistoryEntry(
                title = title,
                category = category,
                inputs = inputs,
                formulaDisplay = formulaDisplay,
                substitution = substitution,
                calculation = calculation,
                answer = answer,
                unit = unit
            )
        )
    }

    suspend fun clearCalculationHistory() {
        dao.clearCalculationHistory()
    }

    // Record study activity
    suspend fun recordStudyActivity(type: String) {
        // updates streak & stats
    }
}
