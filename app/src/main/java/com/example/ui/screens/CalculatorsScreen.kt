package com.example.ui.screens

import android.widget.Toast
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
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CalculationHistoryEntry
import com.example.domain.calculator.*
import com.example.ui.components.BlueprintGridBackground
import com.example.ui.components.PrecisionDivider
import com.example.ui.components.PrecisionTag
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorsScreen(
    initialCategory: String = "Mechanics",
    historyList: List<CalculationHistoryEntry> = emptyList(),
    onSaveCalculation: ((title: String, category: String, inputs: String, formula: String, substitution: String, calculation: String, answer: String, unit: String) -> Unit)? = null,
    onClearHistory: (() -> Unit)? = null
) {
    val categories = listOf("Mechanics", "SOM", "Manufacturing", "Fluid", "Thermo", "Units", "History")
    val initialIdx = categories.indexOfFirst { it.equals(initialCategory, ignoreCase = true) }.let { if (it >= 0) it else 0 }
    var selectedCategoryIndex by remember { mutableIntStateOf(initialIdx) }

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
                text = "Smart Engineering Calculators",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Formula • Substitution • Calculation • SI Answer • History",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Horizontal Pill Tabs
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(categories.indices.toList()) { index ->
                    val cat = categories[index]
                    val isSelected = selectedCategoryIndex == index
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) IndustrialOrange else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .clickable { selectedCategoryIndex = index }
                            .testTag("calc_tab_$cat")
                    ) {
                        Text(
                            text = cat,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (selectedCategoryIndex == 6) {
                // Calculation History View
                CalculationHistoryView(
                    historyList = historyList,
                    onClearHistory = onClearHistory
                )
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    when (selectedCategoryIndex) {
                        0 -> MechanicsCalculatorSection(onSaveCalculation)
                        1 -> SomCalculatorSection(onSaveCalculation)
                        2 -> ManufacturingCalculatorSection(onSaveCalculation)
                        3 -> FluidCalculatorSection(onSaveCalculation)
                        4 -> ThermoCalculatorSection(onSaveCalculation)
                        5 -> UnitConverterSection()
                    }
                }
            }
        }
    }
}

// 1. Engineering Mechanics Section
@Composable
fun MechanicsCalculatorSection(
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)?
) {
    // Force: F = m * a
    var mass by remember { mutableStateOf("150") }
    var acc by remember { mutableStateOf("9.81") }
    var forceResult by remember { mutableStateOf<CalculationResult?>(null) }

    // Moment: M = F * d
    var forceM by remember { mutableStateOf("250") }
    var distM by remember { mutableStateOf("0.8") }
    var momentResult by remember { mutableStateOf<CalculationResult?>(null) }

    // Resultant of Two Forces
    var f1 by remember { mutableStateOf("100") }
    var f2 by remember { mutableStateOf("150") }
    var theta by remember { mutableStateOf("60") }
    var resultantResult by remember { mutableStateOf<CalculationResult?>(null) }

    CalculatorCard(
        title = "Force Calculator (Newton's 2nd Law)",
        formula = "F = m · a",
        testTag = "calc_force",
        onClear = {
            mass = ""
            acc = ""
            forceResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = mass,
                onValueChange = { mass = it },
                label = { Text("Mass m (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = acc,
                onValueChange = { acc = it },
                label = { Text("Acc a (m/s²)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val m = mass.toDoubleOrNull() ?: 0.0
                val a = acc.toDoubleOrNull() ?: 0.0
                forceResult = EngineeringCalculators.calculateForce(m, a)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Default.Calculate, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Compute Force (F)")
        }
        ResultDisplayBox(
            title = "Force Calculator",
            category = "Mechanics",
            inputs = "m = $mass kg, a = $acc m/s²",
            result = forceResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Moment of a Force",
        formula = "M = F · d",
        testTag = "calc_moment",
        onClear = {
            forceM = ""
            distM = ""
            momentResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = forceM,
                onValueChange = { forceM = it },
                label = { Text("Force F (N)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = distM,
                onValueChange = { distM = it },
                label = { Text("Lever Arm d (m)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val f = forceM.toDoubleOrNull() ?: 0.0
                val d = distM.toDoubleOrNull() ?: 0.0
                momentResult = EngineeringCalculators.calculateMoment(f, d)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Moment (M)")
        }
        ResultDisplayBox(
            title = "Moment of a Force",
            category = "Mechanics",
            inputs = "F = $forceM N, d = $distM m",
            result = momentResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Resultant of Two Concurrent Forces",
        formula = "R = √(F₁² + F₂² + 2·F₁·F₂·cos θ)",
        testTag = "calc_resultant",
        onClear = {
            f1 = ""
            f2 = ""
            theta = ""
            resultantResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = f1,
                onValueChange = { f1 = it },
                label = { Text("F₁ (N)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = f2,
                onValueChange = { f2 = it },
                label = { Text("F₂ (N)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = theta,
                onValueChange = { theta = it },
                label = { Text("θ (deg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val force1 = f1.toDoubleOrNull() ?: 0.0
                val force2 = f2.toDoubleOrNull() ?: 0.0
                val th = theta.toDoubleOrNull() ?: 0.0
                resultantResult = EngineeringCalculators.calculateResultant(force1, force2, th)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechGreen),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Resultant Force (R)")
        }
        ResultDisplayBox(
            title = "Resultant Force",
            category = "Mechanics",
            inputs = "F₁ = $f1 N, F₂ = $f2 N, θ = $theta°",
            result = resultantResult,
            onSave = onSave
        )
    }
}

// 2. Strength of Materials Section
@Composable
fun SomCalculatorSection(
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)?
) {
    var load by remember { mutableStateOf("45000") }
    var area by remember { mutableStateOf("314.16") }
    var stressResult by remember { mutableStateOf<CalculationResult?>(null) }

    var moment by remember { mutableStateOf("6000000") }
    var yDist by remember { mutableStateOf("100") }
    var momentOfInertia by remember { mutableStateOf("6666667") }
    var bendingResult by remember { mutableStateOf<CalculationResult?>(null) }

    var torque by remember { mutableStateOf("500000") }
    var radius by remember { mutableStateOf("25") }
    var polarJ by remember { mutableStateOf("613592") }
    var torsionResult by remember { mutableStateOf<CalculationResult?>(null) }

    CalculatorCard(
        title = "Direct Tensile / Compressive Stress",
        formula = "σ = P / A",
        testTag = "calc_stress",
        onClear = {
            load = ""
            area = ""
            stressResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = load,
                onValueChange = { load = it },
                label = { Text("Load P (N)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = area,
                onValueChange = { area = it },
                label = { Text("Area A (mm²)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val p = load.toDoubleOrNull() ?: 0.0
                val a = area.toDoubleOrNull() ?: 0.0
                stressResult = EngineeringCalculators.calculateStress(p, a)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Normal Stress (σ)")
        }
        ResultDisplayBox(
            title = "Direct Stress",
            category = "SOM",
            inputs = "P = $load N, A = $area mm²",
            result = stressResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Bending Stress (Beam Flexure)",
        formula = "σ_b = (M · y) / I",
        testTag = "calc_bending",
        onClear = {
            moment = ""
            yDist = ""
            momentOfInertia = ""
            bendingResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = moment,
                onValueChange = { moment = it },
                label = { Text("M (N·mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = yDist,
                onValueChange = { yDist = it },
                label = { Text("y (mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = momentOfInertia,
                onValueChange = { momentOfInertia = it },
                label = { Text("I (mm⁴)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val m = moment.toDoubleOrNull() ?: 0.0
                val y = yDist.toDoubleOrNull() ?: 0.0
                val i = momentOfInertia.toDoubleOrNull() ?: 0.0
                bendingResult = EngineeringCalculators.calculateBendingStress(m, y, i)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Bending Stress (σ_b)")
        }
        ResultDisplayBox(
            title = "Bending Stress",
            category = "SOM",
            inputs = "M = $moment N·mm, y = $yDist mm, I = $momentOfInertia mm⁴",
            result = bendingResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Torsional Shear Stress (Shaft)",
        formula = "τ = (T · r) / J",
        testTag = "calc_torsion",
        onClear = {
            torque = ""
            radius = ""
            polarJ = ""
            torsionResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = torque,
                onValueChange = { torque = it },
                label = { Text("T (N·mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = radius,
                onValueChange = { radius = it },
                label = { Text("r (mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = polarJ,
                onValueChange = { polarJ = it },
                label = { Text("J (mm⁴)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val t = torque.toDoubleOrNull() ?: 0.0
                val r = radius.toDoubleOrNull() ?: 0.0
                val j = polarJ.toDoubleOrNull() ?: 0.0
                torsionResult = EngineeringCalculators.calculateTorsionStress(t, r, j)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechGreen),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Shear Stress (τ)")
        }
        ResultDisplayBox(
            title = "Torsional Shear Stress",
            category = "SOM",
            inputs = "T = $torque N·mm, r = $radius mm, J = $polarJ mm⁴",
            result = torsionResult,
            onSave = onSave
        )
    }
}

// 3. Manufacturing Processes Section
@Composable
fun ManufacturingCalculatorSection(
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)?
) {
    var diameter by remember { mutableStateOf("50") }
    var rpm by remember { mutableStateOf("750") }
    var cuttingSpeedResult by remember { mutableStateOf<CalculationResult?>(null) }

    var length by remember { mutableStateOf("120") }
    var feed by remember { mutableStateOf("0.2") }
    var turningRpm by remember { mutableStateOf("500") }
    var machTimeResult by remember { mutableStateOf<CalculationResult?>(null) }

    CalculatorCard(
        title = "Cutting Speed (Lathe / Milling / Drilling)",
        formula = "V = (π · D · N) / 1000",
        testTag = "calc_cutting_speed",
        onClear = {
            diameter = ""
            rpm = ""
            cuttingSpeedResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = diameter,
                onValueChange = { diameter = it },
                label = { Text("Job Dia D (mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = rpm,
                onValueChange = { rpm = it },
                label = { Text("Spindle Speed N (RPM)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val d = diameter.toDoubleOrNull() ?: 0.0
                val n = rpm.toDoubleOrNull() ?: 0.0
                cuttingSpeedResult = EngineeringCalculators.calculateCuttingSpeed(d, n)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintCyan),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Cutting Speed (V)")
        }
        ResultDisplayBox(
            title = "Cutting Speed",
            category = "Manufacturing",
            inputs = "D = $diameter mm, N = $rpm RPM",
            result = cuttingSpeedResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Machining Time (Single Pass Turning)",
        formula = "T_m = L / (f · N)",
        testTag = "calc_mach_time",
        onClear = {
            length = ""
            feed = ""
            turningRpm = ""
            machTimeResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = length,
                onValueChange = { length = it },
                label = { Text("Length L (mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = feed,
                onValueChange = { feed = it },
                label = { Text("Feed f (mm/rev)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = turningRpm,
                onValueChange = { turningRpm = it },
                label = { Text("Speed N (RPM)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val l = length.toDoubleOrNull() ?: 0.0
                val f = feed.toDoubleOrNull() ?: 0.0
                val n = turningRpm.toDoubleOrNull() ?: 0.0
                machTimeResult = EngineeringCalculators.calculateMachiningTime(l, f, n)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Machining Time (T_m)")
        }
        ResultDisplayBox(
            title = "Machining Time",
            category = "Manufacturing",
            inputs = "L = $length mm, f = $feed mm/rev, N = $turningRpm RPM",
            result = machTimeResult,
            onSave = onSave
        )
    }
}

// 4. Fluid Mechanics Section
@Composable
fun FluidCalculatorSection(
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)?
) {
    var density by remember { mutableStateOf("1000") }
    var height by remember { mutableStateOf("15") }
    var pressureResult by remember { mutableStateOf<CalculationResult?>(null) }

    var vel by remember { mutableStateOf("4.5") }
    var dia by remember { mutableStateOf("0.08") }
    var visc by remember { mutableStateOf("0.001") }
    var reynoldsResult by remember { mutableStateOf<CalculationResult?>(null) }

    CalculatorCard(
        title = "Hydrostatic Fluid Pressure",
        formula = "P = ρ · g · h",
        testTag = "calc_pressure",
        onClear = {
            density = ""
            height = ""
            pressureResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = density,
                onValueChange = { density = it },
                label = { Text("Density ρ (kg/m³)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Depth h (m)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val rho = density.toDoubleOrNull() ?: 1000.0
                val h = height.toDoubleOrNull() ?: 0.0
                pressureResult = EngineeringCalculators.calculateHydrostaticPressure(rho, h)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Pressure (P)")
        }
        ResultDisplayBox(
            title = "Hydrostatic Pressure",
            category = "Fluid",
            inputs = "ρ = $density kg/m³, h = $height m",
            result = pressureResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Reynolds Number (Flow Regime)",
        formula = "Re = (ρ · v · D) / μ",
        testTag = "calc_reynolds",
        onClear = {
            vel = ""
            dia = ""
            visc = ""
            reynoldsResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = vel,
                onValueChange = { vel = it },
                label = { Text("Vel v (m/s)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = dia,
                onValueChange = { dia = it },
                label = { Text("Dia D (m)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = visc,
                onValueChange = { visc = it },
                label = { Text("Visc μ (Pa·s)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val v = vel.toDoubleOrNull() ?: 0.0
                val d = dia.toDoubleOrNull() ?: 0.0
                val mu = visc.toDoubleOrNull() ?: 0.001
                reynoldsResult = EngineeringCalculators.calculateReynoldsNumber(1000.0, v, d, mu)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintCyan),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Reynolds Number (Re)")
        }
        ResultDisplayBox(
            title = "Reynolds Number",
            category = "Fluid",
            inputs = "v = $vel m/s, D = $dia m, μ = $visc Pa·s",
            result = reynoldsResult,
            onSave = onSave
        )
    }
}

// 5. Thermal Engineering Section
@Composable
fun ThermoCalculatorSection(
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)?
) {
    var compRatio by remember { mutableStateOf("8.5") }
    var gamma by remember { mutableStateOf("1.4") }
    var ottoResult by remember { mutableStateOf<CalculationResult?>(null) }

    var p1 by remember { mutableStateOf("101325") }
    var v1 by remember { mutableStateOf("0.5") }
    var t1 by remember { mutableStateOf("300") }
    var gasConstResult by remember { mutableStateOf<CalculationResult?>(null) }

    CalculatorCard(
        title = "Otto Cycle Air Standard Efficiency",
        formula = "η_otto = 1 - (1 / r^(γ - 1))",
        testTag = "calc_otto",
        onClear = {
            compRatio = ""
            gamma = ""
            ottoResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = compRatio,
                onValueChange = { compRatio = it },
                label = { Text("Compression Ratio (r)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = gamma,
                onValueChange = { gamma = it },
                label = { Text("Adiabatic Index γ (1.4)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val r = compRatio.toDoubleOrNull() ?: 1.0
                val g = gamma.toDoubleOrNull() ?: 1.4
                ottoResult = EngineeringCalculators.calculateOttoEfficiency(r, g)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MechOrange),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Otto Efficiency (η)")
        }
        ResultDisplayBox(
            title = "Otto Cycle Efficiency",
            category = "Thermo",
            inputs = "r = $compRatio, γ = $gamma",
            result = ottoResult,
            onSave = onSave
        )
    }

    CalculatorCard(
        title = "Ideal Gas Characteristic Equation (Mass of Gas)",
        formula = "m = (P · V) / (R · T)",
        testTag = "calc_gas",
        onClear = {
            p1 = ""
            v1 = ""
            t1 = ""
            gasConstResult = null
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = p1,
                onValueChange = { p1 = it },
                label = { Text("Pressure P (Pa)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = v1,
                onValueChange = { v1 = it },
                label = { Text("Volume V (m³)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = t1,
                onValueChange = { t1 = it },
                label = { Text("Temp T (K)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                val p = p1.toDoubleOrNull() ?: 0.0
                val v = v1.toDoubleOrNull() ?: 0.0
                val t = t1.toDoubleOrNull() ?: 0.0
                val rAir = 287.0
                gasConstResult = if (t > 0) {
                    val mass = (p * v) / (rAir * t)
                    CalculationResult(
                        formulaDisplay = "m = (P · V) / (R · T)",
                        substitutionSteps = "m = ($p Pa × $v m³) / (287 J/kg·K × $t K)",
                        answer = mass,
                        formattedAnswer = String.format("%.4f", mass),
                        unit = "kg"
                    )
                } else {
                    CalculationResult("m = (P · V) / (R · T)", "", 0.0, "0", "kg", false, "Absolute temperature must be > 0 K.")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BlueprintBlue),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Compute Mass of Gas (m)")
        }
        ResultDisplayBox(
            title = "Ideal Gas Mass",
            category = "Thermo",
            inputs = "P = $p1 Pa, V = $v1 m³, T = $t1 K",
            result = gasConstResult,
            onSave = onSave
        )
    }
}

// 6. Unit Converter Section
@Composable
fun UnitConverterSection() {
    var selectedCategory by remember { mutableStateOf(UnitConverter.categories[0].name) }
    val cat = UnitConverter.categories.first { it.name == selectedCategory }

    var fromUnit by remember(selectedCategory) { mutableStateOf(cat.units[0].symbol) }
    var toUnit by remember(selectedCategory) { mutableStateOf(cat.units.getOrNull(1)?.symbol ?: cat.units[0].symbol) }
    var inputValue by remember { mutableStateOf("100") }

    val convertedValue = remember(inputValue, fromUnit, toUnit, selectedCategory) {
        val v = inputValue.toDoubleOrNull() ?: 0.0
        UnitConverter.convert(selectedCategory, v, fromUnit, toUnit)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_converter_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Mechanical SI Unit Converter",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Length, Force, Pressure / Stress, Power, Torque & Temperature",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            ScrollableTabRow(
                selectedTabIndex = UnitConverter.categories.indexOfFirst { it.name == selectedCategory },
                edgePadding = 0.dp,
                containerColor = Color.Transparent,
                divider = {}
            ) {
                UnitConverter.categories.forEach { c ->
                    Tab(
                        selected = selectedCategory == c.name,
                        onClick = {
                            selectedCategory = c.name
                            fromUnit = c.units[0].symbol
                            toUnit = c.units.getOrNull(1)?.symbol ?: c.units[0].symbol
                        },
                        text = { Text(c.name, fontSize = 12.sp) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = inputValue,
                onValueChange = { inputValue = it },
                label = { Text("Value to convert") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("From Unit:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    cat.units.forEach { u ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 2.dp)
                        ) {
                            RadioButton(
                                selected = fromUnit == u.symbol,
                                onClick = { fromUnit = u.symbol }
                            )
                            Text("${u.name} (${u.symbol})", fontSize = 12.sp)
                        }
                    }
                }

                Icon(
                    imageVector = Icons.Default.SwapHoriz,
                    contentDescription = "Convert",
                    tint = MechOrange,
                    modifier = Modifier.size(32.dp)
                )

                Column(modifier = Modifier.weight(1f)) {
                    Text("To Unit:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    cat.units.forEach { u ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 2.dp)
                        ) {
                            RadioButton(
                                selected = toUnit == u.symbol,
                                onClick = { toUnit = u.symbol }
                            )
                            Text("${u.name} (${u.symbol})", fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MechCharcoal)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Converted Result:",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = "$inputValue $fromUnit = ${String.format("%.4f", convertedValue)} $toUnit",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MechOrange
                    )
                }
            }
        }
    }
}

// 7. Calculation History View
@Composable
fun CalculationHistoryView(
    historyList: List<CalculationHistoryEntry>,
    onClearHistory: (() -> Unit)?
) {
    val dateFormat = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 96.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Past Calculations (${historyList.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            if (historyList.isNotEmpty() && onClearHistory != null) {
                TextButton(onClick = onClearHistory) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = null, tint = MechRed, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear All", color = MechRed, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (historyList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.History,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No saved calculations yet",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Use any calculator above and tap 'Save Calculation'",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(historyList) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = CardDefaults.outlinedCardBorder()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = BlueprintBlue.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = item.category,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BlueprintBlue,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }

                                Text(
                                    text = dateFormat.format(Date(item.timestamp)),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Inputs: ${item.inputs}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Formula: ${item.formulaDisplay}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BlueprintCyan
                            )

                            Text(
                                text = "Substitution: ${item.substitution}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF94A3B8)
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Result:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${item.answer} ${item.unit}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MechOrange
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorCard(
    title: String,
    formula: String,
    testTag: String,
    onClear: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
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
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )

                if (onClear != null) {
                    TextButton(onClick = onClear) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "Clear",
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Clear",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            PrecisionTag(
                text = "FORMULA: $formula",
                color = EngineeringBlue
            )

            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
fun ResultDisplayBox(
    title: String,
    category: String,
    inputs: String,
    result: CalculationResult?,
    onSave: ((String, String, String, String, String, String, String, String) -> Unit)? = null
) {
    if (result == null) return

    val context = LocalContext.current
    var isSaved by remember(result) { mutableStateOf(false) }

    Spacer(modifier = Modifier.height(12.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (result.isSuccess) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f) else EngineeringRedSubtle
        ),
        border = BorderStroke(
            1.dp,
            if (result.isSuccess) MaterialTheme.colorScheme.outline else EngineeringRed.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            if (result.isSuccess) {
                // Clearly labeled steps
                Text(
                    text = "FORMULA",
                    style = MaterialTheme.typography.labelSmall,
                    color = EngineeringBlue,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = result.formulaDisplay,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "SUBSTITUTION & CALCULATION",
                    style = MaterialTheme.typography.labelSmall,
                    color = EngineeringBlue,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = result.substitutionSteps,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp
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
                        text = "RESULT",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "${result.formattedAnswer} ${result.unit}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = IndustrialOrange
                    )
                }

                if (onSave != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = {
                            if (!isSaved) {
                                onSave(
                                    title,
                                    category,
                                    inputs,
                                    result.formulaDisplay,
                                    result.substitutionSteps,
                                    "${result.formulaDisplay} = ${result.formattedAnswer}",
                                    result.formattedAnswer,
                                    result.unit
                                )
                                isSaved = true
                                Toast.makeText(context, "Calculation saved to History!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (isSaved) EngineeringGreen else MaterialTheme.colorScheme.outline)
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Outlined.Check else Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            tint = if (isSaved) EngineeringGreen else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isSaved) "Saved to History" else "Save Calculation to History",
                            color = if (isSaved) EngineeringGreen else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                Text(
                    text = result.errorMessage ?: "Calculation error",
                    style = MaterialTheme.typography.bodySmall,
                    color = EngineeringRed,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
