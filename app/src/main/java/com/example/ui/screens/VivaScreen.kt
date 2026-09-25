package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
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
import com.example.data.content.VivaBankData
import com.example.data.content.VivaQuestion
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.SourceBadge
import com.example.ui.components.SourceMetadataBanner
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VivaScreen(
    isBookmarked: (type: String, id: String) -> Boolean,
    onToggleBookmark: (type: String, id: String, title: String, subtitle: String, category: String) -> Unit
) {
    var modeIndex by remember { mutableIntStateOf(0) } // 0: Study Mode, 1: Rapid Fire Mode
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    val revealedQuestions = remember { mutableStateMapOf<String, Boolean>() }
    val hintsRevealed = remember { mutableStateMapOf<String, Boolean>() }

    val filteredQuestions = remember(selectedCategory, searchQuery) {
        VivaBankData.questions.filter { q ->
            val matchesCategory = selectedCategory == "All" || q.category.equals(selectedCategory, ignoreCase = true)
            val matchesSearch = searchQuery.isBlank() ||
                    q.question.contains(searchQuery, ignoreCase = true) ||
                    q.answer.contains(searchQuery, ignoreCase = true) ||
                    q.explanation.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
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

            Text(
                text = "Mechanical Viva Bank",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Study Mode • Rapid Fire • External Examiner Favorites",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Mode Selector
            TabRow(
                selectedTabIndex = modeIndex,
                containerColor = Color.Transparent,
                contentColor = MechOrange
            ) {
                Tab(
                    selected = modeIndex == 0,
                    onClick = { modeIndex = 0 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Study Mode", fontWeight = FontWeight.Bold)
                        }
                    }
                )
                Tab(
                    selected = modeIndex == 1,
                    onClick = { modeIndex = 1 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Bolt, contentDescription = null, tint = MechOrange, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Rapid Fire Mode", fontWeight = FontWeight.Bold)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (modeIndex == 0) {
                // Study Mode
                SourceMetadataBanner(
                    metadata = com.example.data.model.ContentSourceMetadata.VERIFIED_MSBTE.copy(
                        notes = "Verified technical oral and viva questions frequently asked by MSBTE external examiners."
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Search
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search viva questions (chuck, UTM, venturi)...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_viva_input"),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Categories
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(VivaBankData.categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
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
                    items(filteredQuestions) { q ->
                        val isRevealed = revealedQuestions[q.id] ?: false
                        val isHintShown = hintsRevealed[q.id] ?: false
                        val bookmarked = isBookmarked("viva", q.id)

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("viva_card_${q.id}"),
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
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = BlueprintBlue.copy(alpha = 0.15f)
                                        ) {
                                            Text(
                                                text = q.category,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = BlueprintBlue,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }

                                        if (q.isExaminerFavorite) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = MechOrange.copy(alpha = 0.15f)
                                            ) {
                                                Text(
                                                    text = "★ Examiner Favorite",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MechOrange,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }

                                    IconButton(
                                        onClick = {
                                            onToggleBookmark("viva", q.id, q.question, q.subjectHint, q.category)
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (bookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                            contentDescription = "Bookmark",
                                            tint = if (bookmarked) MechOrange else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = q.question,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 22.sp
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Subject Context: ${q.subjectHint}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                // Hint toggle
                                TextButton(
                                    onClick = { hintsRevealed[q.id] = !isHintShown },
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = BlueprintCyan, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isHintShown) "Hide Hint" else "View Examiner Hint", color = BlueprintCyan, fontSize = 12.sp)
                                }

                                if (isHintShown) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = BlueprintCyan.copy(alpha = 0.1f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "💡 Hint: ${q.hint}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = BlueprintCyan,
                                            modifier = Modifier.padding(8.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                // Reveal answer button
                                OutlinedButton(
                                    onClick = { revealedQuestions[q.id] = !isRevealed },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(if (isRevealed) "Hide Model Answer" else "Reveal Answer & Technical Explanation")
                                }

                                AnimatedVisibility(visible = isRevealed) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 10.dp)
                                    ) {
                                        Card(
                                            shape = RoundedCornerShape(10.dp),
                                            colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(
                                                    text = "Model Answer:",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MechOrange
                                                )
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = q.answer,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = Color.White,
                                                    lineHeight = 18.sp
                                                )

                                                Spacer(modifier = Modifier.height(8.dp))
                                                HorizontalDivider(color = Color(0xFF334155))
                                                Spacer(modifier = Modifier.height(8.dp))

                                                Text(
                                                    text = "Technical Reasoning / Explanation:",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = BlueprintCyan
                                                )
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = q.explanation,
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
                    }
                }
            } else {
                // Rapid Fire Mode
                val randomizedQuestions = remember { VivaBankData.questions.shuffled() }
                RapidFireVivaView(
                    questions = randomizedQuestions,
                    onFinish = { modeIndex = 0 }
                )
            }
        }
    }
}

@Composable
fun RapidFireVivaView(
    questions: List<VivaQuestion>,
    onFinish: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var answerRevealed by remember { mutableStateOf(false) }
    var timerSeconds by remember { mutableIntStateOf(15) }
    var isTimerRunning by remember { mutableStateOf(true) }

    var knewCount by remember { mutableIntStateOf(0) }
    var partialCount by remember { mutableIntStateOf(0) }
    var didntKnowCount by remember { mutableIntStateOf(0) }

    val currentQuestion = questions.getOrNull(currentIndex)
    val totalAttempted = knewCount + partialCount + didntKnowCount
    val accuracy = if (totalAttempted > 0) {
        kotlin.math.round((knewCount.toDouble() + (partialCount * 0.5)) / totalAttempted * 100.0).toInt()
    } else 0

    LaunchedEffect(currentIndex, isTimerRunning) {
        if (isTimerRunning && currentQuestion != null) {
            timerSeconds = 15
            while (timerSeconds > 0 && isTimerRunning) {
                delay(1000)
                timerSeconds--
            }
            if (timerSeconds == 0) {
                answerRevealed = true
            }
        }
    }

    if (currentQuestion == null) {
        // Results summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = IndustrialOrange, modifier = Modifier.size(54.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Rapid Fire Completed!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))

                // Accuracy Highlight Box
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = IndustrialOrangeSubtle,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Overall Viva Accuracy", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
                        Text("$accuracy%", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = IndustrialOrange)
                        Text("Questions Attempted: $totalAttempted", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$knewCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MechGreen)
                        Text("Mastered", style = MaterialTheme.typography.labelSmall)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$partialCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = IndustrialOrange)
                        Text("Partial", style = MaterialTheme.typography.labelSmall)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$didntKnowCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MechRed)
                        Text("Needs Review", style = MaterialTheme.typography.labelSmall)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onFinish,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange)
                ) {
                    Text("Back to Study Mode")
                }
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Question ${currentIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (timerSeconds <= 5) MechRed.copy(alpha = 0.2f) else IndustrialOrange.copy(alpha = 0.15f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Timer, contentDescription = null, tint = if (timerSeconds <= 5) MechRed else IndustrialOrange, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${timerSeconds}s",
                            fontWeight = FontWeight.Bold,
                            color = if (timerSeconds <= 5) MechRed else IndustrialOrange
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = EngineeringBlueSubtle
                    ) {
                        Text(
                            text = "${currentQuestion.category} • ${currentQuestion.subjectHint}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = EngineeringBlue,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = currentQuestion.question,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (!answerRevealed) {
                        Button(
                            onClick = {
                                answerRevealed = true
                                isTimerRunning = false
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange)
                        ) {
                            Text("Reveal Model Answer")
                        }
                    } else {
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("MODEL ANSWER:", color = IndustrialOrange, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(currentQuestion.answer, color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.bodySmall)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(currentQuestion.explanation, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Self-Assessment: How well did you know it?",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    knewCount++
                                    currentIndex++
                                    answerRevealed = false
                                    isTimerRunning = true
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = MechGreen),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Mastered", fontSize = 12.sp)
                            }

                            Button(
                                onClick = {
                                    partialCount++
                                    currentIndex++
                                    answerRevealed = false
                                    isTimerRunning = true
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Partially", fontSize = 12.sp)
                            }

                            Button(
                                onClick = {
                                    didntKnowCount++
                                    currentIndex++
                                    answerRevealed = false
                                    isTimerRunning = true
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = MechRed),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Didn't Know", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
