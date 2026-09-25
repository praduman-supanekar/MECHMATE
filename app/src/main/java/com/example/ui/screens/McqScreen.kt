package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.McqBankData
import com.example.data.content.McqQuestion
import com.example.data.model.ContentSourceMetadata
import com.example.data.model.TestRecord
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.PrecisionDivider
import com.example.ui.components.PrecisionTag
import com.example.ui.components.SourceBadge
import com.example.ui.components.SourceMetadataBanner
import com.example.ui.theme.*
import kotlinx.coroutines.delay

enum class McqMode {
    PRACTICE,       // Instant feedback & explanation
    TIMED_MOCK,     // MSBTE online test style (30Q / 45 min, negative marking option)
    WEAK_TOPICS     // Questions focused on weak areas
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun McqScreen(
    initialSubject: String? = null,
    testHistory: List<TestRecord>,
    onSaveTestRecord: (subject: String, topic: String, score: Int, total: Int, timeSec: Int) -> Unit,
    isBookmarked: ((type: String, id: String) -> Boolean)? = null,
    onToggleBookmark: ((type: String, id: String, title: String, subtitle: String, category: String) -> Unit)? = null
) {
    var quizState by remember { mutableStateOf("SETUP") } // SETUP, ACTIVE, RESULT, HISTORY
    var selectedMode by remember { mutableStateOf(McqMode.PRACTICE) }
    var selectedDifficulty by remember { mutableStateOf("All") }
    var selectedLength by remember { mutableIntStateOf(10) }
    var negativeMarkingEnabled by remember { mutableStateOf(false) }

    val activeQuestions = remember(selectedMode, selectedDifficulty, selectedLength) {
        when (selectedMode) {
            McqMode.WEAK_TOPICS -> {
                // Focus on Medium and Hard or specific challenging topics
                val hardQuestions = McqBankData.questions.filter { it.difficulty == "Hard" || it.difficulty == "Medium" }
                (hardQuestions.ifEmpty { McqBankData.questions }).shuffled().take(selectedLength)
            }
            McqMode.TIMED_MOCK -> {
                McqBankData.questions.shuffled().take(selectedLength.coerceAtLeast(10))
            }
            McqMode.PRACTICE -> {
                val filtered = McqBankData.questions.filter {
                    selectedDifficulty == "All" || it.difficulty.equals(selectedDifficulty, ignoreCase = true)
                }
                (filtered.ifEmpty { McqBankData.questions }).take(selectedLength)
            }
        }
    }

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() } // questionIndex -> selectedOptionIndex
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var remainingSeconds by remember { mutableIntStateOf(45 * 60) } // For timed mock (45 min)

    // Timer coroutine
    LaunchedEffect(quizState, selectedMode) {
        if (quizState == "ACTIVE") {
            elapsedSeconds = 0
            remainingSeconds = 45 * 60
            while (quizState == "ACTIVE") {
                delay(1000)
                elapsedSeconds++
                if (selectedMode == McqMode.TIMED_MOCK && remainingSeconds > 0) {
                    remainingSeconds--
                }
            }
        }
    }

    BlueprintGridBackground(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        when (quizState) {
            "SETUP" -> {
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
                                text = "MCQ Practice Engine",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Practice Mode • Timed Mock Test • Weak Topics",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        IconButton(onClick = { quizState = "HISTORY" }) {
                            Icon(Icons.Default.History, contentDescription = "History", tint = MechOrange)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    SourceMetadataBanner(
                        metadata = ContentSourceMetadata.VERIFIED_MSBTE.copy(
                            sourceName = "MSBTE Online Examination Curriculum",
                            notes = "Curated multiple-choice questions aligned with MSBTE diploma curriculum specifications."
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "Select Practice Mode:",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MechOrange
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    selected = selectedMode == McqMode.PRACTICE,
                                    onClick = { selectedMode = McqMode.PRACTICE },
                                    label = { Text("Practice") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MechOrange,
                                        selectedLabelColor = Color.White
                                    )
                                )

                                FilterChip(
                                    selected = selectedMode == McqMode.TIMED_MOCK,
                                    onClick = { selectedMode = McqMode.TIMED_MOCK },
                                    label = { Text("Timed Mock") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BlueprintBlue,
                                        selectedLabelColor = Color.White
                                    )
                                )

                                FilterChip(
                                    selected = selectedMode == McqMode.WEAK_TOPICS,
                                    onClick = { selectedMode = McqMode.WEAK_TOPICS },
                                    label = { Text("Weak Topics") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Color(0xFF8B5CF6),
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            if (selectedMode == McqMode.TIMED_MOCK) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Negative Marking (-0.25 Mark)", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                        Text("Deduct 0.25 marks for wrong answers", style = MaterialTheme.typography.labelSmall, color = Color(0xFF94A3B8))
                                    }
                                    Switch(
                                        checked = negativeMarkingEnabled,
                                        onCheckedChange = { negativeMarkingEnabled = it }
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                            }

                            Text(
                                text = "Test Length:",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(10, 20, 30).forEach { len ->
                                    FilterChip(
                                        selected = selectedLength == len,
                                        onClick = { selectedLength = len },
                                        label = { Text("$len Qs") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BlueprintBlue,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = {
                                    currentQuestionIndex = 0
                                    userAnswers.clear()
                                    quizState = "ACTIVE"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("start_quiz_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when (selectedMode) {
                                        McqMode.PRACTICE -> "Start Practice Mode (Instant Feedback)"
                                        McqMode.TIMED_MOCK -> "Start 45-Min Mock Test"
                                        McqMode.WEAK_TOPICS -> "Drill Weak Topics"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            "ACTIVE" -> {
                val q = activeQuestions[currentQuestionIndex.coerceIn(0, activeQuestions.lastIndex)]
                val currentAnswer = userAnswers[currentQuestionIndex]
                val bookmarked = isBookmarked?.invoke("mcq", q.id) ?: false

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(12.dp))

                    // Top Bar: Timer & Submit
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = MechOrange, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                val displayTime = if (selectedMode == McqMode.TIMED_MOCK) remainingSeconds else elapsedSeconds
                                val minutes = displayTime / 60
                                val seconds = displayTime % 60
                                Text(
                                    text = String.format("%02d:%02d", minutes, seconds),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedMode == McqMode.TIMED_MOCK && remainingSeconds < 300) MechRed else MechOrange
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (onToggleBookmark != null) {
                                IconButton(
                                    onClick = {
                                        onToggleBookmark("mcq", q.id, q.question, q.subjectName, q.topic)
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (bookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = "Bookmark",
                                        tint = if (bookmarked) MechOrange else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    var correctCount = 0
                                    activeQuestions.forEachIndexed { idx, question ->
                                        if (userAnswers[idx] == question.correctIndex) {
                                            correctCount++
                                        }
                                    }
                                    onSaveTestRecord(q.subjectName, q.topic, correctCount, activeQuestions.size, elapsedSeconds)
                                    quizState = "RESULT"
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MechGreen),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("finish_quiz_btn")
                            ) {
                                Text("Submit", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Question index pills
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        itemsIndexed(activeQuestions) { idx, _ ->
                            val isAnswered = userAnswers.containsKey(idx)
                            val isCurrent = currentQuestionIndex == idx

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isCurrent -> MechOrange
                                            isAnswered -> MechGreen
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        }
                                    )
                                    .clickable { currentQuestionIndex = idx },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCurrent || isAnswered) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }

                    // Thin blue/orange progress bar
                    LinearProgressIndicator(
                        progress = { (currentQuestionIndex + 1).toFloat() / activeQuestions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = IndustrialOrange,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Q${currentQuestionIndex + 1} / ${activeQuestions.size}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = EngineeringBlue
                                )
                                PrecisionTag(
                                    text = "${q.subjectName} • ${q.difficulty}",
                                    color = IndustrialOrange
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = q.question,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 22.sp
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // Options: White cards with subtle borders
                            q.options.forEachIndexed { optIdx, optText ->
                                val isSelected = currentAnswer == optIdx
                                val isPracticeMode = selectedMode == McqMode.PRACTICE
                                val hasAnswered = currentAnswer != null
                                val isCorrectOption = optIdx == q.correctIndex

                                val (borderColor, optionBg, optionTextColor) = when {
                                    isPracticeMode && hasAnswered -> {
                                        when {
                                            isCorrectOption -> Triple(EngineeringGreen, EngineeringGreenSubtle, EngineeringGreen)
                                            isSelected && !isCorrectOption -> Triple(EngineeringRed, EngineeringRedSubtle, EngineeringRed)
                                            else -> Triple(MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.onSurface)
                                        }
                                    }
                                    isSelected -> Triple(IndustrialOrange, IndustrialOrangeSubtle, MaterialTheme.colorScheme.onSurface)
                                    else -> Triple(MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.onSurface)
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable { userAnswers[currentQuestionIndex] = optIdx },
                                    shape = RoundedCornerShape(12.dp),
                                    color = optionBg,
                                    border = BorderStroke(1.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { userAnswers[currentQuestionIndex] = optIdx },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = if (isPracticeMode && hasAnswered && isCorrectOption) EngineeringGreen else IndustrialOrange,
                                                unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = optText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = optionTextColor,
                                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                                        )
                                    }
                                }
                            }

                            // In Practice Mode: show immediate explanation once chosen
                            if (selectedMode == McqMode.PRACTICE && currentAnswer != null) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    border = BorderStroke(
                                        1.dp,
                                        if (currentAnswer == q.correctIndex) EngineeringGreen.copy(alpha = 0.4f) else EngineeringRed.copy(alpha = 0.4f)
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = if (currentAnswer == q.correctIndex) "✓ Correct Answer" else "✗ Incorrect Solution",
                                            fontWeight = FontWeight.Bold,
                                            color = if (currentAnswer == q.correctIndex) EngineeringGreen else EngineeringRed,
                                            fontSize = 12.sp
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = q.explanation,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            lineHeight = 17.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    // Prev / Next controls
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 96.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = { if (currentQuestionIndex > 0) currentQuestionIndex-- },
                            enabled = currentQuestionIndex > 0,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Previous")
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = { if (currentQuestionIndex < activeQuestions.size - 1) currentQuestionIndex++ },
                            enabled = currentQuestionIndex < activeQuestions.size - 1,
                            colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Next")
                        }
                    }
                }
            }

            "RESULT" -> {
                val total = activeQuestions.size
                var correctCount = 0
                var wrongCount = 0
                activeQuestions.forEachIndexed { idx, q ->
                    val ans = userAnswers[idx]
                    if (ans == q.correctIndex) {
                        correctCount++
                    } else if (ans != null) {
                        wrongCount++
                    }
                }

                val finalScore = if (negativeMarkingEnabled) {
                    (correctCount.toDouble() - (wrongCount.toDouble() * 0.25)).coerceAtLeast(0.0)
                } else {
                    correctCount.toDouble()
                }

                val accuracy = if (total > 0) (correctCount.toFloat() / total.toFloat()) * 100f else 0f

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Quiz Results Summary",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = if (negativeMarkingEnabled) String.format("%.2f / %d", finalScore, total) else "$correctCount / $total",
                                    style = MaterialTheme.typography.displaySmall,
                                    fontWeight = FontWeight.Black,
                                    color = if (accuracy >= 70f) MechGreen else MechOrange
                                )
                                Text(
                                    text = "${String.format("%.1f", accuracy)}% Accuracy • Time: ${elapsedSeconds / 60}m ${elapsedSeconds % 60}s",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFCBD5E1)
                                )

                                if (negativeMarkingEnabled) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Negative marking penalty applied: -${String.format("%.2f", wrongCount * 0.25)} marks ($wrongCount wrong)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MechRed
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                Button(
                                    onClick = { quizState = "SETUP" },
                                    colors = ButtonDefaults.buttonColors(containerColor = MechOrange)
                                ) {
                                    Text("Practice Again")
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = "Question Review & Detailed Explanations:",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    itemsIndexed(activeQuestions) { idx, q ->
                        val userChoice = userAnswers[idx]
                        val isCorrect = userChoice == q.correctIndex

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Q${idx + 1}. ${q.question}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                        contentDescription = null,
                                        tint = if (isCorrect) MechGreen else MechRed,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Correct: ${q.options[q.correctIndex]}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MechGreen,
                                    fontWeight = FontWeight.Bold
                                )

                                if (!isCorrect && userChoice != null) {
                                    Text(
                                        text = "Your Answer: ${q.options[userChoice]}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MechRed
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Explanation: ${q.explanation}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(8.dp),
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            "HISTORY" -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { quizState = "SETUP" }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                        Text(
                            text = "Test History",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (testHistory.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No test attempts yet. Complete a test to view records.")
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 96.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(testHistory) { record ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = record.subjectName,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "Score: ${record.score}/${record.totalQuestions}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }

                                        Text(
                                            text = "${String.format("%.1f", record.accuracy)}%",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (record.accuracy >= 70f) MechGreen else MechOrange
                                        )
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
