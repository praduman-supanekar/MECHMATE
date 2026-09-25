package com.example.data.content

data class McqQuestion(
    val id: String,
    val semester: Int,
    val subjectName: String,
    val topic: String,
    val difficulty: String, // Easy, Medium, Hard
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

object McqBankData {

    const val SAMPLE_NOTICE = "Sample / Demo Questions for Exam Practice — Replace with verified MSBTE question bank."

    val questions: List<McqQuestion> = listOf(
        // SOM - Easy
        McqQuestion(
            id = "mcq_som_01",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            topic = "Simple Stresses & Strains",
            difficulty = "Easy",
            question = "Hooke's Law states that within elastic limit, stress is directly proportional to:",
            options = listOf("Strain", "Area", "Deformation", "Modulus of Rigidity"),
            correctIndex = 0,
            explanation = "According to Hooke's Law, within the proportional/elastic limit of a material, normal stress is directly proportional to linear strain (σ ∝ ε => σ = E · ε)."
        ),
        McqQuestion(
            id = "mcq_som_02",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            topic = "Simple Stresses & Strains",
            difficulty = "Easy",
            question = "The unit of Modulus of Elasticity (Young's Modulus) in SI units is:",
            options = listOf("N/m", "N/mm² (MPa)", "N·m", "Dimensionless"),
            correctIndex = 1,
            explanation = "Since strain is a dimensionless ratio (ΔL / L), Young's Modulus E = σ / ε has the same units as stress: N/mm² (MPa) or Pascal (N/m²)."
        ),
        McqQuestion(
            id = "mcq_som_03",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            topic = "Bending Stresses",
            difficulty = "Medium",
            question = "In the flexure formula M/I = σ/y = E/R, the term 'I' represents:",
            options = listOf("Polar moment of inertia", "Moment of inertia about the neutral axis", "Radius of gyration", "Section modulus"),
            correctIndex = 1,
            explanation = "'I' represents the second moment of area (moment of inertia) of the cross-section taken about the neutral bending axis (centroidal axis)."
        ),
        McqQuestion(
            id = "mcq_som_04",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            topic = "Shear Force & Bending Moment",
            difficulty = "Medium",
            question = "At the point where the Shear Force diagram changes sign from positive to negative, the Bending Moment is:",
            options = listOf("Zero", "Minimum", "Maximum", "Infinite"),
            correctIndex = 2,
            explanation = "Since dM/dx = F (shear force), setting F = 0 yields the stationary point where bending moment reaches its local maximum or minimum value."
        ),
        McqQuestion(
            id = "mcq_som_05",
            semester = 3,
            subjectName = "Strength of Materials (SOM)",
            topic = "Torsion of Shafts",
            difficulty = "Hard",
            question = "For two shafts of the same material and same length, one solid and one hollow of same cross-sectional area, which shaft can transmit higher torque?",
            options = listOf("Solid shaft", "Hollow shaft", "Both transmit same torque", "Depends on shaft length"),
            correctIndex = 1,
            explanation = "A hollow shaft has its material distributed further from the rotational axis, yielding a higher polar section modulus (Z_p) for the same weight and cross-sectional area, allowing it to resist greater torque."
        ),

        // Thermal Engg - Easy & Medium
        McqQuestion(
            id = "mcq_te_01",
            semester = 3,
            subjectName = "Thermal Engineering",
            topic = "Thermodynamics Laws",
            difficulty = "Easy",
            question = "A system that can exchange both energy and mass across its boundary with the surroundings is called:",
            options = listOf("Closed system", "Open system", "Isolated system", "Adiabatic system"),
            correctIndex = 1,
            explanation = "An open system (control volume) allows both mass and heat/work transfer across its boundaries (e.g. steam turbine, compressor, nozzle)."
        ),
        McqQuestion(
            id = "mcq_te_02",
            semester = 3,
            subjectName = "Thermal Engineering",
            topic = "Air Standard Cycles",
            difficulty = "Medium",
            question = "The air standard efficiency of an Otto cycle depends directly on:",
            options = listOf("Pressure ratio", "Compression ratio", "Cut-off ratio", "Fuel calorific value"),
            correctIndex = 1,
            explanation = "For an ideal Otto cycle, η = 1 - [1 / r^(γ - 1)], where r is the compression ratio and γ is the adiabatic gas index (1.4 for air)."
        ),
        McqQuestion(
            id = "mcq_te_03",
            semester = 3,
            subjectName = "Thermal Engineering",
            topic = "Second Law",
            difficulty = "Medium",
            question = "The Carnot cycle consists of which four thermodynamic processes?",
            options = listOf(
                "Two isochoric and two isobaric processes",
                "Two isothermal and two isentropic (reversible adiabatic) processes",
                "Two constant volume and two constant pressure processes",
                "Four polytropic processes"
            ),
            correctIndex = 1,
            explanation = "Carnot cycle consists of: Isothermal expansion, Isentropic expansion, Isothermal compression, and Isentropic compression."
        ),

        // Fluid Mechanics
        McqQuestion(
            id = "mcq_fm_01",
            semester = 3,
            subjectName = "Fluid Mechanics & Machinery",
            topic = "Fluid Dynamics",
            difficulty = "Easy",
            question = "Bernoulli's theorem is based on the law of conservation of:",
            options = listOf("Mass", "Momentum", "Energy", "Angular momentum"),
            correctIndex = 2,
            explanation = "Bernoulli's equation expresses the conservation of mechanical energy per unit weight of an ideal, steady, incompressible fluid along a streamline."
        ),
        McqQuestion(
            id = "mcq_fm_02",
            semester = 3,
            subjectName = "Fluid Mechanics & Machinery",
            topic = "Fluid Flow",
            difficulty = "Medium",
            question = "In internal pipe flow, if Reynolds Number is less than 2000, the flow regime is considered:",
            options = listOf("Turbulent", "Laminar", "Transition", "Supercritical"),
            correctIndex = 1,
            explanation = "For pipe flow: Re < 2000 corresponds to laminar viscous flow; 2000 < Re < 4000 is transition; Re > 4000 is fully turbulent."
        ),

        // Manufacturing
        McqQuestion(
            id = "mcq_mp_01",
            semester = 3,
            subjectName = "Manufacturing Processes",
            topic = "Machining Operations",
            difficulty = "Easy",
            question = "The cutting speed in a lathe turning operation is expressed in units of:",
            options = listOf("RPM", "m/min", "mm/rev", "mm³/sec"),
            correctIndex = 1,
            explanation = "Cutting speed V_c is the linear surface speed of the rotating workpiece: V_c = (π · D · N) / 1000 in meters per minute (m/min)."
        ),
        McqQuestion(
            id = "mcq_mp_02",
            semester = 3,
            subjectName = "Manufacturing Processes",
            topic = "Casting",
            difficulty = "Medium",
            question = "The purpose of a 'Riser' in a sand casting mold is to:",
            options = listOf(
                "Deliver molten metal to the mold cavity",
                "Supply extra molten metal to compensate for liquid and solidification shrinkage",
                "Allow gases to escape from the sand",
                "Support internal cores"
            ),
            correctIndex = 1,
            explanation = "A riser serves as a molten metal reservoir that feeds liquid metal into the casting as it cools and solidifies to prevent internal shrinkage cavities."
        )
    )
}
