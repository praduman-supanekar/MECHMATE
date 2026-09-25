package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AttendanceRecord
import com.example.data.model.ContentSourceMetadata
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.SourceMetadataBanner
import com.example.ui.theme.*
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceScreen(
    attendanceList: List<AttendanceRecord>,
    onMarkLecture: (record: AttendanceRecord, attended: Boolean) -> Unit,
    onAddSubject: (subjectName: String, total: Int, attended: Int, target: Int) -> Unit,
    onDeleteSubject: (record: AttendanceRecord) -> Unit,
    onUpdateTarget: ((record: AttendanceRecord, newTarget: Int) -> Unit)? = null
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var globalTarget by remember { mutableIntStateOf(75) }
    val targetOptions = listOf(75, 80, 85, 90)

    val totalLecturesAll = attendanceList.sumOf { it.totalLectures }
    val attendedLecturesAll = attendanceList.sumOf { it.attendedLectures }
    val overallPercentage = if (totalLecturesAll > 0) {
        (attendedLecturesAll.toFloat() / totalLecturesAll.toFloat()) * 100f
    } else 0f

    // Overall safe miss / need calculation
    val overallTargetFrac = globalTarget / 100.0
    val overallCanMiss = if (totalLecturesAll > 0 && overallPercentage >= globalTarget) {
        max(0, floor(attendedLecturesAll / overallTargetFrac - totalLecturesAll).toInt())
    } else 0

    val overallNeedAttend = if (totalLecturesAll > 0 && overallPercentage < globalTarget) {
        max(0, ceil((overallTargetFrac * totalLecturesAll - attendedLecturesAll) / (1.0 - overallTargetFrac)).toInt())
    } else 0

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Attendance 2.0",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Smart Predictive Compliance & Defaulter Prevention",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                FloatingActionButton(
                    onClick = { showAddDialog = true },
                    containerColor = MechOrange,
                    contentColor = Color.White,
                    modifier = Modifier
                        .size(46.dp)
                        .testTag("add_attendance_fab")
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Subject")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Overall Attendance Hero Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("attendance_hero_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MechCharcoal)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Overall Attendance",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "$attendedLecturesAll of $totalLecturesAll Total Lectures • Target: $globalTarget%",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF94A3B8)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (overallPercentage >= globalTarget) MechGreen.copy(alpha = 0.2f) else MechRed.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = if (overallPercentage >= globalTarget) {
                                    "Safe for Final Exam • Can safely miss $overallCanMiss lectures"
                                } else {
                                    "Defaulter Alert! Must attend $overallNeedAttend consecutive classes"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (overallPercentage >= globalTarget) MechGreen else MechRed,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(if (overallPercentage >= globalTarget) MechGreen.copy(alpha = 0.15f) else MechRed.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${String.format("%.1f", overallPercentage)}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = if (overallPercentage >= globalTarget) MechGreen else MechRed
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Target Attendance Selector Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Compliance Target:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    targetOptions.forEach { tgt ->
                        FilterChip(
                            selected = globalTarget == tgt,
                            onClick = { globalTarget = tgt },
                            label = { Text("$tgt%") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MechOrange,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            SourceMetadataBanner(
                metadata = ContentSourceMetadata.VERIFIED_MSBTE.copy(
                    notes = "MSBTE Regulation: 75% attendance mandatory in theory & lab practicals to qualify for end-semester exams."
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(attendanceList) { record ->
                    val tgt = record.targetPercentage
                    val pct = record.percentage
                    val isSafe = pct >= tgt

                    val canMissCount = record.lecturesCanMiss
                    val needAttendCount = record.lecturesNeededForTarget

                    val statusColor = when {
                        pct >= tgt -> MechGreen
                        pct >= tgt - 10 -> MechAmber
                        else -> MechRed
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("attendance_item_${record.id}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = record.subjectName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${record.attendedLectures} / ${record.totalLectures} attended • Target: $tgt%",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "${String.format("%.1f", pct)}%",
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Black,
                                        color = statusColor
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (isSafe) MechGreen.copy(alpha = 0.15f) else MechRed.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = if (isSafe) "Can Miss Next: YES" else "Can Miss Next: NO",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSafe) MechGreen else MechRed,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Linear progress indicator
                            LinearProgressIndicator(
                                progress = { (pct / 100f).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = statusColor,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // Predictive Analysis Box
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = if (isSafe) Icons.Default.CheckCircle else Icons.Default.Warning,
                                            contentDescription = null,
                                            tint = statusColor,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = when {
                                                record.totalLectures == 0 -> "No lectures conducted yet. Mark attendance as classes progress."
                                                isSafe -> "Yes! You can safely miss $canMissCount lecture(s) without dropping below $tgt%."
                                                else -> "No! You must attend $needAttendCount consecutive lecture(s) to reach $tgt%."
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Subject Target Selector
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Target Criterion:",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    targetOptions.forEach { option ->
                                        val isSelected = tgt == option
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                            modifier = Modifier.clickable {
                                                onUpdateTarget?.invoke(record, option)
                                            }
                                        ) {
                                            Text(
                                                text = "$option%",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Quick Action Buttons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onMarkLecture(record, true) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(40.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MechGreen),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("+1 Attended", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }

                                OutlinedButton(
                                    onClick = { onMarkLecture(record, false) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(40.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp), tint = MechRed)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("+1 Missed", fontSize = 12.sp, color = MechRed, fontWeight = FontWeight.Bold)
                                }

                                IconButton(
                                    onClick = { onDeleteSubject(record) },
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = Color(0xFF94A3B8))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var subName by remember { mutableStateOf("") }
        var totLec by remember { mutableStateOf("30") }
        var attLec by remember { mutableStateOf("25") }
        var tgtPct by remember { mutableStateOf(globalTarget.toString()) }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Subject Attendance", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = subName,
                        onValueChange = { subName = it },
                        label = { Text("Subject Name") },
                        placeholder = { Text("e.g. Theory of Machines") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = attLec,
                            onValueChange = { attLec = it },
                            label = { Text("Attended") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = totLec,
                            onValueChange = { totLec = it },
                            label = { Text("Total") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                    OutlinedTextField(
                        value = tgtPct,
                        onValueChange = { tgtPct = it },
                        label = { Text("Target % (e.g. 75, 80, 85)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (subName.isNotBlank()) {
                            onAddSubject(
                                subName,
                                totLec.toIntOrNull() ?: 0,
                                attLec.toIntOrNull() ?: 0,
                                tgtPct.toIntOrNull() ?: globalTarget
                            )
                            showAddDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MechOrange)
                ) {
                    Text("Add Subject")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
