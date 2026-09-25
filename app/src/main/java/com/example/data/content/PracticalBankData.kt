package com.example.data.content

import com.example.data.model.ContentSourceMetadata

data class PracticalExperiment(
    val id: String,
    val subjectName: String,
    val semester: Int,
    val labName: String,
    val experimentNumber: Int,
    val aim: String,
    val apparatus: List<String>,
    val theory: String,
    val diagramDescription: String = "",
    val procedure: List<String>,
    val observationColumns: List<String>,
    val observationNotes: String,
    val sampleReadings: List<Map<String, String>> = emptyList(),
    val calculationFormulas: List<String>,
    val resultTemplate: String,
    val precautions: List<String>,
    val vivaQuestions: List<String>,
    val metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
)

object PracticalBankData {

    val practicals: List<PracticalExperiment> = listOf(
        PracticalExperiment(
            id = "prac_som_utm",
            subjectName = "Strength of Materials (SOM)",
            semester = 3,
            labName = "Material Testing Lab",
            experimentNumber = 1,
            aim = "To conduct Tensile Test on a standard Mild Steel specimen using Universal Testing Machine (UTM) and determine Yield Stress, Ultimate Tensile Strength, Percentage Elongation and Young's Modulus.",
            apparatus = listOf(
                "Universal Testing Machine (UTM) with hydraulic loading unit and digital indicator",
                "Vernier Caliper (LC = 0.02 mm)",
                "Steel rule / Scale",
                "Extensometer (gauge length 50 mm)",
                "Standard Mild Steel specimen (gauge diameter ~ 12.5 mm)"
            ),
            theory = "When a ductile material like mild steel is subjected to increasing axial tensile load, it passes through elastic limit, yield point, plastic strain hardening, ultimate stress point, and finally undergoes localized necking followed by cup-and-cone fracture at 45° shear plane.",
            procedure = listOf(
                "Measure original gauge length (L₀) and initial specimen diameter (d₀) at three locations using a vernier caliper; calculate initial area A₀ = (π/4)·d₀².",
                "Mount the specimen securely between top crosshead and middle crosshead serrated hydraulic wedge grips.",
                "Attach the mechanical or digital extensometer across the marked 50 mm gauge marks.",
                "Zero the load indicator on the digital UTM control panel.",
                "Apply hydraulic tensile load gradually and record load and corresponding elongation readings up to yield point.",
                "Remove extensometer at yield to prevent instrument shock damage.",
                "Continue increasing load until ultimate load is reached and note necking onset.",
                "Observe specimen fracture; record fracture load and maximum load.",
                "Remove broken pieces, fit fractured ends closely together, and measure final length (L_f) and neck diameter (d_f)."
            ),
            observationColumns = listOf(
                "Sr. No.",
                "Applied Load P (kN)",
                "Extensometer Reading / Elongation (mm)",
                "Calculated Stress σ = P / A₀ (N/mm²)",
                "Calculated Strain ε = ΔL / L₀"
            ),
            observationNotes = "Students should record raw experimental load readings directly from the UTM digital readout screen during their laboratory session. Never record fabricated numbers.",
            calculationFormulas = listOf(
                "Initial Area A₀ = (π · d₀²) / 4 mm²",
                "Yield Stress (σ_y) = Yield Load (P_y) / A₀ N/mm²",
                "Ultimate Tensile Strength (UTS) = Maximum Load (P_max) / A₀ N/mm²",
                "Percentage Elongation = [(L_f - L₀) / L₀] × 100%",
                "Percentage Reduction in Area = [(A₀ - A_f) / A₀] × 100%",
                "Young's Modulus E = Slope of linear Stress-Strain curve = Δσ / Δε in elastic zone"
            ),
            resultTemplate = "For the given Mild Steel specimen:\n1. Yield Strength = ___ N/mm²\n2. Ultimate Tensile Strength = ___ N/mm²\n3. Percentage Elongation = ___ %\n4. Modulus of Elasticity E = ___ × 10⁵ N/mm²",
            precautions = listOf(
                "Ensure specimen is gripped along true vertical axis to prevent bending moments.",
                "Detach sensitive extensometer strictly before yield point is crossed.",
                "Never stand directly in front of the UTM test section during fracture loading."
            ),
            vivaQuestions = listOf(
                "What is the difference between proportional limit and elastic limit?",
                "Why does necking occur specifically in ductile materials?",
                "What is 0.2% proof stress and when is it used?"
            )
        ),
        PracticalExperiment(
            id = "prac_som_impact",
            subjectName = "Strength of Materials (SOM)",
            semester = 3,
            labName = "Material Testing Lab",
            experimentNumber = 2,
            aim = "To determine the Impact Toughness of standard notched steel specimens using Izod and Charpy Impact Testing Machines.",
            apparatus = listOf(
                "Impact testing machine with pendulum striker and friction drag pointer",
                "Standard Charpy specimen (10 mm × 10 mm × 55 mm with 2 mm 45° V-notch)",
                "Standard Izod specimen (10 mm × 10 mm × 75 mm with 2 mm V-notch)",
                "Vernier caliper and notch profile depth gauge"
            ),
            theory = "Impact testing measures dynamic energy absorbed by a material under high-strain shock loading. It determines whether a metal exhibits ductile or brittle fracture behavior in the presence of stress-concentrating notch flaws.",
            procedure = listOf(
                "Inspect notch dimensions to ensure exact 45° angle and 2 mm depth.",
                "For Charpy: Support specimen as a simple beam horizontally on the anvil with notch facing away from the striking tup.",
                "For Izod: Clamp specimen vertically as a cantilever with notch facing towards the pendulum striker.",
                "Raise the pendulum hammer to initial latch position (Charpy = 300 J potential energy, Izod = 168 J).",
                "Set the friction indicator needle to zero energy absorbed position.",
                "Release pendulum safely; hammer swings down, fractures specimen, and swings upward.",
                "Engage pendulum brake to bring swinging mass to rest.",
                "Read energy absorbed directly from the calibrated graduated dial (Joules)."
            ),
            observationColumns = listOf(
                "Test Type",
                "Specimen Material",
                "Notch Angle & Depth",
                "Cross Section at Notch (mm²)",
                "Energy Absorbed (Joules)",
                "Impact Strength (J/mm²)"
            ),
            observationNotes = "Take three test specimens for each test and compute the average impact energy in Joules.",
            calculationFormulas = listOf(
                "Effective Area at Notch A_n = 10 mm × (10 - 2) mm = 80 mm²",
                "Impact Value (Toughness) = Energy absorbed (J) / Area A_n (mm²)"
            ),
            resultTemplate = "1. Energy absorbed in Charpy Test = ___ Joules\n2. Energy absorbed in Izod Test = ___ Joules\n3. Observed fracture appearance: (Fibrous ductile / Granular brittle)",
            precautions = listOf(
                "Ensure pendulum safety interlock latch is firmly engaged before placing specimen.",
                "Stand completely clear of pendulum swing zone before pulling the release trigger.",
                "Orient specimen notch strictly according to standard test setup."
            ),
            vivaQuestions = listOf(
                "What is the difference between Izod and Charpy test support geometry?",
                "What is Ductile-to-Brittle Transition Temperature (DBTT)?",
                "Why is a notch introduced in impact test specimens?"
            )
        ),
        PracticalExperiment(
            id = "prac_fmm_venturi",
            subjectName = "Fluid Mechanics & Machinery",
            semester = 3,
            labName = "Hydraulics & Fluid Machinery Lab",
            experimentNumber = 3,
            aim = "To determine the Coefficient of Discharge (Cd) of a Venturimeter and calibrate the flow meter against actual volumetric discharge.",
            apparatus = listOf(
                "Venturimeter test rig connected to water recirculation pump",
                "Differential U-tube mercury manometer",
                "Collecting tank with piezometer scale",
                "Stopwatch",
                "Flow control regulating valve"
            ),
            theory = "A venturimeter is a variable head flowmeter consisting of converging cone, throat, and diverging cone. By continuity and Bernoulli equations, the pressure differential between inlet pipe and throat relates directly to volumetric flow rate.",
            procedure = listOf(
                "Ensure water tank is filled and open flow control valve fully.",
                "Start centrifugal pump and open air release cocks on manometer to purge entrapped air bubbles.",
                "Adjust regulating valve to establish steady test flow rate.",
                "Record difference in mercury levels (h₁ - h₂) on differential manometer.",
                "Close drain valve of collecting tank; time the rise of water level by 10 cm using a stopwatch.",
                "Compute actual discharge Q_act = (A_tank × rise) / time.",
                "Repeat for 5 distinct flow rates by throttling control valve."
            ),
            observationColumns = listOf(
                "Flow Rate Setting",
                "Manometer Left h₁ (cm Hg)",
                "Manometer Right h₂ (cm Hg)",
                "Differential Head h_m (cm Hg)",
                "Equivalent Water Head h (m)",
                "Time for 10 cm rise (s)",
                "Actual Discharge Q_act (m³/s)",
                "Theoretical Discharge Q_th (m³/s)",
                "Coefficient Cd = Q_act / Q_th"
            ),
            observationNotes = "Mercury head must be converted to equivalent water head using: h = h_m · [(S_m / S_w) - 1], where S_m = 13.6 and S_w = 1.0.",
            calculationFormulas = listOf(
                "Effective Water Head h = (h_m / 100) × [(13.6 / 1.0) - 1] = (h_m / 100) × 12.6 m of water",
                "Inlet Area a₁ = π/4 · d₁² ; Throat Area a₂ = π/4 · d₂²",
                "Theoretical Discharge Q_th = [(a₁ · a₂) / √(a₁² - a₂²)] · √(2 · g · h)",
                "Actual Discharge Q_act = (A_tank · H_rise) / t",
                "Coefficient of Discharge Cd = Q_act / Q_th (typically 0.95 - 0.98)"
            ),
            resultTemplate = "The average Coefficient of Discharge (Cd) for the given Venturimeter is determined as: Cd = ___ (Standard range: 0.95 - 0.98).",
            precautions = listOf(
                "Purge all air completely from manometer limbs before recording readings.",
                "Keep eye level perpendicular to meniscus to avoid parallax error.",
                "Avoid sudden opening of valves to prevent mercury displacement into pipes."
            ),
            vivaQuestions = listOf(
                "Why is Cd for venturimeter significantly higher than orifice meter?",
                "What is the recommended angle for venturi diverging cone and why?",
                "Can a venturimeter be installed vertically?"
            )
        )
    )
}
