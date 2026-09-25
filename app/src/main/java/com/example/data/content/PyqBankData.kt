package com.example.data.content

import com.example.data.model.ContentSourceMetadata

data class PyqPaper(
    val id: String,
    val semester: Int,
    val subjectName: String,
    val courseCode: String,
    val year: String,
    val examType: String, // Summer, Winter
    val isVerified: Boolean = true,
    val totalMarks: Int = 70,
    val timeDurationHours: String = "3 Hours",
    val topicDistribution: Map<String, Int> = emptyMap(),
    val questions: List<PyqQuestionSection>,
    val metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
)

data class PyqQuestionItem(
    val id: String,
    val questionText: String,
    val marks: Int,
    val repetitionTag: String? = null, // e.g., "Asked 3x in last 5 years"
    val topic: String,
    val modelAnswer: String,
    val markingScheme: String
)

data class PyqQuestionSection(
    val sectionNumber: Int,
    val instruction: String,
    val marksPerSubQuestion: Int,
    val subQuestions: List<String> = emptyList(),
    val detailedQuestions: List<PyqQuestionItem> = emptyList()
)

object PyqBankData {

    val examYears = listOf("All Years", "2024", "2023", "2022")
    val examTypes = listOf("All Sessions", "Summer", "Winter")

    val papers: List<PyqPaper> = listOf(
        PyqPaper(
            id = "pyq_som_w23",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            courseCode = "22306",
            year = "2023",
            examType = "Winter",
            isVerified = true,
            metadata = ContentSourceMetadata.VERIFIED_MSBTE.copy(
                sourceName = "MSBTE Winter 2023 Examination Board Archive",
                sourceDate = "December 2023"
            ),
            topicDistribution = mapOf(
                "Simple Stresses & Strains" to 16,
                "SFD & BMD" to 18,
                "Bending Stresses" to 16,
                "Torsion of Shafts" to 14,
                "Deflection of Beams" to 6
            ),
            questions = listOf(
                PyqQuestionSection(
                    sectionNumber = 1,
                    instruction = "Attempt any FIVE of the following (5 × 2 = 10 Marks):",
                    marksPerSubQuestion = 2,
                    detailedQuestions = listOf(
                        PyqQuestionItem(
                            id = "q1_a",
                            questionText = "Define Modulus of Elasticity and state its standard SI unit.",
                            marks = 2,
                            repetitionTag = "Asked 4x in last 5 years",
                            topic = "Simple Stresses & Strains",
                            modelAnswer = "Modulus of Elasticity (Young's Modulus, E) is defined as the ratio of tensile or compressive stress (σ) to the corresponding longitudinal strain (ε) within the elastic limit of the material.\nFormula: E = σ / ε.\nSI Unit: N/m² (Pascal) or N/mm² (MPa).",
                            markingScheme = "Definition: 1 Mark | Formula & SI Unit: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "q1_b",
                            questionText = "State the relationship between Young's Modulus (E), Modulus of Rigidity (G), and Bulk Modulus (K).",
                            marks = 2,
                            repetitionTag = "Asked 3x in last 5 years",
                            topic = "Simple Stresses & Strains",
                            modelAnswer = "The standard relationships are:\n1. E = 2G(1 + μ)\n2. E = 3K(1 - 2μ)\n3. E = (9KG) / (3K + G)\nwhere μ is Poisson's Ratio.",
                            markingScheme = "Any two equations: 2 Marks"
                        ),
                        PyqQuestionItem(
                            id = "q1_c",
                            questionText = "Define Neutral Axis and Section Modulus of a beam cross-section.",
                            marks = 2,
                            repetitionTag = "Repeated Winter 2022 & 2023",
                            topic = "Bending Stresses",
                            modelAnswer = "Neutral Axis: The longitudinal layer of fibers in a beam that undergoes zero tension and zero compression during bending.\nSection Modulus (Z): The ratio of moment of inertia (I) about the neutral axis to the distance (y_max) of the outermost fiber from the neutral axis. Z = I / y_max.",
                            markingScheme = "Neutral axis: 1 Mark | Section modulus: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "q1_d",
                            questionText = "What is Point of Contraflexure? State its engineering significance.",
                            marks = 2,
                            repetitionTag = "Asked 5x in last 5 years",
                            topic = "SFD & BMD",
                            modelAnswer = "Point of Contraflexure (or point of inflection) is the point along the length of a beam where the bending moment changes sign (crosses zero from sagging to hogging or vice versa).\nSignificance: Bending stress is zero at this cross section, making it ideal for beam joints and splices.",
                            markingScheme = "Definition: 1 Mark | Significance: 1 Mark"
                        )
                    )
                ),
                PyqQuestionSection(
                    sectionNumber = 2,
                    instruction = "Attempt any THREE of the following (3 × 4 = 12 Marks):",
                    marksPerSubQuestion = 4,
                    detailedQuestions = listOf(
                        PyqQuestionItem(
                            id = "q2_a",
                            questionText = "A steel bar 25 mm diameter and 1.5 m long is subjected to an axial pull of 50 kN. If E = 200 GPa, calculate total elongation and longitudinal strain.",
                            marks = 4,
                            repetitionTag = "Standard Numerical 4M",
                            topic = "Simple Stresses & Strains",
                            modelAnswer = "Given: d = 25 mm, L = 1500 mm, P = 50,000 N, E = 200,000 N/mm².\nArea A = (π/4) × 25² = 490.87 mm².\nStress σ = P / A = 50,000 / 490.87 = 101.86 MPa.\nElongation ΔL = (P·L)/(A·E) = (50,000 × 1500) / (490.87 × 200,000) = 0.764 mm.\nStrain ε = ΔL / L = 0.764 / 1500 = 0.000509.",
                            markingScheme = "Area & Stress: 1 Mark | Elongation formula & substitution: 2 Marks | Final answer with unit: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "q2_b",
                            questionText = "Draw Shear Force and Bending Moment diagrams for a cantilever beam of length 3 m carrying a UDL of 10 kN/m over its entire span.",
                            marks = 4,
                            repetitionTag = "Asked 3x in last 4 years",
                            topic = "SFD & BMD",
                            modelAnswer = "Cantilever of span L = 3 m, w = 10 kN/m.\nAt free end B: SF = 0, BM = 0.\nAt fixed end A: Maximum SF = w·L = 10 × 3 = +30 kN (linear triangular SFD).\nMaximum BM at fixed support = -(w·L²)/2 = -(10 × 3²)/2 = -45 kN·m (parabolic curve hogging).\nDraw SFD: triangle with 30 kN at support.\nDraw BMD: second-degree parabola from 0 at free end to -45 kN·m at support.",
                            markingScheme = "Calculations: 2 Marks | SFD drawing: 1 Mark | BMD drawing: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "q2_c",
                            questionText = "Derive the flexural pure bending equation: M / I = σ / y = E / R stating standard assumptions.",
                            marks = 4,
                            repetitionTag = "Theory Derivation 4M",
                            topic = "Bending Stresses",
                            modelAnswer = "Assumptions: Material is homogeneous and isotropic; Hooke's law is obeyed; Transverse sections remain plane before and after bending; Beam is initially straight.\nConsider layer at distance y from NA with strain ε = y / R.\nBy Hooke's law: σ = E·ε = E·(y / R) => σ / y = E / R.\nTaking moments of resisting forces: M = Σ(σ·dA·y) = (E / R)·Σ(y²·dA) = (E / R)·I => M / I = E / R.\nHence: M / I = σ / y = E / R.",
                            markingScheme = "Assumptions: 1 Mark | Strain derivation: 1 Mark | Moment derivation: 2 Marks"
                        )
                    )
                ),
                PyqQuestionSection(
                    sectionNumber = 3,
                    instruction = "Attempt any THREE of the following (3 × 4 = 12 Marks):",
                    marksPerSubQuestion = 4,
                    detailedQuestions = listOf(
                        PyqQuestionItem(
                            id = "q3_a",
                            questionText = "A solid steel shaft of 60 mm diameter transmits 45 kW power at 200 RPM. Calculate the maximum shear stress induced in the shaft.",
                            marks = 4,
                            repetitionTag = "Numerical 4M",
                            topic = "Torsion of Shafts",
                            modelAnswer = "Given: D = 60 mm, P = 45 kW = 45,000 W, N = 200 RPM.\nTorque T = (P × 60) / (2 × π × N) = (45,000 × 60) / (2 × π × 200) = 2148.59 N·m = 2.1486 × 10⁶ N·mm.\nPolar Modulus Z_p = (π × D³) / 16 = (π × 60³) / 16 = 42,411.5 mm³.\nMax Shear Stress τ = T / Z_p = (2.1486 × 10⁶) / 42,411.5 = 50.66 MPa.",
                            markingScheme = "Torque calculation: 2 Marks | Polar modulus: 1 Mark | Max shear stress: 1 Mark"
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_som_model_01",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            courseCode = "22306",
            year = "2024",
            examType = "Summer",
            isVerified = false,
            metadata = ContentSourceMetadata.SAMPLE_PRACTICE.copy(
                sourceName = "MechMate MSBTE Expert Model Practice Paper",
                sourceDate = "April 2024",
                notes = "Sample practice paper drafted by senior diploma faculty to simulate 2024 Summer exam pattern."
            ),
            topicDistribution = mapOf(
                "Simple Stresses" to 14,
                "SFD & BMD" to 18,
                "Bending Stresses" to 16,
                "Torsion" to 14,
                "Thin Cylinders" to 8
            ),
            questions = listOf(
                PyqQuestionSection(
                    sectionNumber = 1,
                    instruction = "Attempt any FIVE of the following (5 × 2 = 10 Marks):",
                    marksPerSubQuestion = 2,
                    detailedQuestions = listOf(
                        PyqQuestionItem(
                            id = "mq1_a",
                            questionText = "Define Poisson's Ratio and write its typical range for structural steel.",
                            marks = 2,
                            repetitionTag = "Model Exam Practice",
                            topic = "Simple Stresses",
                            modelAnswer = "Poisson's ratio is the ratio of lateral strain to longitudinal strain within elastic limit. μ = lateral strain / longitudinal strain. For structural steel, μ ranges between 0.25 and 0.33.",
                            markingScheme = "Definition: 1 Mark | Range for steel: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "mq1_b",
                            questionText = "State the difference between sagging and hogging bending moments with sign convention.",
                            marks = 2,
                            repetitionTag = "Model Exam Practice",
                            topic = "SFD & BMD",
                            modelAnswer = "Sagging BM: Convexity downward (tension at bottom, compression at top); considered POSITIVE (+).\nHogging BM: Convexity upward (tension at top, compression at bottom); considered NEGATIVE (-).",
                            markingScheme = "Sagging: 1 Mark | Hogging: 1 Mark"
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_te_s24",
            semester = 3,
            subjectName = "Thermal Engineering",
            courseCode = "22337",
            year = "2024",
            examType = "Summer",
            isVerified = true,
            metadata = ContentSourceMetadata.VERIFIED_MSBTE.copy(
                sourceName = "MSBTE Summer 2024 Board Archive",
                sourceDate = "June 2024"
            ),
            topicDistribution = mapOf(
                "First Law & Basics" to 14,
                "Second Law & Cycles" to 18,
                "Steam Properties" to 16,
                "Boilers & Turbines" to 14,
                "Heat Transfer" to 8
            ),
            questions = listOf(
                PyqQuestionSection(
                    sectionNumber = 1,
                    instruction = "Attempt any FIVE of the following (5 × 2 = 10 Marks):",
                    marksPerSubQuestion = 2,
                    detailedQuestions = listOf(
                        PyqQuestionItem(
                            id = "te_q1_a",
                            questionText = "State the Kelvin-Planck and Clausius statements of Second Law of Thermodynamics.",
                            marks = 2,
                            repetitionTag = "Asked 4x in last 5 years",
                            topic = "Second Law & Cycles",
                            modelAnswer = "Kelvin-Planck: It is impossible for any device operating on a cycle to receive heat from a single thermal reservoir and produce a net amount of work.\nClausius: It is impossible to construct a device operating in a cycle that produces no effect other than the transfer of heat from a lower-temperature body to a higher-temperature body.",
                            markingScheme = "Kelvin-Planck: 1 Mark | Clausius: 1 Mark"
                        ),
                        PyqQuestionItem(
                            id = "te_q1_b",
                            questionText = "Define dryness fraction of steam and write its symbol.",
                            marks = 2,
                            repetitionTag = "Asked 3x in last 4 years",
                            topic = "Steam Properties",
                            modelAnswer = "Dryness fraction (x) is the ratio of mass of dry saturated steam (m_g) to the total mass of wet steam (m_g + m_f). x = m_g / (m_g + m_f). For saturated dry steam, x = 1.",
                            markingScheme = "Definition & Formula: 2 Marks"
                        )
                    )
                )
            )
        )
    )
}
