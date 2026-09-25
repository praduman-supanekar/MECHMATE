package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.*
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.theme.*

data class SearchResultItem(
    val title: String,
    val subtitle: String,
    val category: String,
    val targetRoute: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalSearchScreen(
    onNavigateToRoute: (String) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val results = remember(query) {
        if (query.length < 2) emptyList()
        else {
            val list = mutableListOf<SearchResultItem>()

            // Subjects
            MechanicalData.subjects.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.shortName.contains(query, ignoreCase = true) ||
                        it.codeHint.contains(query, ignoreCase = true)
            }.take(4).forEach {
                list.add(SearchResultItem("${it.name} (${it.shortName})", "MSBTE Code: ${it.codeHint} • Sem ${it.semester}", "SUBJECT", "subjects"))
            }

            // Calculators
            val calculatorDirectory = listOf(
                "Force Calculator (F = m·a)" to "Mechanics",
                "Moment of Force (M = F·d)" to "Mechanics",
                "Resultant Force (R = √(F₁² + F₂² + 2F₁F₂ cos θ))" to "Mechanics",
                "Frictional Force (F_f = μ·N)" to "Mechanics",
                "Direct Stress (σ = P/A)" to "SOM",
                "Linear Strain (ε = ΔL/L)" to "SOM",
                "Factor of Safety (FOS)" to "SOM",
                "Bending Stress (σ_b = M·y/I)" to "SOM",
                "Torsional Stress (τ = T·r/J)" to "SOM",
                "Lathe Cutting Speed (V = πDN/1000)" to "Manufacturing",
                "Spindle RPM (N = 1000V/πD)" to "Manufacturing",
                "Feed Rate (f_m = f_r · N)" to "Manufacturing",
                "Hydrostatic Pressure (P = ρgh)" to "Fluid",
                "Flow Rate / Discharge (Q = A·v)" to "Fluid",
                "Reynolds Number (Re = ρvD/μ)" to "Fluid",
                "Thermal Efficiency (η = W/Q_in)" to "Thermo",
                "Otto Cycle Efficiency (η_otto)" to "Thermo",
                "COP of Refrigerator" to "Thermo",
                "Sensible Heat (Q = mcΔT)" to "Thermo",
                "Engineering Unit Converter" to "Units"
            )
            calculatorDirectory.filter {
                it.first.contains(query, ignoreCase = true) || it.second.contains(query, ignoreCase = true)
            }.take(4).forEach {
                list.add(SearchResultItem(it.first, "Category: ${it.second}", "CALCULATOR", "calculators"))
            }

            // Formulas
            FormulaBankData.formulas.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.formulaDisplay.contains(query, ignoreCase = true) ||
                        it.category.contains(query, ignoreCase = true)
            }.take(5).forEach {
                list.add(SearchResultItem(it.title, "Formula: ${it.formulaDisplay}", "FORMULA", "formulas"))
            }

            // Notes
            MechanicalData.notes.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.topic.contains(query, ignoreCase = true) ||
                        it.subjectName.contains(query, ignoreCase = true)
            }.take(5).forEach {
                list.add(SearchResultItem(it.title, "${it.subjectName} • ${it.topic}", "NOTE", "notes"))
            }

            // MCQs
            McqBankData.questions.filter {
                it.question.contains(query, ignoreCase = true) ||
                        it.subjectName.contains(query, ignoreCase = true)
            }.take(4).forEach {
                list.add(SearchResultItem(it.question, "MCQ: ${it.subjectName} • ${it.difficulty}", "MCQ", "mcq"))
            }

            // Viva
            VivaBankData.questions.filter {
                it.question.contains(query, ignoreCase = true) ||
                        it.answer.contains(query, ignoreCase = true)
            }.take(5).forEach {
                list.add(SearchResultItem(it.question, it.answer, "VIVA", "viva"))
            }

            // Practicals
            PracticalBankData.practicals.filter {
                it.aim.contains(query, ignoreCase = true) ||
                        it.labName.contains(query, ignoreCase = true)
            }.take(5).forEach {
                list.add(SearchResultItem(it.aim, "Exp ${it.experimentNumber} • ${it.labName}", "PRACTICAL", "practicals"))
            }

            // PYQ Papers
            PyqBankData.papers.filter {
                it.subjectName.contains(query, ignoreCase = true) ||
                        it.courseCode.contains(query, ignoreCase = true)
            }.take(4).forEach {
                list.add(SearchResultItem(it.subjectName, "PYQ: ${it.examType} ${it.year} (${it.courseCode})", "PYQ", "pyq"))
            }

            // Projects
            ProjectHubData.projects.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.category.contains(query, ignoreCase = true)
            }.take(4).forEach {
                list.add(SearchResultItem(it.title, "${it.category} • ${it.difficulty}", "PROJECT", "projects"))
            }

            list
        }
    }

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

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(modifier = Modifier.width(6.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search MechMate database...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotBlank()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("global_search_input"),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MechOrange,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (query.length < 2) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Type at least 2 letters to search across formulas, notes, vivas, and practicals.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else if (results.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No results found for \"$query\".",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(results) { res ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onNavigateToRoute(res.targetRoute) },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = when (res.category) {
                                        "FORMULA" -> MechOrange.copy(alpha = 0.15f)
                                        "NOTE" -> BlueprintBlue.copy(alpha = 0.15f)
                                        "VIVA" -> Color(0xFFEC4899).copy(alpha = 0.15f)
                                        else -> Color(0xFF14B8A6).copy(alpha = 0.15f)
                                    }
                                ) {
                                    Text(
                                        text = res.category,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = when (res.category) {
                                            "FORMULA" -> MechOrange
                                            "NOTE" -> BlueprintBlue
                                            "VIVA" -> Color(0xFFEC4899)
                                            else -> Color(0xFF14B8A6)
                                        },
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = res.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = res.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
