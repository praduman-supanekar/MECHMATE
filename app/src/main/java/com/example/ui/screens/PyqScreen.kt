package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.PyqBankData
import com.example.data.content.PyqPaper
import com.example.data.content.PyqQuestionItem
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.SourceBadge
import com.example.ui.components.SourceMetadataBanner
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PyqScreen(
    onAskAi: ((prompt: String) -> Unit)? = null
) {
    var selectedPaper by remember { mutableStateOf<PyqPaper?>(null) }
    var selectedPaperType by remember { mutableIntStateOf(0) } // 0: All, 1: Verified Archive, 2: Practice Papers
    var selectedYear by remember { mutableStateOf("All Years") }

    val filteredPapers = remember(selectedPaperType, selectedYear) {
        PyqBankData.papers.filter { paper ->
            val typeMatch = when (selectedPaperType) {
                1 -> paper.isVerified
                2 -> !paper.isVerified
                else -> true
            }
            val yearMatch = if (selectedYear == "All Years") true else paper.year == selectedYear
            typeMatch && yearMatch
        }
    }

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (selectedPaper == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Previous Year Papers (PYQ)",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "MSBTE 70-Mark Question Papers • Model Answers • Marking Schemes",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Verified vs Practice Filter Tabs
                TabRow(
                    selectedTabIndex = selectedPaperType,
                    containerColor = Color.Transparent,
                    contentColor = MechOrange
                ) {
                    Tab(
                        selected = selectedPaperType == 0,
                        onClick = { selectedPaperType = 0 },
                        text = { Text("All Papers", fontWeight = FontWeight.SemiBold) }
                    )
                    Tab(
                        selected = selectedPaperType == 1,
                        onClick = { selectedPaperType = 1 },
                        text = { Text("Verified MSBTE", fontWeight = FontWeight.SemiBold) }
                    )
                    Tab(
                        selected = selectedPaperType == 2,
                        onClick = { selectedPaperType = 2 },
                        text = { Text("Model Practice", fontWeight = FontWeight.SemiBold) }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                SourceMetadataBanner(
                    metadata = if (selectedPaperType == 2) {
                        com.example.data.model.ContentSourceMetadata.SAMPLE_PRACTICE.copy(
                            notes = "Practice model papers created by senior faculty for exam simulation."
                        )
                    } else {
                        com.example.data.model.ContentSourceMetadata.VERIFIED_MSBTE.copy(
                            notes = "Verified past MSBTE board question papers with official marking distributions."
                        )
                    }
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Year Filter Chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(PyqBankData.examYears) { yr ->
                        FilterChip(
                            selected = selectedYear == yr,
                            onClick = { selectedYear = yr },
                            label = { Text(yr) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MechOrange,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredPapers) { paper ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedPaper = paper }
                                .testTag("pyq_card_${paper.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (paper.isVerified) BlueprintBlue.copy(alpha = 0.15f) else Color(0xFFF59E0B).copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = "${paper.examType} ${paper.year} • Course: ${paper.courseCode}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (paper.isVerified) BlueprintBlue else Color(0xFFF59E0B),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    SourceBadge(metadata = paper.metadata)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = paper.subjectName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Total: ${paper.totalMarks} Marks • Duration: ${paper.timeDurationHours} • Sem ${paper.semester}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${paper.questions.size} Sections • Model Answers Available",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MechGreen,
                                        fontWeight = FontWeight.SemiBold
                                    )

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("Open Paper", color = MechOrange, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MechOrange, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Paper Detail View with Question by Question Breakdown
            val paper = selectedPaper!!

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { selectedPaper = null },
                        modifier = Modifier.testTag("back_from_paper_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${paper.subjectName} (${paper.courseCode})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${paper.examType} ${paper.year} • ${paper.totalMarks} Marks • ${paper.timeDurationHours}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MechOrange
                        )
                    }

                    SourceBadge(metadata = paper.metadata)
                }

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Topic Distribution Summary Card
                    if (paper.topicDistribution.isNotEmpty()) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Topic Marks Distribution:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintCyan
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(paper.topicDistribution.toList()) { (topic, marks) ->
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = MechCharcoal
                                            ) {
                                                Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                                    Text(topic, style = MaterialTheme.typography.labelSmall, color = Color(0xFFCBD5E1))
                                                    Text("$marks Marks", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MechOrange)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Question Sections
                    items(paper.questions) { section ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = BlueprintBlue.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = "Section Q.${section.sectionNumber}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintBlue,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = section.instruction,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                if (section.detailedQuestions.isNotEmpty()) {
                                    section.detailedQuestions.forEach { q ->
                                        PyqQuestionAccordionItem(
                                            item = q,
                                            subjectName = paper.subjectName,
                                            onAskAi = onAskAi
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                    }
                                } else {
                                    section.subQuestions.forEachIndexed { i, qText ->
                                        Text("(${('a' + i)}) $qText", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(vertical = 3.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PyqQuestionAccordionItem(
    item: PyqQuestionItem,
    subjectName: String = "MSBTE Mechanical",
    onAskAi: ((prompt: String) -> Unit)? = null
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = MechOrange.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "${item.marks} Marks",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MechOrange,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    if (item.repetitionTag != null) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = MechRed.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "★ ${item.repetitionTag}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MechRed,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = MechOrange,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.questionText,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = Color(0xFF334155))
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "MODEL ANSWER & SOLUTION:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = BlueprintCyan
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.modelAnswer,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFCBD5E1),
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MechCharcoal,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "Marking Scheme Breakdown:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MechGreen
                        )
                        Text(
                            text = item.markingScheme,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF94A3B8)
                        )
                    }
                }

                if (onAskAi != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = {
                            onAskAi("Solve this MSBTE ${item.marks}-mark question from $subjectName: '${item.questionText}'. Provide step-by-step calculations, formula derivation, diagram description, and final answer with proper engineering units formatted for MSBTE board marking.")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MechOrange, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Ask MechMate AI to Solve This", color = MechOrange, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
