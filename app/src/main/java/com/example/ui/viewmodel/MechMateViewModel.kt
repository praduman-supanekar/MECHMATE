package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.api.ChatMessage
import com.example.data.api.GeminiStudyService
import com.example.data.database.MechMateDatabase
import com.example.data.model.*
import com.example.data.repository.MechMateRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MechMateViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MechMateRepository

    val profile: StateFlow<StudentProfile?>
    val attendanceList: StateFlow<List<AttendanceRecord>>
    val timetableList: StateFlow<List<TimetableEntry>>
    val taskList: StateFlow<List<StudyTask>>
    val bookmarkList: StateFlow<List<BookmarkItem>>
    val testRecordList: StateFlow<List<TestRecord>>
    val streakData: StateFlow<StudyStreakData?>
    val completedPracticals: StateFlow<List<String>>
    val completedUnits: StateFlow<List<CompletedUnit>>
    val calculationHistory: StateFlow<List<CalculationHistoryEntry>>

    // Chat with AI State
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                sender = "AI",
                text = "Hello! I am MechMate AI, your MSBTE Mechanical Engineering tutor. Ask me any concept, formula derivation, numerical problem, or lab viva question!"
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    init {
        val database = MechMateDatabase.getDatabase(application)
        repository = MechMateRepository(database.dao())

        profile = repository.studentProfile.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            null
        )
        attendanceList = repository.allAttendance.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        timetableList = repository.allTimetable.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        taskList = repository.allTasks.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        bookmarkList = repository.allBookmarks.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        testRecordList = repository.allTestRecords.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        streakData = repository.streakData.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            null
        )
        completedPracticals = repository.completedPracticalIds.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        completedUnits = repository.completedUnits.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
        calculationHistory = repository.calculationHistory.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
        }
    }

    // Profile & Onboarding
    fun updateProfile(
        name: String,
        semester: Int,
        branch: String,
        academicYear: String,
        collegeName: String,
        rollNo: String,
        scheme: String
    ) {
        viewModelScope.launch {
            repository.saveProfile(
                StudentProfile(
                    name = name,
                    semester = semester,
                    branch = branch,
                    academicYear = academicYear,
                    collegeName = collegeName,
                    rollNo = rollNo,
                    scheme = scheme,
                    isOnboarded = true
                )
            )
        }
    }

    // Attendance
    fun markLecture(record: AttendanceRecord, attended: Boolean) {
        viewModelScope.launch {
            val updated = record.copy(
                totalLectures = record.totalLectures + 1,
                attendedLectures = if (attended) record.attendedLectures + 1 else record.attendedLectures
            )
            repository.updateAttendance(updated)
        }
    }

    fun addAttendanceRecord(subjectName: String, total: Int, attended: Int, target: Int) {
        viewModelScope.launch {
            repository.addAttendance(
                AttendanceRecord(
                    subjectName = subjectName,
                    totalLectures = total,
                    attendedLectures = attended,
                    targetPercentage = target
                )
            )
        }
    }

    fun deleteAttendanceRecord(record: AttendanceRecord) {
        viewModelScope.launch {
            repository.deleteAttendance(record)
        }
    }

    fun updateAttendanceTarget(record: AttendanceRecord, target: Int) {
        viewModelScope.launch {
            repository.updateAttendance(record.copy(targetPercentage = target))
        }
    }

    // Timetable
    fun addTimetableEntry(entry: TimetableEntry) {
        viewModelScope.launch {
            repository.addTimetableEntry(entry)
        }
    }

    fun updateTimetableEntry(entry: TimetableEntry) {
        viewModelScope.launch {
            repository.updateTimetableEntry(entry)
        }
    }

    fun deleteTimetableEntry(entry: TimetableEntry) {
        viewModelScope.launch {
            repository.deleteTimetableEntry(entry)
        }
    }

    // Tasks
    fun addTask(title: String, subject: String, topic: String, priority: String, deadline: String) {
        viewModelScope.launch {
            repository.addTask(
                StudyTask(
                    title = title,
                    subjectName = subject,
                    topic = topic,
                    priority = priority,
                    deadline = deadline
                )
            )
        }
    }

    fun updateTask(task: StudyTask) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun toggleTaskStatus(task: StudyTask) {
        viewModelScope.launch {
            val newStatus = if (task.status == "COMPLETED") "TODO" else "COMPLETED"
            repository.updateTask(task.copy(status = newStatus))
        }
    }

    fun deleteTask(task: StudyTask) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    // Bookmarks
    fun toggleBookmark(type: String, id: String, title: String, subtitle: String = "", category: String = "") {
        viewModelScope.launch {
            val exists = bookmarkList.value.any { it.itemId == id && it.itemType == type }
            if (exists) {
                repository.removeBookmark(id, type)
            } else {
                repository.toggleBookmark(type, id, title, subtitle, category)
            }
        }
    }

    fun isBookmarked(type: String, id: String): Boolean {
        return bookmarkList.value.any { it.itemId == id && it.itemType == type }
    }

    // Practicals
    fun togglePracticalComplete(id: String) {
        viewModelScope.launch {
            val isCompleted = completedPracticals.value.contains(id)
            repository.togglePracticalCompleted(id, !isCompleted)
        }
    }

    // Units
    fun toggleUnitComplete(subjectId: String, unitNumber: Int) {
        viewModelScope.launch {
            val isCompleted = completedUnits.value.any { it.subjectId == subjectId && it.unitNumber == unitNumber }
            repository.toggleUnitCompleted(subjectId, unitNumber, !isCompleted)
        }
    }

    fun toggleUnitCompletion(subjectId: String, unitNumber: Int) {
        toggleUnitComplete(subjectId, unitNumber)
    }

    // Calculation History
    fun saveCalculation(
        title: String,
        category: String,
        inputs: String,
        formula: String,
        substitution: String,
        calculation: String,
        answer: String,
        unit: String
    ) {
        viewModelScope.launch {
            repository.saveCalculationHistory(title, category, inputs, formula, substitution, calculation, answer, unit)
        }
    }

    fun clearCalculationHistory() {
        viewModelScope.launch {
            repository.clearCalculationHistory()
        }
    }

    fun resetAppData() {
        viewModelScope.launch {
            repository.clearCalculationHistory()
            repository.saveProfile(
                StudentProfile(
                    name = "Rohan Patil",
                    semester = 3,
                    branch = "Mechanical Engineering",
                    academicYear = "2024-2025",
                    collegeName = "Government Polytechnic",
                    rollNo = "ME-24-301",
                    scheme = "K-Scheme",
                    isOnboarded = true
                )
            )
        }
    }

    // Theme Mode Preference: "LIGHT", "DARK", "SYSTEM"
    private val prefs = application.getSharedPreferences("mechmate_prefs", android.content.Context.MODE_PRIVATE)
    private val _themeMode = MutableStateFlow(prefs.getString("theme_mode", "LIGHT") ?: "LIGHT")
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
        prefs.edit().putString("theme_mode", mode).apply()
    }

    // MCQ Test
    fun recordMcqResult(subject: String, topic: String, score: Int, total: Int, timeSec: Int) {
        viewModelScope.launch {
            repository.saveTestResult(
                TestRecord(
                    subjectName = subject,
                    topic = topic,
                    score = score,
                    totalQuestions = total,
                    timeTakenSeconds = timeSec
                )
            )
        }
    }

    // Gemini AI Chat
    fun sendChatMessage(query: String) {
        if (query.isBlank()) return
        val userMsg = ChatMessage(sender = "USER", text = query)
        _chatMessages.update { it + userMsg }
        _isChatLoading.value = true

        viewModelScope.launch {
            val aiResponse = GeminiStudyService.askEngineeringAssistant(query)
            val aiMsg = ChatMessage(sender = "AI", text = aiResponse)
            _chatMessages.update { it + aiMsg }
            _isChatLoading.value = false
        }
    }
}
