package com.example

import com.example.domain.calculator.CgpaCalculator
import com.example.domain.calculator.MechanicalCalculators
import com.example.domain.calculator.MultiSemesterEntry
import com.example.domain.calculator.SemesterSubjectEntry
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun testDirectStressCalculator() {
        val loadKn = 50.0 // 50 kN = 50,000 N
        val areaMm2 = 500.0 // 500 mm²
        val stress = MechanicalCalculators.directStress(loadKn, areaMm2)
        assertEquals(100.0, stress, 0.001) // 50,000 / 500 = 100 MPa
    }

    @Test
    fun testCuttingSpeedCalculator() {
        val diameterMm = 50.0
        val rpm = 636.62
        val vc = MechanicalCalculators.cuttingSpeed(diameterMm, rpm)
        assertEquals(100.0, vc, 0.5) // (π * 50 * 636.62) / 1000 ≈ 100 m/min
    }

    @Test
    fun testSemesterSgpaCalculation() {
        val subjects = listOf(
            SemesterSubjectEntry("1", "SOM", 85, 100, 4), // >=80 -> Grade Point 10
            SemesterSubjectEntry("2", "FMM", 75, 100, 4), // >=70 -> Grade Point 9
            SemesterSubjectEntry("3", "TE", 65, 100, 4)   // >=60 -> Grade Point 8
        )
        val summary = CgpaCalculator.calculateSemesterSummary(subjects)
        assertEquals(225, summary.totalMarksObtained)
        assertEquals(300, summary.totalMaxMarks)
        assertEquals(75.0, summary.overallPercentage.toDouble(), 0.01)
        assertEquals(9.0, summary.sgpa.toDouble(), 0.01)
        assertTrue(summary.classAwarded.contains("First Class with Distinction"))
    }

    @Test
    fun testCumulativeCgpaCalculation() {
        val sems = listOf(
            MultiSemesterEntry(1, 8.0f, 20),
            MultiSemesterEntry(2, 9.0f, 20)
        )
        val (cgpa, percentage) = CgpaCalculator.calculateCumulativeCgpa(sems, 9.5f)
        assertEquals(8.5, cgpa.toDouble(), 0.01)
        assertEquals(80.75, percentage.toDouble(), 0.05)
    }
}
