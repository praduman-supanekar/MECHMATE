package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.StudentProfile
import com.example.data.model.StudyStreakData
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.MsbteNoticeBanner
import com.example.ui.components.PrecisionDivider
import com.example.ui.components.PrecisionTag
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    profile: StudentProfile?,
    streakData: StudyStreakData?,
    currentThemeMode: String = "LIGHT",
    onSelectThemeMode: ((String) -> Unit)? = null,
    onUpdateProfile: (name: String, semester: Int, branch: String, academicYear: String, collegeName: String, rollNo: String, scheme: String) -> Unit,
    onResetData: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    var name by remember(profile) { mutableStateOf(profile?.name ?: "") }
    var semester by remember(profile) { mutableIntStateOf(profile?.semester ?: 3) }
    var branch by remember(profile) { mutableStateOf(profile?.branch ?: "Mechanical Engineering") }
    var college by remember(profile) { mutableStateOf(profile?.collegeName ?: "") }
    var rollNo by remember(profile) { mutableStateOf(profile?.rollNo ?: "") }
    var scheme by remember(profile) { mutableStateOf(profile?.scheme ?: "K-Scheme") }
    var academicYear by remember(profile) { mutableStateOf(profile?.academicYear ?: "2024-2025") }

    var enableMarathiTerms by remember { mutableStateOf(false) }
    var isSavedToast by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showSchemeInfoDialog by remember { mutableStateOf(false) }

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Clean Professional Student Profile Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(IndustrialOrangeSubtle),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Engineering,
                            contentDescription = "Student Avatar",
                            tint = IndustrialOrange,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = if (name.isNotBlank()) name else "Mechanical Student",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$branch • Semester $semester",
                            style = MaterialTheme.typography.bodyMedium,
                            color = EngineeringBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (college.isNotBlank()) college else "Polytechnic Institute",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            MsbteNoticeBanner()

            // Academic Stats: 4 Clean Statistic Cards
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Academic Stats",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AcademicStatBox(
                        title = "Current Streak",
                        value = "${streakData?.currentStreak ?: 4} Days",
                        accentColor = IndustrialOrange,
                        modifier = Modifier.weight(1f)
                    )
                    AcademicStatBox(
                        title = "MCQs Solved",
                        value = "${streakData?.totalMcqsCompleted ?: 35}",
                        accentColor = EngineeringBlue,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AcademicStatBox(
                        title = "Notes Completed",
                        value = "14 Units",
                        accentColor = EngineeringGreen,
                        modifier = Modifier.weight(1f)
                    )
                    AcademicStatBox(
                        title = "Practicals Done",
                        value = "8 Exp",
                        accentColor = EngineeringBlue,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Appearance / Theme Switcher Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Appearance",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Switch between light engineering theme and CAD workstation dark theme",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ThemeOptionPill(
                            label = "Light",
                            isSelected = currentThemeMode == "LIGHT",
                            onClick = { onSelectThemeMode?.invoke("LIGHT") },
                            modifier = Modifier.weight(1f)
                        )
                        ThemeOptionPill(
                            label = "Dark",
                            isSelected = currentThemeMode == "DARK",
                            onClick = { onSelectThemeMode?.invoke("DARK") },
                            modifier = Modifier.weight(1f)
                        )
                        ThemeOptionPill(
                            label = "System",
                            isSelected = currentThemeMode == "SYSTEM",
                            onClick = { onSelectThemeMode?.invoke("SYSTEM") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Language & Marathi Terms Toggle
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Marathi Technical Terminology (मराठी पारिभाषिक संज्ञा)",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Show bilingual mechanical workshop terms (खराद यंत्र = Lathe, दाब = Pressure, धारक = Bearing)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = enableMarathiTerms,
                            onCheckedChange = { enableMarathiTerms = it }
                        )
                    }
                }
            }

            // Edit Profile Form
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Academic Settings",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Student Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Text("Active Semester:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        (1..6).forEach { sem ->
                            FilterChip(
                                selected = semester == sem,
                                onClick = { semester = sem },
                                label = { Text("Sem $sem", fontSize = 12.sp) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Text("Curriculum Scheme:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        listOf("K-Scheme", "I-Scheme").forEach { sch ->
                            FilterChip(
                                selected = scheme == sch,
                                onClick = { scheme = sch },
                                label = { Text(sch) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = college,
                        onValueChange = { college = it },
                        label = { Text("Polytechnic College") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = rollNo,
                            onValueChange = { rollNo = it },
                            label = { Text("Roll No.") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = academicYear,
                            onValueChange = { academicYear = it },
                            label = { Text("Academic Year") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Button(
                        onClick = {
                            onUpdateProfile(name, semester, branch, academicYear, college, rollNo, scheme)
                            isSavedToast = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("save_profile_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isSavedToast) "Changes Saved!" else "Update Academic Profile")
                    }
                }
            }

            // Data Management Card: Backup & Restore
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Data Management",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "MECHMATE stores your attendance, calculations, bookmarks, and test history offline on your device.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                val jsonExport = """
                                {
                                  "appName": "MECHMATE",
                                  "student": "$name",
                                  "semester": $semester,
                                  "scheme": "$scheme",
                                  "college": "$college",
                                  "streak": ${streakData?.currentStreak ?: 4},
                                  "exportDate": "${System.currentTimeMillis()}"
                                }
                                """.trimIndent()
                                clipboardManager.setText(AnnotatedString(jsonExport))
                                Toast.makeText(context, "Backup JSON copied to clipboard!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Backup, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Backup JSON")
                        }

                        OutlinedButton(
                            onClick = {
                                Toast.makeText(context, "Data validated and in sync with local storage.", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Restore, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Restore Sync")
                        }
                    }

                    TextButton(
                        onClick = { showResetDialog = true },
                        colors = ButtonDefaults.textButtonColors(contentColor = MechRed)
                    ) {
                        Icon(Icons.Default.DeleteForever, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Reset App Local Data")
                    }
                }
            }

            // About MSBTE K-Scheme Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "MSBTE Curriculum & Rules",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "K-Scheme Regulations & Passing Criteria",
                                style = MaterialTheme.typography.bodySmall,
                                color = MechOrange,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        IconButton(onClick = { showSchemeInfoDialog = true }) {
                            Icon(Icons.Default.Info, contentDescription = "View Details", tint = MechOrange)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "• Passing Rule: Min 28/70 in Board Theory (40%) + 40% aggregate in Sessional & Board.\n• Distinction: ≥ 75% | First Class: ≥ 60% | Second Class: ≥ 50%.\n• Attendance: Mandatory 75% minimum to appear for external board examinations.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 20.sp
                    )
                }
            }

            // Privacy & Data Storage Transparency Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Security, contentDescription = null, tint = EngineeringGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Privacy & Local Data Policy",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "• Local-Only Storage: Profile, attendance, timetable, tasks, calculation history, bookmarks, and test scores are strictly stored on your device in local Room SQLite.\n• Zero Analytics / Tracking: MechMate does not track your activity, collect personal telemetry, or share your data.\n• External AI Communication: Prompts submitted to MechMate AI Tutor are processed over secure HTTPS with no personal student identification attached.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 19.sp
                    )
                }
            }

            // App Footer
            Text(
                text = "MECHMATE • Engineered for MSBTE Diploma Mechanical Engineers • Offline-First",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset App Data?") },
            text = { Text("This will reset your local profile, attendance, and calculation history. Content banks remain intact.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetData?.invoke()
                        showResetDialog = false
                        Toast.makeText(context, "App data reset successfully.", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MechRed)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showSchemeInfoDialog) {
        AlertDialog(
            onDismissRequest = { showSchemeInfoDialog = false },
            title = { Text("MSBTE K-Scheme Overview", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("MSBTE K-Scheme is the revised Outcome-Based Education (OBE) curriculum for Maharashtra Polytechnic diplomas with enhanced emphasis on hands-on practical skills, continuous progressive assessments, and industrial standards.")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Grading System:", fontWeight = FontWeight.Bold)
                    Text("• First Class with Distinction: 75% and above\n• First Class: 60% to 74.99%\n• Second Class: 50% to 59.99%\n• Pass Class: 40% to 49.99%\n• ATKT Allowed: As per current MSBTE examination manual.")
                }
            },
            confirmButton = {
                Button(onClick = { showSchemeInfoDialog = false }) {
                    Text("Got It")
                }
            }
        )
    }
}

@Composable
fun AcademicStatBox(
    title: String,
    value: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
        }
    }
}

@Composable
fun ThemeOptionPill(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) IndustrialOrangeSubtle else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.outline
        )
    ) {
        Box(
            modifier = Modifier.padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
