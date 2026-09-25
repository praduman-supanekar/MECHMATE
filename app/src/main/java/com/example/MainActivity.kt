package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.MechMateViewModel

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {

    private val viewModel: MechMateViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()

            MechMateTheme(themePreference = themeMode) {
                val profile by viewModel.profile.collectAsStateWithLifecycle()
                val attendanceList by viewModel.attendanceList.collectAsStateWithLifecycle()
                val timetableList by viewModel.timetableList.collectAsStateWithLifecycle()
                val taskList by viewModel.taskList.collectAsStateWithLifecycle()
                val bookmarkList by viewModel.bookmarkList.collectAsStateWithLifecycle()
                val testRecordList by viewModel.testRecordList.collectAsStateWithLifecycle()
                val streakData by viewModel.streakData.collectAsStateWithLifecycle()
                val completedPracticals by viewModel.completedPracticals.collectAsStateWithLifecycle()
                val completedUnits by viewModel.completedUnits.collectAsStateWithLifecycle()
                val calculationHistory by viewModel.calculationHistory.collectAsStateWithLifecycle()
                val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
                val isChatLoading by viewModel.isChatLoading.collectAsStateWithLifecycle()

                var currentRoute by remember { mutableStateOf("home") }
                var selectedSubjectForNotes by remember { mutableStateOf<String?>(null) }
                var selectedFormulaCategory by remember { mutableStateOf("All") }
                var selectedMcqSubject by remember { mutableStateOf<String?>(null) }
                var activeAiContext by remember { mutableStateOf("") }

                // Check onboarding status
                if (profile?.isOnboarded != true) {
                    OnboardingScreen(
                        onComplete = { name, sem, branch, yr, college, rollNo, scheme ->
                            viewModel.updateProfile(name, sem, branch, yr, college, rollNo, scheme)
                            currentRoute = "home"
                        }
                    )
                } else {
                    // Back handler: if not on home, back returns to home
                    BackHandler(enabled = currentRoute != "home") {
                        currentRoute = "home"
                    }

                    val bottomNavItems = listOf(
                        BottomNavItem("home", "Home", Icons.Outlined.Home),
                        BottomNavItem("subjects", "Subjects", Icons.AutoMirrored.Filled.MenuBook),
                        BottomNavItem("calculators", "Tools", Icons.Outlined.Build),
                        BottomNavItem("practicals", "Practicals", Icons.Outlined.Science),
                        BottomNavItem("profile", "Profile", Icons.Outlined.Person)
                    )

                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        // Mechanical Precision Icon: Industrial Orange
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = IndustrialOrangeSubtle,
                                            modifier = Modifier.size(34.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.Engineering,
                                                    contentDescription = "MECHMATE Gear",
                                                    tint = IndustrialOrange,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "MECH",
                                                fontWeight = FontWeight.Black,
                                                letterSpacing = 1.sp,
                                                fontSize = 19.sp,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "MATE",
                                                fontWeight = FontWeight.Black,
                                                letterSpacing = 1.sp,
                                                fontSize = 19.sp,
                                                color = IndustrialOrange
                                            )
                                        }
                                    }
                                },
                                actions = {
                                    IconButton(
                                        onClick = { currentRoute = "search" },
                                        modifier = Modifier.testTag("topbar_search_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Search,
                                            contentDescription = "Search",
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { currentRoute = "bookmarks" },
                                        modifier = Modifier.testTag("topbar_bookmarks_btn")
                                    ) {
                                        Icon(
                                            imageVector = if (bookmarkList.isNotEmpty()) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                            contentDescription = "Bookmarks",
                                            tint = if (bookmarkList.isNotEmpty()) IndustrialOrange else MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { currentRoute = "ask_ai" },
                                        modifier = Modifier.testTag("topbar_ai_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.AutoAwesome,
                                            contentDescription = "Ask MECHMATE AI",
                                            tint = IndustrialOrange,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    actionIconContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        },
                        bottomBar = {
                            Surface(
                                shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                shadowElevation = 8.dp
                            ) {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 0.dp,
                                    modifier = Modifier.clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                                ) {
                                    bottomNavItems.forEach { item ->
                                        val isSelected = currentRoute == item.route
                                        NavigationBarItem(
                                            selected = isSelected,
                                            onClick = { currentRoute = item.route },
                                            icon = {
                                                Icon(
                                                    imageVector = item.icon,
                                                    contentDescription = item.title,
                                                    tint = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = item.title,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                    color = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    fontSize = 11.sp
                                                )
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                indicatorColor = IndustrialOrangeSubtle,
                                                selectedIconColor = IndustrialOrange,
                                                selectedTextColor = IndustrialOrange,
                                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                            ),
                                            modifier = Modifier.testTag("nav_${item.route}")
                                        )
                                    }
                                }
                            }
                        },
                        floatingActionButton = {
                            if (currentRoute != "ask_ai") {
                                FloatingActionButton(
                                    onClick = { currentRoute = "ask_ai" },
                                    containerColor = IndustrialOrange,
                                    contentColor = Color.White,
                                    shape = CircleShape,
                                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                                    modifier = Modifier
                                        .padding(bottom = 8.dp)
                                        .testTag("fab_ask_ai")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AutoAwesome,
                                        contentDescription = "Ask AI Assistant",
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            when (currentRoute) {
                                "home" -> HomeScreen(
                                    profile = profile,
                                    attendanceList = attendanceList,
                                    timetableList = timetableList,
                                    taskList = taskList,
                                    testRecords = testRecordList,
                                    streakData = streakData,
                                    onNavigateTo = { route -> currentRoute = route }
                                )

                                "subjects" -> SubjectsScreen(
                                    initialSemester = profile?.semester ?: 3,
                                    completedUnits = completedUnits,
                                    onToggleUnitCompletion = { subId, unitNo ->
                                        viewModel.toggleUnitCompletion(subId, unitNo)
                                    },
                                    onNavigateToNotes = { subId ->
                                        selectedSubjectForNotes = subId
                                        currentRoute = "notes"
                                    },
                                    onNavigateToFormula = { cat ->
                                        selectedFormulaCategory = cat
                                        currentRoute = "formulas"
                                    },
                                    onNavigateToMcq = { subName ->
                                        selectedMcqSubject = subName
                                        currentRoute = "mcq"
                                    },
                                    onNavigateToPractical = { currentRoute = "practicals" },
                                    onNavigateToViva = { currentRoute = "viva" },
                                    onNavigateToPyq = { currentRoute = "pyq" },
                                    onAskAi = { prompt ->
                                        activeAiContext = "Diploma Mechanical Engineering Subjects"
                                        currentRoute = "ask_ai"
                                        viewModel.sendChatMessage(prompt)
                                    }
                                )

                                "notes" -> NotesScreen(
                                    initialSubjectId = selectedSubjectForNotes,
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    }
                                )

                                "formulas" -> FormulaBankScreen(
                                    initialCategory = selectedFormulaCategory,
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    },
                                    onNavigateToCalculator = {
                                        currentRoute = "calculators"
                                    },
                                    onExplainWithAi = { formulaTitle ->
                                        activeAiContext = "Formula: $formulaTitle"
                                        currentRoute = "ask_ai"
                                        viewModel.sendChatMessage("Explain the engineering formula: $formulaTitle with step-by-step substitution, derivations, and MSBTE examination tips.")
                                    }
                                )

                                "calculators" -> CalculatorsScreen(
                                    historyList = calculationHistory,
                                    onSaveCalculation = { title, cat, inp, form, sub, calc, ans, unit ->
                                        viewModel.saveCalculation(title, cat, inp, form, sub, calc, ans, unit)
                                    },
                                    onClearHistory = {
                                        viewModel.clearCalculationHistory()
                                    }
                                )

                                "attendance" -> AttendanceScreen(
                                    attendanceList = attendanceList,
                                    onMarkLecture = { record, attended ->
                                        viewModel.markLecture(record, attended)
                                    },
                                    onAddSubject = { name, total, attended, tgt ->
                                        viewModel.addAttendanceRecord(name, total, attended, tgt)
                                    },
                                    onDeleteSubject = { record ->
                                        viewModel.deleteAttendanceRecord(record)
                                    },
                                    onUpdateTarget = { record, target ->
                                        viewModel.updateAttendanceTarget(record, target)
                                    }
                                )

                                "timetable" -> TimetableScreen(
                                    timetableList = timetableList,
                                    onAddEntry = { entry -> viewModel.addTimetableEntry(entry) },
                                    onDeleteEntry = { entry -> viewModel.deleteTimetableEntry(entry) },
                                    onEditEntry = { entry -> viewModel.updateTimetableEntry(entry) }
                                )

                                "mcq" -> McqScreen(
                                    initialSubject = selectedMcqSubject,
                                    testHistory = testRecordList,
                                    onSaveTestRecord = { sub, top, score, total, sec ->
                                        viewModel.recordMcqResult(sub, top, score, total, sec)
                                    },
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    }
                                )

                                "viva" -> VivaScreen(
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    }
                                )

                                "practicals" -> PracticalScreen(
                                    completedPracticals = completedPracticals,
                                    onToggleCompleted = { id -> viewModel.togglePracticalComplete(id) },
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    },
                                    onAskAi = { prompt ->
                                        activeAiContext = "Mechanical Lab Practical"
                                        currentRoute = "ask_ai"
                                        viewModel.sendChatMessage(prompt)
                                    }
                                )

                                "pyq" -> PyqScreen(
                                    onAskAi = { prompt ->
                                        activeAiContext = "MSBTE Previous Year Examination Papers"
                                        currentRoute = "ask_ai"
                                        viewModel.sendChatMessage(prompt)
                                    }
                                )

                                "projects" -> ProjectHubScreen(
                                    isBookmarked = { type, id -> viewModel.isBookmarked(type, id) },
                                    onToggleBookmark = { type, id, title, sub, cat ->
                                        viewModel.toggleBookmark(type, id, title, sub, cat)
                                    }
                                )

                                "placement" -> PlacementScreen()

                                "cgpa" -> CgpaScreen()

                                "tasks" -> StudyPlannerScreen(
                                    taskList = taskList,
                                    streakData = streakData,
                                    onToggleTaskStatus = { task -> viewModel.toggleTaskStatus(task) },
                                    onDeleteTask = { task -> viewModel.deleteTask(task) },
                                    onAddTask = { title, sub, top, prio, due ->
                                        viewModel.addTask(title, sub, top, prio, due)
                                    },
                                    onUpdateTask = { task -> viewModel.updateTask(task) }
                                )

                                "ask_ai" -> AskAiScreen(
                                    messages = chatMessages,
                                    isLoading = isChatLoading,
                                    onSendMessage = { query -> viewModel.sendChatMessage(query) },
                                    currentContext = activeAiContext
                                )

                                "bookmarks" -> BookmarksScreen(
                                    bookmarks = bookmarkList,
                                    onRemoveBookmark = { type, id ->
                                        viewModel.toggleBookmark(type, id, "", "", "")
                                    },
                                    onNavigateToItem = { type, id ->
                                        when (type) {
                                            "FORMULA" -> currentRoute = "formulas"
                                            "NOTE" -> currentRoute = "notes"
                                            "MCQ" -> currentRoute = "mcq"
                                            "VIVA" -> currentRoute = "viva"
                                            "PRACTICAL" -> currentRoute = "practicals"
                                            "PROJECT" -> currentRoute = "projects"
                                            "PYQ" -> currentRoute = "pyq"
                                        }
                                    }
                                )

                                "search" -> GlobalSearchScreen(
                                    onNavigateToRoute = { route -> currentRoute = route },
                                    onBack = { currentRoute = "home" }
                                )

                                "profile" -> ProfileScreen(
                                    profile = profile,
                                    streakData = streakData,
                                    currentThemeMode = themeMode,
                                    onSelectThemeMode = { mode ->
                                        viewModel.setThemeMode(mode)
                                    },
                                    onUpdateProfile = { name, sem, branch, yr, college, rollNo, scheme ->
                                        viewModel.updateProfile(name, sem, branch, yr, college, rollNo, scheme)
                                    },
                                    onResetData = {
                                        viewModel.resetAppData()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
