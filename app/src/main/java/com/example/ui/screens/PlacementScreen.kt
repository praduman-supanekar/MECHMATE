package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.InterviewQuestion
import com.example.data.content.PlacementData
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.MsbteNoticeBanner
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlacementScreen() {
    var activeTab by remember { mutableIntStateOf(0) }
    val tabTitles = listOf("Core Technical", "HR & Project Rounds", "Resume Builder")

    val context = LocalContext.current

    val technicalQuestions = remember {
        PlacementData.interviewQuestions.filter { it.category == "Technical" }
    }
    val hrQuestions = remember {
        PlacementData.interviewQuestions.filter { it.category == "HR" || it.category == "Project" }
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
                text = "Placement & Career Hub",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Diploma Mechanical Campus Drives, GD&T, Technical Rounds & Resume",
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
                        text = { Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) },
                        modifier = Modifier.testTag("placement_tab_$idx")
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (activeTab) {
                0 -> {
                    // Technical Questions
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(technicalQuestions) { q ->
                            InterviewQuestionCard(q)
                        }
                    }
                }

                1 -> {
                    // HR Questions
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 96.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(hrQuestions) { hr ->
                            InterviewQuestionCard(hr)
                        }
                    }
                }

                2 -> {
                    // Resume Builder
                    var fullName by remember { mutableStateOf("Aditya Rahul Kulkarni") }
                    var phoneEmail by remember { mutableStateOf("+91 9876543210 | aditya.mech@example.com") }
                    var cadSkills by remember { mutableStateOf("AutoCAD, SolidWorks, CATIA V5, GD&T Standards") }
                    var techSkills by remember { mutableStateOf("Lathe & Milling Operation, Vernier & Micrometer Inspection, TIG/MIG Welding") }
                    var projectTitle by remember { mutableStateOf("Design & Fabrication of Automated Pneumatic Sheet Metal Cutting Machine") }
                    var internship by remember { mutableStateOf("4-Week Industrial Training at Tata Motors Vendor (BOSCH Automotive Ancillary, Pune)") }

                    val generatedResume = remember(fullName, phoneEmail, cadSkills, techSkills, projectTitle, internship) {
                        """
==================================================
                 $fullName
   Diploma in Mechanical Engineering (MSBTE)
          $phoneEmail
==================================================

CAREER OBJECTIVE:
Detail-oriented and hands-on Diploma Mechanical Engineer seeking an entry-level position in Production, Quality Assurance, or CAD Design to apply MSBTE engineering coursework and shop-floor skills.

EDUCATION:
• Diploma in Mechanical Engineering | Maharashtra State Board of Technical Education (MSBTE)
  Aggregate: 86.4% (First Class with Distinction)
• Secondary School Certificate (SSC) | Maharashtra State Board | 89.2%

TECHNICAL SKILLS & COMPETENCIES:
• CAD & Modeling: $cadSkills
• Manufacturing & Workshop: $techSkills
• Inspection & Metrology: Dial Gauges, Surface Roughness Tester, Height Gauge, Slip Gauges

CAPSTONE PROJECT:
Title: $projectTitle
• Designed 3D CAD assembly, performed pneumatics sizing calculations, selected double-acting cylinders & directional control valves.
• Fabricated mild steel chassis using arc welding and precision drilling.

IN-PLANT TRAINING / INTERNSHIP:
• $internship
  Gained hands-on experience in 5S workplace management, Kaizen, line assembly, and component rejection analysis.

LANGUAGES:
English, Marathi, Hindi
==================================================
""".trimIndent()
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
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Resume Information Form", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                                OutlinedTextField(
                                    value = fullName,
                                    onValueChange = { fullName = it },
                                    label = { Text("Full Name") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = phoneEmail,
                                    onValueChange = { phoneEmail = it },
                                    label = { Text("Phone & Email") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = cadSkills,
                                    onValueChange = { cadSkills = it },
                                    label = { Text("CAD / Software Skills") },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = techSkills,
                                    onValueChange = { techSkills = it },
                                    label = { Text("Shop Floor & Technical Skills") },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = projectTitle,
                                    onValueChange = { projectTitle = it },
                                    label = { Text("Final Year Project Title") },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = internship,
                                    onValueChange = { internship = it },
                                    label = { Text("Industrial Training / Internship") },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MechCharcoal)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Live Resume Preview", style = MaterialTheme.typography.titleSmall, color = Color.White, fontWeight = FontWeight.Bold)
                                    Button(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            val clip = ClipData.newPlainText("MechMate Resume", generatedResume)
                                            clipboard.setPrimaryClip(clip)
                                            Toast.makeText(context, "Resume copied to clipboard!", Toast.LENGTH_SHORT).show()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = MechOrange)
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Copy Resume")
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color(0xFF090E1A),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = generatedResume,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFE2E8F0),
                                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(12.dp),
                                        lineHeight = 16.sp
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

@Composable
fun InterviewQuestionCard(q: InterviewQuestion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = MechOrange.copy(alpha = 0.15f)
            ) {
                Text(
                    text = "${q.category} • ${q.topicOrRole}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MechOrange,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = q.question,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "Key Answer Points:",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = BlueprintCyan
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    q.keyAnswerPoints.forEach { pt ->
                        Text(
                            text = "• $pt",
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Sample Answer:",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MechGreen
                    )
                    Text(
                        text = q.sampleAnswer,
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Interviewer Tip: ${q.interviewerTip}",
                style = MaterialTheme.typography.labelSmall,
                color = MechGreen,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
