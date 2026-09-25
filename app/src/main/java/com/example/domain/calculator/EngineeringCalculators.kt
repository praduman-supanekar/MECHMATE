package com.example.domain.calculator

import kotlin.math.*

data class CalculationResult(
    val formulaDisplay: String,
    val substitutionSteps: String,
    val answer: Double,
    val formattedAnswer: String,
    val unit: String,
    val isSuccess: Boolean = true,
    val errorMessage: String? = null
)

object EngineeringCalculators {

    // --- 1. Engineering Mechanics ---

    fun calculateForce(massKg: Double, accelerationMps2: Double): CalculationResult {
        if (massKg <= 0 || accelerationMps2 < 0) {
            return CalculationResult("F = m · a", "", 0.0, "0", "N", false, "Mass must be positive and acceleration non-negative.")
        }
        val force = massKg * accelerationMps2
        return CalculationResult(
            formulaDisplay = "F = m · a",
            substitutionSteps = "F = $massKg kg × $accelerationMps2 m/s²",
            answer = force,
            formattedAnswer = String.format("%.3f", force),
            unit = "N (Newton)"
        )
    }

    fun calculateMoment(forceN: Double, distanceMeters: Double): CalculationResult {
        if (forceN < 0 || distanceMeters < 0) {
            return CalculationResult("M = F · d", "", 0.0, "0", "N·m", false, "Force and distance must be non-negative.")
        }
        val moment = forceN * distanceMeters
        return CalculationResult(
            formulaDisplay = "M = F · d",
            substitutionSteps = "M = $forceN N × $distanceMeters m",
            answer = moment,
            formattedAnswer = String.format("%.3f", moment),
            unit = "N·m (Newton-meter)"
        )
    }

    fun calculateResultant(f1: Double, f2: Double, thetaDegrees: Double): CalculationResult {
        if (f1 < 0 || f2 < 0) {
            return CalculationResult("R = √(F₁² + F₂² + 2F₁F₂ cos θ)", "", 0.0, "0", "N", false, "Forces cannot be negative.")
        }
        val rad = Math.toRadians(thetaDegrees)
        val rSquare = f1 * f1 + f2 * f2 + 2 * f1 * f2 * cos(rad)
        val r = sqrt(max(0.0, rSquare))
        return CalculationResult(
            formulaDisplay = "R = √(F₁² + F₂² + 2·F₁·F₂·cos θ)",
            substitutionSteps = "R = √($f1² + $f2² + 2 × $f1 × $f2 × cos($thetaDegrees°))\nR = √(${String.format("%.2f", rSquare)})",
            answer = r,
            formattedAnswer = String.format("%.3f", r),
            unit = "N"
        )
    }

    fun calculateFriction(mu: Double, normalForceN: Double): CalculationResult {
        if (mu < 0 || normalForceN < 0) {
            return CalculationResult("F_f = μ · N", "", 0.0, "0", "N", false, "Values cannot be negative.")
        }
        val f = mu * normalForceN
        return CalculationResult(
            formulaDisplay = "F_f = μ · N",
            substitutionSteps = "F_f = $mu × $normalForceN N",
            answer = f,
            formattedAnswer = String.format("%.3f", f),
            unit = "N"
        )
    }

    // --- 2. Strength of Materials ---

    fun calculateStress(loadN: Double, areaMm2: Double): CalculationResult {
        if (areaMm2 <= 0) {
            return CalculationResult("σ = P / A", "", 0.0, "0", "MPa", false, "Area must be greater than zero.")
        }
        val stress = loadN / areaMm2
        return CalculationResult(
            formulaDisplay = "σ = P / A",
            substitutionSteps = "σ = $loadN N / $areaMm2 mm²",
            answer = stress,
            formattedAnswer = String.format("%.3f", stress),
            unit = "MPa (N/mm²)"
        )
    }

    fun calculateStrain(changeInLengthMm: Double, originalLengthMm: Double): CalculationResult {
        if (originalLengthMm <= 0) {
            return CalculationResult("ε = ΔL / L", "", 0.0, "0", "dimensionless", false, "Original length must be positive.")
        }
        val strain = changeInLengthMm / originalLengthMm
        return CalculationResult(
            formulaDisplay = "ε = ΔL / L",
            substitutionSteps = "ε = $changeInLengthMm mm / $originalLengthMm mm",
            answer = strain,
            formattedAnswer = String.format("%.6f", strain),
            unit = "dimensionless (strain)"
        )
    }

    fun calculateYoungsModulus(stressMpa: Double, strain: Double): CalculationResult {
        if (strain <= 0) {
            return CalculationResult("E = σ / ε", "", 0.0, "0", "GPa", false, "Strain must be greater than zero.")
        }
        val eMpa = stressMpa / strain
        val eGpa = eMpa / 1000.0
        return CalculationResult(
            formulaDisplay = "E = σ / ε",
            substitutionSteps = "E = $stressMpa MPa / $strain = ${String.format("%.1f", eMpa)} MPa",
            answer = eGpa,
            formattedAnswer = String.format("%.2f", eGpa),
            unit = "GPa (10⁹ N/m²)"
        )
    }

    fun calculateFactorOfSafety(ultimateOrYieldStress: Double, allowableStress: Double): CalculationResult {
        if (allowableStress <= 0 || ultimateOrYieldStress <= 0) {
            return CalculationResult("FOS = σ_limit / σ_allowable", "", 0.0, "0", "ratio", false, "Stress values must be greater than zero.")
        }
        val fos = ultimateOrYieldStress / allowableStress
        return CalculationResult(
            formulaDisplay = "FOS = σ_limit / σ_allowable",
            substitutionSteps = "FOS = $ultimateOrYieldStress MPa / $allowableStress MPa",
            answer = fos,
            formattedAnswer = String.format("%.2f", fos),
            unit = "ratio (FOS)"
        )
    }

    fun calculateBendingStress(momentNmm: Double, yDistanceMm: Double, momentOfInertiaMm4: Double): CalculationResult {
        if (momentOfInertiaMm4 <= 0) {
            return CalculationResult("σ_b = (M · y) / I", "", 0.0, "0", "MPa", false, "Moment of inertia must be greater than zero.")
        }
        val stress = (momentNmm * yDistanceMm) / momentOfInertiaMm4
        return CalculationResult(
            formulaDisplay = "σ_b = (M · y) / I",
            substitutionSteps = "σ_b = ($momentNmm N·mm × $yDistanceMm mm) / $momentOfInertiaMm4 mm⁴",
            answer = stress,
            formattedAnswer = String.format("%.3f", stress),
            unit = "MPa (N/mm²)"
        )
    }

    fun calculateShearStress(shearForceN: Double, areaMm2: Double): CalculationResult {
        if (areaMm2 <= 0) {
            return CalculationResult("τ = F / A", "", 0.0, "0", "MPa", false, "Area must be positive.")
        }
        val tau = shearForceN / areaMm2
        return CalculationResult(
            formulaDisplay = "τ = F / A",
            substitutionSteps = "τ = $shearForceN N / $areaMm2 mm²",
            answer = tau,
            formattedAnswer = String.format("%.3f", tau),
            unit = "MPa"
        )
    }

    fun calculateTorsionalStress(torqueNmm: Double, shaftRadiusMm: Double, polarMomentJ: Double): CalculationResult {
        if (polarMomentJ <= 0) {
            return CalculationResult("τ = (T · r) / J", "", 0.0, "0", "MPa", false, "Polar moment J must be positive.")
        }
        val tau = (torqueNmm * shaftRadiusMm) / polarMomentJ
        return CalculationResult(
            formulaDisplay = "τ = (T · r) / J",
            substitutionSteps = "τ = ($torqueNmm N·mm × $shaftRadiusMm mm) / $polarMomentJ mm⁴",
            answer = tau,
            formattedAnswer = String.format("%.3f", tau),
            unit = "MPa (N/mm²)"
        )
    }

    fun calculateTorsionStress(torqueNmm: Double, shaftRadiusMm: Double, polarMomentJ: Double): CalculationResult =
        calculateTorsionalStress(torqueNmm, shaftRadiusMm, polarMomentJ)

    // --- 3. Manufacturing ---

    fun calculateCuttingSpeed(diameterMm: Double, rpm: Double): CalculationResult {
        if (diameterMm <= 0 || rpm <= 0) {
            return CalculationResult("V = (π · D · N) / 1000", "", 0.0, "0", "m/min", false, "Diameter and RPM must be positive.")
        }
        val v = (PI * diameterMm * rpm) / 1000.0
        return CalculationResult(
            formulaDisplay = "V_c = (π · D · N) / 1000",
            substitutionSteps = "V_c = (π × $diameterMm mm × $rpm RPM) / 1000",
            answer = v,
            formattedAnswer = String.format("%.2f", v),
            unit = "m/min (meters/minute)"
        )
    }

    fun calculateSpindleRpm(cuttingSpeedMpm: Double, diameterMm: Double): CalculationResult {
        if (cuttingSpeedMpm <= 0 || diameterMm <= 0) {
            return CalculationResult("N = (1000 · V) / (π · D)", "", 0.0, "0", "RPM", false, "Values must be positive.")
        }
        val n = (1000.0 * cuttingSpeedMpm) / (PI * diameterMm)
        return CalculationResult(
            formulaDisplay = "N = (1000 · V_c) / (π · D)",
            substitutionSteps = "N = (1000 × $cuttingSpeedMpm) / (π × $diameterMm)",
            answer = n,
            formattedAnswer = String.format("%.1f", n),
            unit = "RPM"
        )
    }

    fun calculateFeedRate(feedPerRevMm: Double, rpm: Double): CalculationResult {
        if (feedPerRevMm <= 0 || rpm <= 0) {
            return CalculationResult("f_m = f_r · N", "", 0.0, "0", "mm/min", false, "Values must be positive.")
        }
        val fm = feedPerRevMm * rpm
        return CalculationResult(
            formulaDisplay = "f_m = f_r · N",
            substitutionSteps = "f_m = $feedPerRevMm mm/rev × $rpm RPM",
            answer = fm,
            formattedAnswer = String.format("%.2f", fm),
            unit = "mm/min"
        )
    }

    fun calculateMachiningTime(lengthMm: Double, feedMmRev: Double, rpm: Double): CalculationResult {
        if (lengthMm <= 0 || feedMmRev <= 0 || rpm <= 0) {
            return CalculationResult("T = L / (f · N)", "", 0.0, "0", "min", false, "All parameters must be positive.")
        }
        val timeMin = lengthMm / (feedMmRev * rpm)
        val timeSec = timeMin * 60.0
        return CalculationResult(
            formulaDisplay = "T = L / (f · N)",
            substitutionSteps = "T = $lengthMm mm / ($feedMmRev mm/rev × $rpm RPM) = $lengthMm / ${feedMmRev * rpm}",
            answer = timeMin,
            formattedAnswer = "${String.format("%.2f", timeMin)} min (${String.format("%.1f", timeSec)} sec)",
            unit = "minutes"
        )
    }

    fun calculateMRR(cuttingSpeedMpm: Double, feedMmRev: Double, depthOfCutMm: Double): CalculationResult {
        if (cuttingSpeedMpm <= 0 || feedMmRev <= 0 || depthOfCutMm <= 0) {
            return CalculationResult("MRR = 1000 · V · f · d", "", 0.0, "0", "mm³/min", false, "Values must be positive.")
        }
        val mrr = 1000.0 * cuttingSpeedMpm * feedMmRev * depthOfCutMm
        return CalculationResult(
            formulaDisplay = "MRR = 1000 · V_c · f · d",
            substitutionSteps = "MRR = 1000 × $cuttingSpeedMpm × $feedMmRev × $depthOfCutMm",
            answer = mrr,
            formattedAnswer = String.format("%.1f", mrr),
            unit = "mm³/min (${String.format("%.2f", mrr / 1000.0)} cm³/min)"
        )
    }

    // --- 4. Fluid Mechanics ---

    fun calculateHydrostaticPressure(densityKgM3: Double, depthMeters: Double): CalculationResult {
        if (densityKgM3 <= 0 || depthMeters < 0) {
            return CalculationResult("P = ρ · g · h", "", 0.0, "0", "kPa", false, "Values must be non-negative.")
        }
        val g = 9.81
        val pPa = densityKgM3 * g * depthMeters
        val pKpa = pPa / 1000.0
        val pBar = pPa / 100000.0
        return CalculationResult(
            formulaDisplay = "P = ρ · g · h",
            substitutionSteps = "P = $densityKgM3 kg/m³ × 9.81 m/s² × $depthMeters m = ${String.format("%.1f", pPa)} Pa",
            answer = pKpa,
            formattedAnswer = "${String.format("%.2f", pKpa)} kPa (${String.format("%.3f", pBar)} bar)",
            unit = "kPa"
        )
    }

    fun calculateFlowRate(areaM2: Double, velocityMps: Double): CalculationResult {
        if (areaM2 <= 0 || velocityMps < 0) {
            return CalculationResult("Q = A · v", "", 0.0, "0", "m³/s", false, "Area must be positive.")
        }
        val q = areaM2 * velocityMps
        val litersPerSec = q * 1000.0
        return CalculationResult(
            formulaDisplay = "Q = A · v",
            substitutionSteps = "Q = $areaM2 m² × $velocityMps m/s",
            answer = q,
            formattedAnswer = "${String.format("%.4f", q)} m³/s (${String.format("%.2f", litersPerSec)} L/s)",
            unit = "m³/s"
        )
    }

    fun calculateReynoldsNumber(densityKgM3: Double, velocityMps: Double, diameterM: Double, dynamicViscosityPaS: Double): CalculationResult {
        if (dynamicViscosityPaS <= 0 || diameterM <= 0 || densityKgM3 <= 0 || velocityMps <= 0) {
            return CalculationResult("Re = (ρ · v · D) / μ", "", 0.0, "0", "dimensionless", false, "All parameters must be positive.")
        }
        val re = (densityKgM3 * velocityMps * diameterM) / dynamicViscosityPaS
        val regime = when {
            re < 2000 -> "Laminar Flow (Re < 2000)"
            re <= 4000 -> "Transition Flow (2000 ≤ Re ≤ 4000)"
            else -> "Turbulent Flow (Re > 4000)"
        }
        return CalculationResult(
            formulaDisplay = "Re = (ρ · v · D) / μ",
            substitutionSteps = "Re = ($densityKgM3 × $velocityMps × $diameterM) / $dynamicViscosityPaS",
            answer = re,
            formattedAnswer = "${String.format("%.1f", re)} [$regime]",
            unit = "dimensionless"
        )
    }

    // --- 5. Thermodynamics ---

    fun calculateThermalEfficiency(workOutputKj: Double, heatInputKj: Double): CalculationResult {
        if (heatInputKj <= 0 || workOutputKj < 0) {
            return CalculationResult("η = (W / Q_in) × 100", "", 0.0, "0", "%", false, "Heat input must be positive.")
        }
        if (workOutputKj > heatInputKj) {
            return CalculationResult("η = (W / Q_in) × 100", "", 0.0, "0", "%", false, "Work cannot exceed heat input (violates 1st Law).")
        }
        val eta = (workOutputKj / heatInputKj) * 100.0
        return CalculationResult(
            formulaDisplay = "η_th = (W_net / Q_in) × 100%",
            substitutionSteps = "η = ($workOutputKj kJ / $heatInputKj kJ) × 100%",
            answer = eta,
            formattedAnswer = String.format("%.2f", eta),
            unit = "%"
        )
    }

    fun calculateOttoEfficiency(compressionRatio: Double, gamma: Double = 1.4): CalculationResult {
        if (compressionRatio <= 1.0 || gamma <= 1.0) {
            return CalculationResult("η = [1 - 1 / r^(γ-1)] × 100", "", 0.0, "0", "%", false, "Compression ratio and γ must be greater than 1.")
        }
        val eta = (1.0 - (1.0 / compressionRatio.pow(gamma - 1.0))) * 100.0
        return CalculationResult(
            formulaDisplay = "η_otto = [1 - 1 / r^(γ - 1)] × 100%",
            substitutionSteps = "η = [1 - 1 / ($compressionRatio^(${String.format("%.2f", gamma - 1.0)}))] × 100%",
            answer = eta,
            formattedAnswer = String.format("%.2f", eta),
            unit = "%"
        )
    }

    fun calculateCop(desiredRefrigerationKj: Double, workInputKj: Double): CalculationResult {
        if (workInputKj <= 0 || desiredRefrigerationKj < 0) {
            return CalculationResult("COP = Q_L / W", "", 0.0, "0", "ratio", false, "Work input must be greater than zero.")
        }
        val cop = desiredRefrigerationKj / workInputKj
        return CalculationResult(
            formulaDisplay = "COP_ref = Q_L / W_in",
            substitutionSteps = "COP = $desiredRefrigerationKj kJ / $workInputKj kJ",
            answer = cop,
            formattedAnswer = String.format("%.2f", cop),
            unit = "ratio (COP)"
        )
    }

    fun calculateHeatTransfer(massKg: Double, specificHeatCp: Double, deltaTCelsius: Double): CalculationResult {
        if (massKg <= 0 || specificHeatCp <= 0) {
            return CalculationResult("Q = m · c · ΔT", "", 0.0, "0", "kJ", false, "Mass and specific heat must be positive.")
        }
        val q = massKg * specificHeatCp * deltaTCelsius
        return CalculationResult(
            formulaDisplay = "Q = m · c_p · ΔT",
            substitutionSteps = "Q = $massKg kg × $specificHeatCp kJ/(kg·K) × $deltaTCelsius K",
            answer = q,
            formattedAnswer = String.format("%.2f", q),
            unit = "kJ"
        )
    }

    fun calculateGasWork(pressureKpa: Double, initialVolumeM3: Double, finalVolumeM3: Double): CalculationResult {
        val deltaV = finalVolumeM3 - initialVolumeM3
        val work = pressureKpa * deltaV
        return CalculationResult(
            formulaDisplay = "W = P · ΔV = P · (V₂ - V₁)",
            substitutionSteps = "W = $pressureKpa kPa × ($finalVolumeM3 - $initialVolumeM3) m³ = $pressureKpa × ${String.format("%.4f", deltaV)}",
            answer = work,
            formattedAnswer = String.format("%.3f", work),
            unit = "kJ"
        )
    }
}
