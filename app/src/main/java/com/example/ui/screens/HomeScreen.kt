package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.MsbteNoticeBanner
import com.example.ui.components.PrecisionDivider
import com.example.ui.components.PrecisionTag
import com.example.ui.components.SectionHeader
import com.example.ui.theme.*
import java.util.*

private data class QuickActionItem(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val category: String,
    val secondaryBlue: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    profile: StudentProfile?,
    attendanceList: List<AttendanceRecord>,
    timetableList: List<TimetableEntry>,
    taskList: List<StudyTask>,
    testRecords: List<TestRecord>,
    streakData: StudyStreakData?,
    onNavigateTo: (String) -> Unit
) {
    val studentName = profile?.name?.ifBlank { "Mechanical Student" } ?: "Mechanical Student"
    val semester = profile?.semester ?: 3
    val scheme = profile?.scheme ?: "K-Scheme"

    // Time greeting
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    val greeting = when {
        hour < 12 -> "Good Morning"
        hour < 17 -> "Good Afternoon"
        else -> "Good Evening"
    }

    // Calculations
    val totalLectures = attendanceList.sumOf { it.totalLectures }
    val attendedLectures = attendanceList.sumOf { it.attendedLectures }
    val overallAttendance = if (totalLectures > 0) (attendedLectures.toFloat() / totalLectures) * 100f else 84.7f

    val completedTasks = taskList.filter { it.status == "COMPLETED" }
    val pendingTasks = taskList.filter { it.status != "COMPLETED" }
    val studyProgress = if (taskList.isNotEmpty()) {
        (completedTasks.size.toFloat() / taskList.size * 100f).toInt()
    } else 68

    val avgAccuracy = if (testRecords.isNotEmpty()) {
        testRecords.map { it.accuracy }.average().toInt()
    } else 82

    // Next Class
    val nextClass = timetableList.firstOrNull { it.batchOrType != "Tutorial" } ?: timetableList.firstOrNull()

    // Top pending task
    val topPendingTask = pendingTasks.firstOrNull()

    // Quick Actions Filter
    var selectedActionCategory by remember { mutableStateOf("All") }
    val actionCategories = listOf("All", "Study", "Tools", "Practical", "Career")

    val allQuickActions = remember {
        listOf(
            // STUDY
            QuickActionItem("Notes", Icons.AutoMirrored.Filled.MenuBook, "notes", "Study"),
            QuickActionItem("Subjects", Icons.Outlined.School, "subjects", "Study", secondaryBlue = true),
            QuickActionItem("Formula Bank", Icons.Outlined.Functions, "formulas", "Study"),
            QuickActionItem("MCQ Practice", Icons.Outlined.Quiz, "mcq", "Study"),
            QuickActionItem("PYQ Papers", Icons.Outlined.Description, "pyq", "Study", secondaryBlue = true),
            // TOOLS
            QuickActionItem("Calculators", Icons.Outlined.Calculate, "calculators", "Tools"),
            QuickActionItem("Unit Converter", Icons.Outlined.SwapHoriz, "calculators", "Tools", secondaryBlue = true),
            QuickActionItem("Attendance", Icons.Outlined.CheckCircle, "attendance", "Tools"),
            QuickActionItem("Timetable", Icons.Outlined.CalendarToday, "timetable", "Tools"),
            QuickActionItem("SGPA / CGPA", Icons.Outlined.Grade, "cgpa", "Tools", secondaryBlue = true),
            // PRACTICAL
            QuickActionItem("Practicals", Icons.Outlined.Science, "practicals", "Practical"),
            QuickActionItem("Viva Bank", Icons.Outlined.RecordVoiceOver, "viva", "Practical", secondaryBlue = true),
            // CAREER
            QuickActionItem("Projects Hub", Icons.Outlined.Lightbulb, "projects", "Career"),
            QuickActionItem("Placement", Icons.Outlined.WorkOutline, "placement", "Career", secondaryBlue = true),
            QuickActionItem("Resume & CV", Icons.Outlined.Badge, "placement", "Career")
        )
    }

    val filteredActions = remember(selectedActionCategory) {
        if (selectedActionCategory == "All") allQuickActions
        else allQuickActions.filter { it.category == selectedActionCategory }
    }

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header: Greeting & Profile Summary
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "MECH",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.2.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "MATE",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.2.sp,
                                color = IndustrialOrange
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "•  $greeting",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = studentName,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Mechanical Engineering",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = " • ",
                                color = MaterialTheme.colorScheme.outline
                            )
                            Text(
                                text = "Semester $semester",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = EngineeringBlue
                            )
                            Text(
                                text = " • ",
                                color = MaterialTheme.colorScheme.outline
                            )
                            Text(
                                text = scheme,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = IndustrialOrange
                            )
                        }
                    }

                    // Streak Badge: Clean Industrial Precision pill
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .clickable { onNavigateTo("tasks") }
                            .testTag("streak_badge")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Study Streak",
                                tint = IndustrialOrange,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${streakData?.currentStreak ?: 4}d",
                                fontWeight = FontWeight.Bold,
                                color = IndustrialOrange,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            // MSBTE Verified Framework Banner
            item {
                MsbteNoticeBanner(
                    metadata = ContentSourceMetadata.VERIFIED_MSBTE
                )
            }

            // =========================================================================
            // 4. ACADEMIC OVERVIEW CARD (Clean White Industrial Dashboard)
            // =========================================================================
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("academic_overview_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // Section Tag & Academic Scheme Indicator
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "ACADEMIC OVERVIEW",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                PrecisionTag(text = "MSBTE-K", color = EngineeringBlue)
                            }
                            Text(
                                text = "Sem $semester",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // 4 Metrics Grid: 2x2
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Attendance
                            IndustrialMetricTile(
                                title = "Attendance",
                                value = "${String.format("%.1f", overallAttendance)}%",
                                status = if (overallAttendance >= 75f) "Target ≥ 75%" else "Action Needed",
                                statusColor = if (overallAttendance >= 75f) EngineeringGreen else EngineeringRed,
                                progressFraction = (overallAttendance / 100f).coerceIn(0f, 1f),
                                progressColor = if (overallAttendance >= 75f) EngineeringGreen else EngineeringRed,
                                modifier = Modifier.weight(1f),
                                onClick = { onNavigateTo("attendance") }
                            )

                            // Study Progress
                            IndustrialMetricTile(
                                title = "Study Progress",
                                value = "$studyProgress%",
                                status = "${completedTasks.size}/${taskList.size.coerceAtLeast(1)} Tasks Done",
                                statusColor = IndustrialOrange,
                                progressFraction = (studyProgress / 100f).coerceIn(0f, 1f),
                                progressColor = IndustrialOrange,
                                modifier = Modifier.weight(1f),
                                onClick = { onNavigateTo("tasks") }
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // MCQ Accuracy
                            IndustrialMetricTile(
                                title = "MCQ Accuracy",
                                value = "$avgAccuracy%",
                                status = "${testRecords.size} Tests Solved",
                                statusColor = EngineeringBlue,
                                progressFraction = (avgAccuracy / 100f).coerceIn(0f, 1f),
                                progressColor = EngineeringBlue,
                                modifier = Modifier.weight(1f),
                                onClick = { onNavigateTo("mcq") }
                            )

                            // Study Streak
                            IndustrialMetricTile(
                                title = "Study Streak",
                                value = "${streakData?.currentStreak ?: 4} Days",
                                status = "Longest: ${streakData?.longestStreak ?: 7}d",
                                statusColor = IndustrialOrange,
                                progressFraction = ((streakData?.currentStreak ?: 4).toFloat() / 14f).coerceIn(0f, 1f),
                                progressColor = IndustrialOrange,
                                modifier = Modifier.weight(1f),
                                onClick = { onNavigateTo("tasks") }
                            )
                        }
                    }
                }
            }

            // =========================================================================
            // TODAY'S FOCUS (Engineering Schedule & Priorities)
            // =========================================================================
            item {
                SectionHeader(
                    title = "Today's Focus",
                    subtitle = "Priorities for your day"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // 1. Next Class
                        FocusRowItem(
                            icon = Icons.Outlined.Schedule,
                            accentColor = EngineeringBlue,
                            tag = "NEXT CLASS",
                            title = nextClass?.subjectName ?: "Strength of Materials (SOM)",
                            subtitle = "${nextClass?.startTime ?: "09:00 AM - 10:00 AM"} • ${nextClass?.roomNo ?: "Mech Hall 2"} (${nextClass?.teacherName ?: "Prof. S. Patil"})",
                            onClick = { onNavigateTo("timetable") }
                        )

                        PrecisionDivider()

                        // 2. Pending Study Task
                        FocusRowItem(
                            icon = Icons.Outlined.TaskAlt,
                            accentColor = IndustrialOrange,
                            tag = "PENDING TASK",
                            title = topPendingTask?.title ?: "Revise Bending Stress & Shear Stress formulas",
                            subtitle = "${topPendingTask?.subjectName ?: "SOM"} • Due ${topPendingTask?.deadline ?: "Tomorrow"} • ${topPendingTask?.priority ?: "High"} Priority",
                            onClick = { onNavigateTo("tasks") }
                        )

                        PrecisionDivider()

                        // 3. Recommended Study Topic
                        FocusRowItem(
                            icon = Icons.Outlined.AutoAwesome,
                            accentColor = EngineeringGreen,
                            tag = "RECOMMENDED TOPIC",
                            title = "SOM: Bending Equation Numerical Practice",
                            subtitle = "Unit 3 • High weightage (14 Marks in MSBTE Theory Exam)",
                            onClick = { onNavigateTo("formulas") }
                        )
                    }
                }
            }

            // =========================================================================
            // 7. QUICK ACTIONS (Compact Premium Industrial Tiles)
            // =========================================================================
            item {
                SectionHeader(
                    title = "Quick Actions",
                    subtitle = "MSBTE Study Tools & Modules"
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Category Filter Tabs (Horizontal Pill Selector)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(actionCategories) { category ->
                        val isSelected = selectedActionCategory == category
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier.clickable { selectedActionCategory = category }
                        ) {
                            Text(
                                text = category,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Compact Premium Tiles: 4-Column Grid
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    filteredActions.chunked(4).forEach { rowActions ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowActions.forEach { action ->
                                CompactIndustrialTile(
                                    title = action.title,
                                    icon = action.icon,
                                    isSecondary = action.secondaryBlue,
                                    modifier = Modifier.weight(1f),
                                    testTag = "quick_${action.route}",
                                    onClick = { onNavigateTo(action.route) }
                                )
                            }
                            repeat(4 - rowActions.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // =========================================================================
            // RECOMMENDED FOR YOU (Contextual Engineering Cards)
            // =========================================================================
            item {
                SectionHeader(
                    title = "Recommended for You",
                    subtitle = "Tailored to your Semester $semester goals"
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Card 1: Attendance Check
                val lowAttendanceSubject = attendanceList.firstOrNull { it.percentage < it.targetPercentage }
                if (lowAttendanceSubject != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateTo("attendance") },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(EngineeringRedSubtle),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.WarningAmber,
                                    contentDescription = null,
                                    tint = EngineeringRed,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Attendance Alert: ${lowAttendanceSubject.subjectName}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Current: ${String.format("%.1f", lowAttendanceSubject.percentage)}% • Target: ${lowAttendanceSubject.targetPercentage}%",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = EngineeringRed
                                )
                            }
                            Icon(
                                imageVector = Icons.Outlined.ChevronRight,
                                contentDescription = "View",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Card 2: Interactive Practical Lab
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateTo("practicals") },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(EngineeringBlueSubtle),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Science,
                                contentDescription = null,
                                tint = EngineeringBlue,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Practical Lab: UTM Tensile Test",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Enter specimen readings to compute Yield Stress & % Elongation instantly.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.Outlined.ChevronRight,
                            contentDescription = "View",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Metric tile with subtle colored indicator and a clean thin progress bar.
 */
@Composable
private fun IndustrialMetricTile(
    title: String,
    value: String,
    status: String,
    statusColor: Color,
    progressFraction: Float,
    progressColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.8f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))

            // Thin progress indicator
            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(RoundedCornerShape(1.5.dp)),
                color = progressColor,
                trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = status,
                style = MaterialTheme.typography.labelSmall,
                color = statusColor,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FocusRowItem(
    icon: ImageVector,
    accentColor: Color,
    tag: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(accentColor.copy(alpha = 0.10f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = tag,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = accentColor,
                letterSpacing = 0.5.sp
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Icon(
            imageVector = Icons.Outlined.ChevronRight,
            contentDescription = "Go",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
    }
}

/**
 * Compact premium tile for Quick Actions:
 * - White/Surface background
 * - Subtle border
 * - Graphite icon (or Engineering Blue for secondary actions)
 * - Clear label
 */
@Composable
private fun CompactIndustrialTile(
    title: String,
    icon: ImageVector,
    isSecondary: Boolean = false,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    val iconColor = if (isSecondary) EngineeringBlue else MaterialTheme.colorScheme.onSurface
    val iconBgColor = if (isSecondary) EngineeringBlueSubtle else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)

    Card(
        modifier = modifier
            .testTag(testTag)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
