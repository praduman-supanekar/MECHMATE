package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
import com.example.data.content.PracticalBankData
import com.example.data.content.PracticalExperiment
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.PrecisionDivider
import com.example.ui.components.PrecisionTag
import com.example.ui.components.SourceBadge
import com.example.ui.components.SourceMetadataBanner
import com.example.ui.theme.*
import kotlin.math.PI
import kotlin.math.sqrt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalScreen(
    completedPracticals: List<String>,
    onToggleCompleted: (practicalId: String) -> Unit,
    isBookmarked: ((type: String, id: String) -> Boolean)? = null,
    onToggleBookmark: ((type: String, id: String, title: String, subtitle: String, category: String) -> Unit)? = null,
    onAskAi: ((query: String) -> Unit)? = null
) {
    var selectedExp by remember { mutableStateOf<PracticalExperiment?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredExperiments = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            PracticalBankData.practicals
        } else {
            PracticalBankData.practicals.filter {
                it.aim.contains(searchQuery, ignoreCase = true) ||
                it.subjectName.contains(searchQuery, ignoreCase = true) ||
                it.labName.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (selectedExp == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Practical Lab 2.0",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "MSBTE Lab Manuals • Interactive Calculations • Viva Prep",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search experiment, apparatus, or subject...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                SourceMetadataBanner(
                    metadata = com.example.data.model.ContentSourceMetadata.VERIFIED_MSBTE.copy(
                        notes = "Lab manuals follow standard MSBTE curriculum and testing codes (IS 1608 for UTM, IS 1757 for Charpy)."
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 100.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredExperiments) { exp ->
                        val isDone = completedPracticals.contains(exp.id)
                        val statusText = if (isDone) "Completed" else "Pending"
                        val statusColor = if (isDone) EngineeringGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        val statusBg = if (isDone) EngineeringGreenSubtle else MaterialTheme.colorScheme.surfaceVariant

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedExp = exp }
                                .testTag("practical_card_${exp.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        PrecisionTag(
                                            text = "EXP ${String.format("%02d", exp.experimentNumber)}",
                                            color = EngineeringBlue
                                        )
                                        Text(
                                            text = exp.labName,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }

                                    // Subtle Status Pill: Green = Completed, Gray = Pending
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = statusBg,
                                        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.3f)),
                                        modifier = Modifier.clickable { onToggleCompleted(exp.id) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(6.dp)
                                                    .clip(RoundedCornerShape(3.dp))
                                                    .background(statusColor)
                                            )
                                            Spacer(modifier = Modifier.width(5.dp))
                                            Text(
                                                text = statusText,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = statusColor,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = exp.aim,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 22.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))
                                PrecisionDivider()
                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = exp.subjectName,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        color = EngineeringBlue
                                    )

                                    SourceBadge(metadata = exp.metadata)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            val exp = selectedExp!!
            val isDone = completedPracticals.contains(exp.id)
            var activeTab by remember { mutableIntStateOf(0) }
            val tabTitles = listOf("Manual & Steps", "Observations", "Enter Readings", "Viva & Errors")

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { selectedExp = null },
                        modifier = Modifier.testTag("back_from_practical_detail")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val bookmarked = isBookmarked?.invoke("PRACTICAL", exp.id) == true

                        IconButton(
                            onClick = {
                                onToggleBookmark?.invoke(
                                    "PRACTICAL",
                                    exp.id,
                                    "Exp ${exp.experimentNumber}: ${exp.aim}",
                                    exp.labName,
                                    exp.subjectName
                                )
                            }
                        ) {
                            Icon(
                                imageVector = if (bookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark",
                                tint = if (bookmarked) MechOrange else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (onAskAi != null) {
                            IconButton(
                                onClick = {
                                    onAskAi("Explain the lab experiment '${exp.aim}' (${exp.labName}), including common viva questions, error sources, and practical observation tips.")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Ask AI Tutor",
                                    tint = MechOrange
                                )
                            }
                        }

                        Button(
                            onClick = { onToggleCompleted(exp.id) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isDone) MechGreen else MechOrange
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(
                                imageVector = if (isDone) Icons.Default.Check else Icons.Default.RadioButtonUnchecked,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isDone) "Done" else "Mark Done", fontSize = 12.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Exp ${exp.experimentNumber}: ${exp.aim}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(8.dp))

                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = Color.Transparent,
                    contentColor = MechOrange
                ) {
                    tabTitles.forEachIndexed { index, title ->
                        Tab(
                            selected = activeTab == index,
                            onClick = { activeTab = index },
                            text = { Text(title, fontWeight = FontWeight.SemiBold, fontSize = 12.sp) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (activeTab) {
                        0 -> {
                            // Manual & Steps
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Objective & Aim:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MechOrange
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(exp.aim, style = MaterialTheme.typography.bodyMedium)
                                }
                            }

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Apparatus with Specifications:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintCyan
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    exp.apparatus.forEach { item ->
                                        Row(modifier = Modifier.padding(vertical = 2.dp)) {
                                            Text("• ", color = BlueprintCyan, fontWeight = FontWeight.Bold)
                                            Text(text = item, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }

                            // Schematic / Blueprint Description
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Architecture, contentDescription = null, tint = BlueprintCyan)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "Apparatus Setup Schematic:",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = BlueprintCyan
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = if (exp.id.contains("utm")) {
                                            "Vertical twin-column loading frame. Fixed upper crosshead, movable intermediate crosshead with hydraulic wedge grips. Electronic load cell at base, mechanical dial indicator/extensometer mounted over 50mm gage marks. Control console with digital load/displacement readout."
                                        } else if (exp.id.contains("impact")) {
                                            "Rigid anvil block, pendulum arm pivoted at top bearing. Striking tup calibrated to 300 Joules at drop angle 140°. Friction drag pointer on circular graduated dial (0 to 300 J). Specimen positioned horizontally across anvil supports with notch on opposite face."
                                        } else {
                                            "Horizontal pipeline with converging cone (21° angle), throat section, and gradual diverging cone (5° to 7° angle to prevent flow separation). Pressure taps at inlet and throat piped via flexible tubes to inverted U-tube differential mercury manometer."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFCBD5E1),
                                        lineHeight = 18.sp
                                    )
                                }
                            }

                            // Theory
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Theory & Governing Principles:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintBlue
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = exp.theory,
                                        style = MaterialTheme.typography.bodySmall,
                                        lineHeight = 20.sp
                                    )
                                }
                            }

                            // Step-by-Step Procedure
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Numbered Procedure:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MechOrange
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    exp.procedure.forEachIndexed { i, step ->
                                        Row(
                                            modifier = Modifier.padding(vertical = 4.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text("${i + 1}. ", fontWeight = FontWeight.Bold, color = MechOrange)
                                            Text(text = step, style = MaterialTheme.typography.bodySmall, lineHeight = 19.sp)
                                        }
                                    }
                                }
                            }
                        }

                        1 -> {
                            // Observations: Blank Table & Reference Sample
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Standard Observation Table Format:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintBlue
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    exp.observationColumns.forEach { col ->
                                        Text("▫ $col", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Note: ${exp.observationNotes}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MechOrange
                                    )
                                }
                            }

                            // Reference Sample Readings
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = MechOrange.copy(alpha = 0.2f)
                                    ) {
                                        Text(
                                            text = "Example Only",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MechOrange,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Example Only — Do not copy into your official lab journal. Record actual observations during lab sessions:",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF94A3B8)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    if (exp.id.contains("utm")) {
                                        Text("• Initial Diameter d₀ = 12.50 mm (A₀ = 122.72 mm²)", color = Color.White, fontSize = 12.sp)
                                        Text("• Initial Gauge Length L₀ = 50.00 mm", color = Color.White, fontSize = 12.sp)
                                        Text("• Yield Load P_y = 32.0 kN -> Yield Stress = 260.7 MPa", color = Color.White, fontSize = 12.sp)
                                        Text("• Ultimate Load P_max = 52.5 kN -> UTS = 427.8 MPa", color = Color.White, fontSize = 12.sp)
                                        Text("• Final Length L_f = 63.5 mm -> Elongation = 27.0%", color = Color.White, fontSize = 12.sp)
                                    } else if (exp.id.contains("impact")) {
                                        Text("• Mild Steel Charpy V-notch: 50 to 75 Joules (Ductile)", color = Color.White, fontSize = 12.sp)
                                        Text("• Cast Iron Charpy V-notch: 4 to 8 Joules (Brittle)", color = Color.White, fontSize = 12.sp)
                                        Text("• Izod Mild Steel specimen: 35 to 55 Joules", color = Color.White, fontSize = 12.sp)
                                    } else {
                                        Text("• Venturi Inlet dia d₁ = 0.050 m, Throat dia d₂ = 0.025 m", color = Color.White, fontSize = 12.sp)
                                        Text("• Manometer diff h_m = 12.5 cm Hg -> h = 1.575 m water", color = Color.White, fontSize = 12.sp)
                                        Text("• Typical Cd obtained = 0.965 to 0.975", color = Color.White, fontSize = 12.sp)
                                    }
                                }
                            }
                        }

                        2 -> {
                            // Interactive "Enter Your Lab Readings" section
                            InteractiveLabReadingsSection(exp)
                        }

                        3 -> {
                            // Common Errors, Precautions, and Viva
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Common Errors & Precautions:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MechRed
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    exp.precautions.forEach { p ->
                                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                            Text("⚠ ", color = MechRed)
                                            Text(p, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Oral / Viva Voce Questions:",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintBlue
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    exp.vivaQuestions.forEachIndexed { i, q ->
                                        VivaAccordionItem(questionNumber = i + 1, question = q)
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
fun InteractiveLabReadingsSection(exp: PracticalExperiment) {
    if (exp.id.contains("utm")) {
        UtmLabCalculator()
    } else if (exp.id.contains("venturi")) {
        VenturiLabCalculator()
    } else {
        GenericLabCalculator(exp)
    }
}

@Composable
fun UtmLabCalculator() {
    var d0 by remember { mutableStateOf("12.5") }
    var l0 by remember { mutableStateOf("50.0") }
    var py by remember { mutableStateOf("32.0") }
    var pmax by remember { mutableStateOf("52.0") }
    var lf by remember { mutableStateOf("63.2") }
    var df by remember { mutableStateOf("8.8") }

    var calculatedResults by remember { mutableStateOf<UtmResults?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Enter Your UTM Lab Readings:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MechOrange
            )
            Text(
                text = "Input your specimen dimensions and test loads recorded during lab.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = d0,
                    onValueChange = { d0 = it },
                    label = { Text("Initial dia d₀ (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = l0,
                    onValueChange = { l0 = it },
                    label = { Text("Gauge length L₀ (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = py,
                    onValueChange = { py = it },
                    label = { Text("Yield load P_y (kN)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = pmax,
                    onValueChange = { pmax = it },
                    label = { Text("Max load P_max (kN)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = lf,
                    onValueChange = { lf = it },
                    label = { Text("Final length L_f (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = df,
                    onValueChange = { df = it },
                    label = { Text("Neck dia d_f (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {
                    val dia0 = d0.toDoubleOrNull() ?: 12.5
                    val len0 = l0.toDoubleOrNull() ?: 50.0
                    val yieldKn = py.toDoubleOrNull() ?: 0.0
                    val maxKn = pmax.toDoubleOrNull() ?: 0.0
                    val lenF = lf.toDoubleOrNull() ?: 50.0
                    val diaF = df.toDoubleOrNull() ?: dia0

                    val a0 = (PI * dia0 * dia0) / 4.0
                    val af = (PI * diaF * diaF) / 4.0
                    val yieldStress = (yieldKn * 1000.0) / a0
                    val uts = (maxKn * 1000.0) / a0
                    val elongationPct = ((lenF - len0) / len0) * 100.0
                    val areaRedPct = ((a0 - af) / a0) * 100.0

                    calculatedResults = UtmResults(
                        initialArea = a0,
                        yieldStress = yieldStress,
                        uts = uts,
                        elongation = elongationPct,
                        reductionInArea = areaRedPct
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.Calculate, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Calculate Results with Formulas")
            }

            calculatedResults?.let { res ->
                Spacer(modifier = Modifier.height(14.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "CALCULATED EXPERIMENTAL VALUES:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = BlueprintCyan
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("• Initial Area A₀ = (π · $d0²) / 4 = ${String.format("%.2f", res.initialArea)} mm²", color = Color.White, fontSize = 12.sp)
                        Text("• Yield Stress σ_y = ($py × 10³) / ${String.format("%.2f", res.initialArea)} = ${String.format("%.2f", res.yieldStress)} MPa", color = MechOrange, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("• Ultimate Tensile Strength UTS = ($pmax × 10³) / ${String.format("%.2f", res.initialArea)} = ${String.format("%.2f", res.uts)} MPa", color = MechOrange, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("• Percentage Elongation = [($lf - $l0) / $l0] × 100 = ${String.format("%.2f", res.elongation)} %", color = MechGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("• Percentage Reduction in Area = ${String.format("%.2f", res.reductionInArea)} %", color = Color.White, fontSize = 12.sp)

                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(color = Color(0xFF334155))
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "GRAPH TREND DESCRIPTION:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = BlueprintCyan
                        )
                        Text(
                            text = "Linear elastic slope up to yield point (Hooke's law), followed by distinct upper/lower yield plateau, strain hardening parabolic rise to ultimate tensile strength (peak), followed by localized necking and classic 45° cup-and-cone ductile shear fracture.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

data class UtmResults(
    val initialArea: Double,
    val yieldStress: Double,
    val uts: Double,
    val elongation: Double,
    val reductionInArea: Double
)

@Composable
fun VenturiLabCalculator() {
    var hm by remember { mutableStateOf("14.5") }
    var tRise by remember { mutableStateOf("28.0") }
    var d1 by remember { mutableStateOf("0.050") }
    var d2 by remember { mutableStateOf("0.025") }

    var resultCd by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Enter Venturimeter Lab Readings:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MechOrange
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = hm,
                    onValueChange = { hm = it },
                    label = { Text("Manometer h_m (cm Hg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = tRise,
                    onValueChange = { tRise = it },
                    label = { Text("Time for 10cm rise (s)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    val hManometerCm = hm.toDoubleOrNull() ?: 14.5
                    val timeSec = tRise.toDoubleOrNull() ?: 28.0
                    val dia1 = d1.toDoubleOrNull() ?: 0.050
                    val dia2 = d2.toDoubleOrNull() ?: 0.025

                    // Water head h = (h_m / 100) * 12.6
                    val hWater = (hManometerCm / 100.0) * 12.6
                    val a1 = (PI * dia1 * dia1) / 4.0
                    val a2 = (PI * dia2 * dia2) / 4.0
                    val qTh = ((a1 * a2) / sqrt(a1 * a1 - a2 * a2)) * sqrt(2.0 * 9.81 * hWater)

                    // Assuming collecting tank area 0.4m x 0.4m = 0.16 m2, 10cm = 0.1m
                    val tankArea = 0.16
                    val qAct = (tankArea * 0.1) / timeSec
                    val cd = qAct / qTh

                    resultCd = "Effective head h = ${String.format("%.3f", hWater)} m of water\nQ_th = ${String.format("%.5f", qTh)} m³/s\nQ_act = ${String.format("%.5f", qAct)} m³/s\nCoefficient of Discharge (Cd) = ${String.format("%.3f", cd)}"
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Compute Venturimeter Cd")
            }

            resultCd?.let { res ->
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("CALCULATION STEPS & RESULT:", color = BlueprintCyan, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(res, color = Color.White, style = MaterialTheme.typography.bodySmall, lineHeight = 20.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun GenericLabCalculator(exp: PracticalExperiment) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Enter Lab Readings for Exp ${exp.experimentNumber}:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MechOrange
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Formula to use in calculations:",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF94A3B8)
            )
            exp.calculationFormulas.forEach { f ->
                Text(f, style = MaterialTheme.typography.bodySmall, color = BlueprintCyan, modifier = Modifier.padding(vertical = 2.dp))
            }
        }
    }
}

@Composable
fun VivaAccordionItem(questionNumber: Int, question: String) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Q$questionNumber. $question",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = MechOrange,
                    modifier = Modifier.size(20.dp)
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(6.dp))
                HorizontalDivider(color = Color(0xFF334155))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Model Viva Answer:\nStandard MSBTE practical examiner answer based on theoretical fundamentals and laboratory observation records.",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF94A3B8),
                    lineHeight = 16.sp
                )
            }
        }
    }
}
