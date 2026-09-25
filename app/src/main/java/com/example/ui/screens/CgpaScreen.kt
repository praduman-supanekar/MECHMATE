package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculator.CgpaCalculator
import com.example.domain.calculator.MultiSemesterEntry
import com.example.domain.calculator.SemesterSubjectEntry
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.MsbteNoticeBanner
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CgpaScreen() {
    var activeTab by remember { mutableIntStateOf(0) }
    val tabTitles = listOf("Semester SGPA", "Cumulative CGPA")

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

            Text(
                text = "Marks & CGPA Calculator",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "SGPA, Percentage & Cumulative CGPA Estimator",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            TabRow(
                selectedTabIndex = activeTab,
                containerColor = Color.Transparent,
                contentColor = MechOrange
            ) {
                tabTitles.forEachIndexed { idx, title ->
                    Tab(
                        selected = activeTab == idx,
                        onClick = { activeTab = idx },
                        text = { Text(title, fontWeight = FontWeight.SemiBold) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            MsbteNoticeBanner(text = CgpaCalculator.MSBTE_CGPA_NOTE)

            Spacer(modifier = Modifier.height(12.dp))

            if (activeTab == 0) {
                // Semester Marks / SGPA
                SemesterMarksCalculatorView()
            } else {
                // Cumulative CGPA
                CumulativeCgpaCalculatorView()
            }
        }
    }
}

@Composable
fun SemesterMarksCalculatorView() {
    val subjects = remember {
        mutableStateListOf(
            SemesterSubjectEntry("1", "Strength of Materials", 78, 100, 4),
            SemesterSubjectEntry("2", "Basic Mechanical Engg", 84, 100, 4),
            SemesterSubjectEntry("3", "Thermal Engineering", 72, 100, 4),
            SemesterSubjectEntry("4", "Engineering Drawing", 88, 100, 4),
            SemesterSubjectEntry("5", "Mechanical Workshop Practice", 45, 50, 2)
        )
    }

    val summary = remember(subjects.toList()) {
        CgpaCalculator.calculateSemesterSummary(subjects)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Results Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MechCharcoal)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Semester Performance Result",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("SGPA", style = MaterialTheme.typography.bodySmall, color = Color(0xFF94A3B8))
                        Text(
                            text = String.format("%.2f", summary.sgpa),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = MechOrange
                        )
                    }

                    Column {
                        Text("Percentage", style = MaterialTheme.typography.bodySmall, color = Color(0xFF94A3B8))
                        Text(
                            text = "${String.format("%.1f", summary.overallPercentage)}%",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = MechGreen
                        )
                    }

                    Column {
                        Text("Total Marks", style = MaterialTheme.typography.bodySmall, color = Color(0xFF94A3B8))
                        Text(
                            text = "${summary.totalMarksObtained}/${summary.totalMaxMarks}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MechGreen.copy(alpha = 0.2f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Class: ${summary.classAwarded}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MechGreen,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Semester Subjects (${subjects.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            TextButton(
                onClick = {
                    subjects.add(SemesterSubjectEntry(System.currentTimeMillis().toString(), "Elective Subject", 70, 100, 3))
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Subject", color = MechOrange, fontWeight = FontWeight.Bold)
            }
        }

        subjects.forEachIndexed { idx, sub ->
            var name by remember(sub.id) { mutableStateOf(sub.subjectName) }
            var marks by remember(sub.id) { mutableStateOf(sub.marksObtained.toString()) }
            var maxMarks by remember(sub.id) { mutableStateOf(sub.maxMarks.toString()) }
            var credits by remember(sub.id) { mutableStateOf(sub.credits.toString()) }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = {
                                name = it
                                subjects[idx] = sub.copy(subjectName = it)
                            },
                            label = { Text("Subject") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        IconButton(
                            onClick = { if (subjects.size > 1) subjects.removeAt(idx) }
                        ) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = Color(0xFF94A3B8))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = marks,
                            onValueChange = {
                                marks = it
                                val m = it.toIntOrNull() ?: 0
                                subjects[idx] = sub.copy(marksObtained = m)
                            },
                            label = { Text("Obtained") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = maxMarks,
                            onValueChange = {
                                maxMarks = it
                                val mx = it.toIntOrNull() ?: 100
                                subjects[idx] = sub.copy(maxMarks = mx)
                            },
                            label = { Text("Max") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = credits,
                            onValueChange = {
                                credits = it
                                val c = it.toIntOrNull() ?: 4
                                subjects[idx] = sub.copy(credits = c)
                            },
                            label = { Text("Credits") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Grade Point: ${sub.gradePoint} • ${sub.gradeLetter}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MechOrange,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun CumulativeCgpaCalculatorView() {
    val semesters = remember {
        mutableStateListOf(
            MultiSemesterEntry(1, 8.2f, 22),
            MultiSemesterEntry(2, 8.5f, 24),
            MultiSemesterEntry(3, 8.1f, 24),
            MultiSemesterEntry(4, 8.6f, 24),
            MultiSemesterEntry(5, 8.8f, 24),
            MultiSemesterEntry(6, 8.7f, 24)
        )
    }

    var conversionMultiplier by remember { mutableStateOf("9.5") }

    val (cgpa, percentage) = remember(semesters.toList(), conversionMultiplier) {
        val multiplier = conversionMultiplier.toFloatOrNull() ?: 9.5f
        CgpaCalculator.calculateCumulativeCgpa(semesters, multiplier)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MechCharcoal)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Cumulative CGPA Result",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Cumulative CGPA", style = MaterialTheme.typography.bodySmall, color = Color(0xFF94A3B8))
                        Text(
                            text = String.format("%.2f", cgpa),
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Black,
                            color = MechOrange
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Equiv. Percentage", style = MaterialTheme.typography.bodySmall, color = Color(0xFF94A3B8))
                        Text(
                            text = "${String.format("%.1f", percentage)}%",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Black,
                            color = MechGreen
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            value = conversionMultiplier,
            onValueChange = { conversionMultiplier = it },
            label = { Text("Formula Multiplier (Standard: 9.5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Text("Semester SGPA Inputs:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

        semesters.forEachIndexed { idx, sem ->
            var gpaStr by remember(sem.semesterNumber) { mutableStateOf(sem.sgpaOrGpa.toString()) }
            var credStr by remember(sem.semesterNumber) { mutableStateOf(sem.credits.toString()) }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Semester ${sem.semesterNumber}", fontWeight = FontWeight.Bold)

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.width(220.dp)
                    ) {
                        OutlinedTextField(
                            value = gpaStr,
                            onValueChange = {
                                gpaStr = it
                                val v = it.toFloatOrNull() ?: 0f
                                semesters[idx] = sem.copy(sgpaOrGpa = v)
                            },
                            label = { Text("SGPA") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = credStr,
                            onValueChange = {
                                credStr = it
                                val c = it.toIntOrNull() ?: 24
                                semesters[idx] = sem.copy(credits = c)
                            },
                            label = { Text("Credits") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                }
            }
        }
    }
}
