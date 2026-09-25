package com.example

import com.example.data.content.FormulaBankData
import com.example.data.content.McqBankData
import com.example.data.content.PracticalBankData
import com.example.data.content.VivaBankData
import com.example.data.model.AttendanceRecord
import com.example.domain.calculator.CgpaCalculator
import com.example.domain.calculator.EngineeringCalculators
import com.example.domain.calculator.MultiSemesterEntry
import com.example.domain.calculator.SemesterSubjectEntry
import org.junit.Assert.*
import org.junit.Test

class EngineeringAuditTest {

    // ==========================================
    // 1. ENGINEERING CALCULATOR VALIDATION (Phase 5)
    // ==========================================

    @Test
    fun testForceCalculation_normalAndEdgeCases() {
        // Normal: m = 150 kg, a = 9.81 m/s² -> F = 1471.5 N
        val res = EngineeringCalculators.calculateForce(150.0, 9.81)
        assertTrue(res.isSuccess)
        assertEquals(1471.5, res.answer, 0.01)
        assertEquals("N (Newton)", res.unit)
        assertFalse(res.answer.isNaN())
        assertFalse(res.answer.isInfinite())

        // Zero mass -> should fail gracefully
        val resZero = EngineeringCalculators.calculateForce(0.0, 9.81)
        assertFalse(resZero.isSuccess)
        assertNotNull(resZero.errorMessage)

        // Negative mass -> should fail gracefully
        val resNeg = EngineeringCalculators.calculateForce(-10.0, 5.0)
        assertFalse(resNeg.isSuccess)
    }

    @Test
    fun testMomentCalculation() {
        val res = EngineeringCalculators.calculateMoment(250.0, 0.8)
        assertTrue(res.isSuccess)
        assertEquals(200.0, res.answer, 0.001)
        assertEquals("N·m (Newton-meter)", res.unit)

        val resNeg = EngineeringCalculators.calculateMoment(-50.0, 1.0)
        assertFalse(resNeg.isSuccess)
    }

    @Test
    fun testResultantCalculation() {
        // Orthogonal forces: 300 N and 400 N at 90° -> R = 500 N
        val res = EngineeringCalculators.calculateResultant(300.0, 400.0, 90.0)
        assertTrue(res.isSuccess)
        assertEquals(500.0, res.answer, 0.01)

        // Collinear forces: 100 N and 100 N at 0° -> R = 200 N
        val res0 = EngineeringCalculators.calculateResultant(100.0, 100.0, 0.0)
        assertTrue(res0.isSuccess)
        assertEquals(200.0, res0.answer, 0.01)
    }

    @Test
    fun testDirectStressCalculation() {
        // P = 50,000 N, A = 250 mm² -> σ = 200 MPa
        val res = EngineeringCalculators.calculateStress(50000.0, 250.0)
        assertTrue(res.isSuccess)
        assertEquals(200.0, res.answer, 0.001)
        assertEquals("MPa (N/mm²)", res.unit)

        // Division by zero prevention: A = 0
        val resZero = EngineeringCalculators.calculateStress(50000.0, 0.0)
        assertFalse(resZero.isSuccess)
        assertEquals(0.0, resZero.answer, 0.0)
        assertFalse(resZero.answer.isInfinite())
    }

    @Test
    fun testStrainAndYoungsModulus() {
        // ΔL = 0.05 mm, L = 50 mm -> ε = 0.001
        val strainRes = EngineeringCalculators.calculateStrain(0.05, 50.0)
        assertTrue(strainRes.isSuccess)
        assertEquals(0.001, strainRes.answer, 0.00001)

        // E = σ / ε = 200 MPa / 0.001 = 200,000 MPa = 200 GPa
        val eRes = EngineeringCalculators.calculateYoungsModulus(200.0, 0.001)
        assertTrue(eRes.isSuccess)
        assertEquals(200.0, eRes.answer, 0.1)
        assertEquals("GPa (10⁹ N/m²)", eRes.unit)

        // Zero strain prevention
        val eZero = EngineeringCalculators.calculateYoungsModulus(200.0, 0.0)
        assertFalse(eZero.isSuccess)
    }

    @Test
    fun testCuttingSpeedAndSpindleRpm() {
        // D = 50 mm, N = 636.62 RPM -> Vc ≈ 100 m/min
        val vcRes = EngineeringCalculators.calculateCuttingSpeed(50.0, 636.62)
        assertTrue(vcRes.isSuccess)
        assertEquals(100.0, vcRes.answer, 0.5)

        // Reverse: Vc = 100 m/min, D = 50 mm -> N ≈ 636.6 RPM
        val rpmRes = EngineeringCalculators.calculateSpindleRpm(100.0, 50.0)
        assertTrue(rpmRes.isSuccess)
        assertEquals(636.62, rpmRes.answer, 0.5)

        // Zero diameter safety
        val rpmZero = EngineeringCalculators.calculateSpindleRpm(100.0, 0.0)
        assertFalse(rpmZero.isSuccess)
        assertEquals(0.0, rpmZero.answer, 0.0)
    }

    @Test
    fun testReynoldsNumberRegimes() {
        // Laminar: ρ = 1000 kg/m³, v = 0.1 m/s, D = 0.01 m, μ = 0.001 Pa·s -> Re = 1000 (< 2000)
        val lamRes = EngineeringCalculators.calculateReynoldsNumber(1000.0, 0.1, 0.01, 0.001)
        assertTrue(lamRes.isSuccess)
        assertEquals(1000.0, lamRes.answer, 0.1)
        assertTrue(lamRes.formattedAnswer.contains("Laminar"))

        // Turbulent: v = 1.0 m/s -> Re = 10,000 (> 4000)
        val turbRes = EngineeringCalculators.calculateReynoldsNumber(1000.0, 1.0, 0.01, 0.001)
        assertTrue(turbRes.isSuccess)
        assertEquals(10000.0, turbRes.answer, 0.1)
        assertTrue(turbRes.formattedAnswer.contains("Turbulent"))

        // Zero viscosity safety
        val zeroVisc = EngineeringCalculators.calculateReynoldsNumber(1000.0, 1.0, 0.01, 0.0)
        assertFalse(zeroVisc.isSuccess)
    }

    @Test
    fun testThermalEfficiencyAndOttoEfficiency() {
        // W = 40 kJ, Q_in = 100 kJ -> η = 40%
        val etaRes = EngineeringCalculators.calculateThermalEfficiency(40.0, 100.0)
        assertTrue(etaRes.isSuccess)
        assertEquals(40.0, etaRes.answer, 0.01)

        // Violation of 1st law: W > Q_in (e.g. W = 150, Q = 100)
        val invalidEta = EngineeringCalculators.calculateThermalEfficiency(150.0, 100.0)
        assertFalse(invalidEta.isSuccess)

        // Otto cycle: r = 8, γ = 1.4 -> η = [1 - 1/(8^0.4)] * 100% ≈ 56.47%
        val ottoRes = EngineeringCalculators.calculateOttoEfficiency(8.0, 1.4)
        assertTrue(ottoRes.isSuccess)
        assertEquals(56.47, ottoRes.answer, 0.1)

        // Invalid compression ratio <= 1
        val invalidOtto = EngineeringCalculators.calculateOttoEfficiency(1.0, 1.4)
        assertFalse(invalidOtto.isSuccess)
    }

    // ==========================================
    // 2. ATTENDANCE PREDICTION VALIDATION (Phase 6)
    // ==========================================

    @Test
    fun testAttendance_zeroZero_case() {
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 0,
            totalLectures = 0,
            targetPercentage = 75
        )
        assertEquals(0f, record.percentage, 0.001f)
        assertEquals(0, record.lecturesNeededForTarget)
        assertEquals(0, record.lecturesCanMiss)
    }

    @Test
    fun testAttendance_zeroOfTen_case() {
        // Attended 0 / 10, Target 75%
        // Target formula: needed = ceil((0.75 * 10 - 0) / (1 - 0.75)) = ceil(7.5 / 0.25) = 30
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 0,
            totalLectures = 10,
            targetPercentage = 75
        )
        assertEquals(0f, record.percentage, 0.001f)
        assertEquals(30, record.lecturesNeededForTarget)
        assertEquals(0, record.lecturesCanMiss)

        // Verification: If student attends 30 consecutive lectures: (0 + 30) / (10 + 30) = 30 / 40 = 75%
        val newPct = (30f / 40f) * 100f
        assertEquals(75f, newPct, 0.001f)
    }

    @Test
    fun testAttendance_tenOfTen_case() {
        // Attended 10 / 10, Target 75%
        // canMiss = floor(10 / 0.75 - 10) = floor(13.33 - 10) = 3
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 10,
            totalLectures = 10,
            targetPercentage = 75
        )
        assertEquals(100f, record.percentage, 0.001f)
        assertEquals(0, record.lecturesNeededForTarget)
        assertEquals(3, record.lecturesCanMiss)

        // Verification: If student misses 3: 10 / 13 = 76.9% >= 75%
        val missPct = (10f / 13f) * 100f
        assertTrue(missPct >= 75f)
        // If student misses 4: 10 / 14 = 71.4% < 75%
        val unsafePct = (10f / 14f) * 100f
        assertTrue(unsafePct < 75f)
    }

    @Test
    fun testAttendance_74Of100_case() {
        // Attended 74 / 100, Target 75%
        // needed = ceil((0.75 * 100 - 74) / 0.25) = ceil(1 / 0.25) = 4
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 74,
            totalLectures = 100,
            targetPercentage = 75
        )
        assertEquals(74f, record.percentage, 0.001f)
        assertEquals(4, record.lecturesNeededForTarget)
        assertEquals(0, record.lecturesCanMiss)

        // Verification: (74 + 4) / (100 + 4) = 78 / 104 = 0.75 = 75%
        val verifiedPct = (78f / 104f) * 100f
        assertEquals(75f, verifiedPct, 0.001f)
    }

    @Test
    fun testAttendance_75Of100_case() {
        // Attended 75 / 100, Target 75%
        // canMiss = floor(75 / 0.75 - 100) = 0
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 75,
            totalLectures = 100,
            targetPercentage = 75
        )
        assertEquals(75f, record.percentage, 0.001f)
        assertEquals(0, record.lecturesNeededForTarget)
        assertEquals(0, record.lecturesCanMiss)
    }

    @Test
    fun testAttendance_99Of100_case() {
        // Attended 99 / 100, Target 75%
        // canMiss = floor(99 / 0.75 - 100) = 132 - 100 = 32
        val record = AttendanceRecord(
            subjectName = "Strength of Materials",
            attendedLectures = 99,
            totalLectures = 100,
            targetPercentage = 75
        )
        assertEquals(99f, record.percentage, 0.001f)
        assertEquals(0, record.lecturesNeededForTarget)
        assertEquals(32, record.lecturesCanMiss)

        // Verification: 99 / (100 + 32) = 99 / 132 = 0.75 = 75%
        val verifiedPct = (99f / 132f) * 100f
        assertEquals(75f, verifiedPct, 0.001f)
    }

    // ==========================================
    // 3. SGPA / CGPA VALIDATION (Phase 7)
    // ==========================================

    @Test
    fun testSgpaCalculation_emptyList() {
        val summary = CgpaCalculator.calculateSemesterSummary(emptyList())
        assertEquals(0, summary.totalMarksObtained)
        assertEquals(0, summary.totalMaxMarks)
        assertEquals(0f, summary.sgpa, 0.001f)
        assertEquals("No Data", summary.classAwarded)
    }

    @Test
    fun testSgpaCalculation_perfectScores() {
        val subjects = listOf(
            SemesterSubjectEntry("1", "Subject A", 100, 100, 4),
            SemesterSubjectEntry("2", "Subject B", 100, 100, 4)
        )
        val summary = CgpaCalculator.calculateSemesterSummary(subjects)
        assertEquals(10f, summary.sgpa, 0.001f)
        assertEquals(100f, summary.overallPercentage, 0.001f)
        assertTrue(summary.classAwarded.contains("Distinction"))
    }

    @Test
    fun testSgpaCalculation_passingAndFailingThresholds() {
        // 40% threshold = pass (Grade point 5)
        val passEntry = SemesterSubjectEntry("1", "Pass Sub", 40, 100, 4)
        assertEquals(5, passEntry.gradePoint)
        assertEquals("C (Pass)", passEntry.gradeLetter)

        // 39% threshold = fail (Grade point 0)
        val failEntry = SemesterSubjectEntry("2", "Fail Sub", 39, 100, 4)
        assertEquals(0, failEntry.gradePoint)
        assertEquals("F (Fail)", failEntry.gradeLetter)
    }

    @Test
    fun testCgpaCalculation_multiSemesterWeighted() {
        val semesters = listOf(
            MultiSemesterEntry(1, 8.0f, 20),
            MultiSemesterEntry(2, 9.0f, 20),
            MultiSemesterEntry(3, 10.0f, 20)
        )
        val (cgpa, percentage) = CgpaCalculator.calculateCumulativeCgpa(semesters, 9.5f)
        assertEquals(9.0f, cgpa, 0.001f)
        assertEquals(85.5f, percentage, 0.01f)
    }

    // ==========================================
    // 4. CONTENT INTEGRITY VALIDATION (Phase 2 & 8)
    // ==========================================

    @Test
    fun testMcqBankIntegrity() {
        val questions = McqBankData.questions
        assertTrue("MCQ dataset must not be empty", questions.isNotEmpty())

        for (q in questions) {
            assertTrue("Question ID must be non-empty", q.id.isNotBlank())
            assertTrue("Question text must be non-empty", q.question.isNotBlank())
            assertTrue("Question must have at least 2 options: ${q.id}", q.options.size >= 2)
            assertTrue(
                "Correct index must be within options range for ${q.id}: index ${q.correctIndex}, options size ${q.options.size}",
                q.correctIndex in 0 until q.options.size
            )
            assertTrue("Explanation must be non-empty for ${q.id}", q.explanation.isNotBlank())
            assertTrue("Subject name must be non-empty for ${q.id}", q.subjectName.isNotBlank())
        }
    }

    @Test
    fun testFormulaBankIntegrity() {
        val formulas = FormulaBankData.formulas
        assertTrue("Formula dataset must not be empty", formulas.isNotEmpty())

        for (f in formulas) {
            assertTrue("Formula ID must be non-empty", f.id.isNotBlank())
            assertTrue("Formula title must be non-empty", f.title.isNotBlank())
            assertTrue("Formula expression must be non-empty", f.formulaDisplay.isNotBlank())
            assertTrue("Category must be non-empty for formula ${f.id}", f.category.isNotBlank())
            assertTrue("Subject hint must be non-empty for formula ${f.id}", f.subjectHint.isNotBlank())
        }
    }

    @Test
    fun testPracticalBankIntegrity() {
        val practicals = PracticalBankData.practicals
        assertTrue("Practical dataset must not be empty", practicals.isNotEmpty())

        for (p in practicals) {
            assertTrue("Practical ID must be non-empty", p.id.isNotBlank())
            assertTrue("Aim must be non-empty for ${p.id}", p.aim.isNotBlank())
            assertTrue("Apparatus list must not be empty for ${p.id}", p.apparatus.isNotEmpty())
            assertTrue("Procedure must not be empty for ${p.id}", p.procedure.isNotEmpty())
            assertTrue("Calculation formulas must not be empty for ${p.id}", p.calculationFormulas.isNotEmpty())
            assertTrue("Precautions must not be empty for ${p.id}", p.precautions.isNotEmpty())
        }
    }

    @Test
    fun testVivaBankIntegrity() {
        val vivaList = VivaBankData.questions
        assertTrue("Viva dataset must not be empty", vivaList.isNotEmpty())

        for (v in vivaList) {
            assertTrue("Viva ID must be non-empty", v.id.isNotBlank())
            assertTrue("Viva question must be non-empty", v.question.isNotBlank())
            assertTrue("Viva answer must be non-empty", v.answer.isNotBlank())
            assertTrue("Category must be non-empty", v.category.isNotBlank())
            assertTrue("Subject hint must be non-empty", v.subjectHint.isNotBlank())
        }
    }
}
