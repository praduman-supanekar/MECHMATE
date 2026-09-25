package com.example.domain.calculator

data class SemesterSubjectEntry(
    val id: String,
    val subjectName: String,
    val marksObtained: Int,
    val maxMarks: Int = 100,
    val credits: Int = 4
) {
    val percentage: Float
        get() = if (maxMarks > 0) (marksObtained.toFloat() / maxMarks.toFloat()) * 100f else 0f

    val gradePoint: Int
        get() = when {
            percentage >= 80f -> 10 // O / A+
            percentage >= 70f -> 9  // A
            percentage >= 60f -> 8  // B+
            percentage >= 50f -> 7  // B
            percentage >= 45f -> 6  // C
            percentage >= 40f -> 5  // D (Pass)
            else -> 0               // F (Fail)
        }

    val gradeLetter: String
        get() = when {
            percentage >= 80f -> "O (Outstanding)"
            percentage >= 70f -> "A+ (Excellent)"
            percentage >= 60f -> "A (Very Good)"
            percentage >= 50f -> "B+ (Good)"
            percentage >= 45f -> "B (Above Average)"
            percentage >= 40f -> "C (Pass)"
            else -> "F (Fail)"
        }
}

data class SemesterCalculationSummary(
    val totalMarksObtained: Int,
    val totalMaxMarks: Int,
    val overallPercentage: Float,
    val totalCredits: Int,
    val sgpa: Float,
    val classAwarded: String
)

data class MultiSemesterEntry(
    val semesterNumber: Int,
    val sgpaOrGpa: Float,
    val credits: Int = 24
)

object CgpaCalculator {

    const val MSBTE_CGPA_NOTE = "Configurable Rule: Many institutions and employers use Percentage = CGPA × 9.5 or direct marks aggregate. Consult your institute's verified conversion table."

    fun calculateSemesterSummary(entries: List<SemesterSubjectEntry>): SemesterCalculationSummary {
        if (entries.isEmpty()) {
            return SemesterCalculationSummary(0, 0, 0f, 0, 0f, "No Data")
        }
        val totalObtained = entries.sumOf { it.marksObtained }
        val totalMax = entries.sumOf { it.maxMarks }
        val percentage = if (totalMax > 0) (totalObtained.toFloat() / totalMax.toFloat()) * 100f else 0f

        val totalCredits = entries.sumOf { it.credits }
        val weightedGradePoints = entries.sumOf { it.gradePoint * it.credits }
        val sgpa = if (totalCredits > 0) weightedGradePoints.toFloat() / totalCredits.toFloat() else 0f

        val classAwarded = when {
            percentage >= 75f -> "First Class with Distinction (Dist.)"
            percentage >= 60f -> "First Class (I-Class)"
            percentage >= 50f -> "Second Class (II-Class)"
            percentage >= 40f -> "Pass Class"
            else -> "ATKT / Needs Improvement"
        }

        return SemesterCalculationSummary(
            totalMarksObtained = totalObtained,
            totalMaxMarks = totalMax,
            overallPercentage = percentage,
            totalCredits = totalCredits,
            sgpa = sgpa,
            classAwarded = classAwarded
        )
    }

    fun calculateCumulativeCgpa(semesters: List<MultiSemesterEntry>, conversionMultiplier: Float = 9.5f): Pair<Float, Float> {
        if (semesters.isEmpty()) return Pair(0f, 0f)
        val totalCredits = semesters.sumOf { it.credits }
        val weightedSum = semesters.sumOf { (it.sgpaOrGpa * it.credits).toDouble() }.toFloat()
        val cgpa = if (totalCredits > 0) weightedSum / totalCredits.toFloat() else 0f
        val calculatedPercentage = cgpa * conversionMultiplier
        return Pair(cgpa, calculatedPercentage)
    }
}
