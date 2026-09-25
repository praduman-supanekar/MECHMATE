package com.example.data.content

data class EngineeringFormula(
    val id: String,
    val category: String,
    val title: String,
    val formulaDisplay: String,
    val variables: List<VariableItem>,
    val meaning: String,
    val example: String,
    val subjectHint: String
)

data class VariableItem(
    val symbol: String,
    val name: String,
    val unit: String
)

object FormulaBankData {

    val categories: List<String> = listOf(
        "All",
        "Engineering Mechanics",
        "Strength of Materials",
        "Thermodynamics",
        "Fluid Mechanics",
        "Manufacturing",
        "Theory of Machines",
        "Metrology",
        "Machine Design",
        "Heat Transfer",
        "Automobile Engineering"
    )

    val formulas: List<EngineeringFormula> = listOf(
        // 1. Engineering Mechanics
        EngineeringFormula(
            id = "em_01",
            category = "Engineering Mechanics",
            title = "Newton's Second Law of Motion",
            formulaDisplay = "F = m · a",
            variables = listOf(
                VariableItem("F", "Net Force", "Newton (N)"),
                VariableItem("m", "Mass of the body", "Kilogram (kg)"),
                VariableItem("a", "Linear acceleration", "m/s²")
            ),
            meaning = "The net external force acting on a body equals the product of its mass and acceleration in the direction of the force.",
            example = "A 1200 kg vehicle accelerates from rest at 2.5 m/s². Required traction force: F = 1200 × 2.5 = 3000 N = 3 kN.",
            subjectHint = "Applied Mechanics (Sem 2)"
        ),
        EngineeringFormula(
            id = "em_02",
            category = "Engineering Mechanics",
            title = "Moment of a Force",
            formulaDisplay = "M = F · d",
            variables = listOf(
                VariableItem("M", "Moment of force", "Newton-meter (N·m)"),
                VariableItem("F", "Applied force", "Newton (N)"),
                VariableItem("d", "Perpendicular lever arm distance", "meter (m)")
            ),
            meaning = "Measure of the turning or rotational tendency of a force about a specified pivot or moment center.",
            example = "A mechanic applies a perpendicular force of 150 N at the end of a 0.35 m long torque wrench. Moment M = 150 × 0.35 = 52.5 N·m.",
            subjectHint = "Applied Mechanics (Sem 2)"
        ),
        EngineeringFormula(
            id = "em_03",
            category = "Engineering Mechanics",
            title = "Resultant of Two Concurrent Forces",
            formulaDisplay = "R = √(F₁² + F₂² + 2·F₁·F₂·cos θ)",
            variables = listOf(
                VariableItem("R", "Resultant magnitude", "Newton (N)"),
                VariableItem("F₁", "First coplanar force", "Newton (N)"),
                VariableItem("F₂", "Second coplanar force", "Newton (N)"),
                VariableItem("θ", "Angle between forces", "degrees (°)")
            ),
            meaning = "Parallelogram law of forces: Combines two forces acting simultaneously at a single point into one equivalent resultant vector.",
            example = "Two cables pull on an eyebolt with F₁ = 300 N, F₂ = 500 N at an angle θ = 60°. R = √(300² + 500² + 2×300×500×0.5) = 700 N.",
            subjectHint = "Applied Mechanics (Sem 2)"
        ),
        EngineeringFormula(
            id = "em_04",
            category = "Engineering Mechanics",
            title = "Limiting Friction Force",
            formulaDisplay = "F_f = μ · N",
            variables = listOf(
                VariableItem("F_f", "Limiting friction force", "Newton (N)"),
                VariableItem("μ", "Coefficient of static friction", "dimensionless"),
                VariableItem("N", "Normal contact reaction force", "Newton (N)")
            ),
            meaning = "Maximum tangential resistance force developed at the interface of two contacting surfaces just before relative sliding begins.",
            example = "A 500 N crate sits on a steel surface with μ = 0.3. Friction force resisting motion: F_f = 0.3 × 500 = 150 N.",
            subjectHint = "Applied Mechanics (Sem 2)"
        ),

        // 2. Strength of Materials
        EngineeringFormula(
            id = "som_01",
            category = "Strength of Materials",
            title = "Direct Tensile / Compressive Stress",
            formulaDisplay = "σ = P / A",
            variables = listOf(
                VariableItem("σ", "Normal Stress", "MPa (N/mm²)"),
                VariableItem("P", "Axial Load applied", "Newton (N)"),
                VariableItem("A", "Cross-sectional area", "mm²")
            ),
            meaning = "The internal resisting force per unit perpendicular cross-sectional area developed when an axial pull or push is applied.",
            example = "A round tie-rod with A = 200 mm² carries a 30 kN axial pull. σ = 30000 / 200 = 150 MPa.",
            subjectHint = "Strength of Materials (Sem 3)"
        ),
        EngineeringFormula(
            id = "som_02",
            category = "Strength of Materials",
            title = "Axial Elongation of a Uniform Bar",
            formulaDisplay = "ΔL = (P · L) / (A · E)",
            variables = listOf(
                VariableItem("ΔL", "Change in length / Elongation", "mm"),
                VariableItem("P", "Axial tensile load", "N"),
                VariableItem("L", "Original length of the bar", "mm"),
                VariableItem("A", "Cross-sectional area", "mm²"),
                VariableItem("E", "Modulus of Elasticity (Young's)", "N/mm² (MPa)")
            ),
            meaning = "Derived from Hooke's Law (σ = E · ε), it gives the total elastic extension of a uniform prismatic member under axial tension.",
            example = "A steel rod (L=1500 mm, A=100 mm², E=200,000 MPa) under 10 kN load: ΔL = (10000 × 1500) / (100 × 200000) = 0.75 mm.",
            subjectHint = "Strength of Materials (Sem 3)"
        ),
        EngineeringFormula(
            id = "som_03",
            category = "Strength of Materials",
            title = "Pure Bending Equation (Flexure)",
            formulaDisplay = "M / I = σ_b / y = E / R",
            variables = listOf(
                VariableItem("M", "Bending moment", "N·mm"),
                VariableItem("I", "Moment of inertia about Neutral Axis", "mm⁴"),
                VariableItem("σ_b", "Bending stress at fiber distance y", "N/mm²"),
                VariableItem("y", "Distance from neutral axis", "mm"),
                VariableItem("E", "Young's Modulus", "N/mm²"),
                VariableItem("R", "Radius of beam curvature", "mm")
            ),
            meaning = "Fundamental flexural relationship for beams subjected to transverse loads causing bending deformation without axial force.",
            example = "Max bending stress occurs at y_max: σ_max = M / Z, where Z = I / y_max is the section modulus.",
            subjectHint = "Strength of Materials (Sem 3)"
        ),
        EngineeringFormula(
            id = "som_04",
            category = "Strength of Materials",
            title = "Torsion Equation for Circular Shafts",
            formulaDisplay = "T / J = τ / r = (G · θ) / L",
            variables = listOf(
                VariableItem("T", "Applied twisting moment (Torque)", "N·mm"),
                VariableItem("J", "Polar moment of inertia (π D⁴ / 32)", "mm⁴"),
                VariableItem("τ", "Torsional shear stress at radius r", "N/mm²"),
                VariableItem("r", "Radial distance from shaft center", "mm"),
                VariableItem("G", "Modulus of Rigidity / Shear Modulus", "N/mm²"),
                VariableItem("θ", "Angle of twist", "radians"),
                VariableItem("L", "Length of the shaft", "mm")
            ),
            meaning = "Determines shear stress and angular deformation in circular drive shafts transmitting rotational power.",
            example = "For a 50 mm solid shaft transmitting 1.5 kN·m: J = π(50⁴)/32 = 613,592 mm⁴. τ_max = (1.5×10⁶ × 25) / 613592 = 61.12 N/mm².",
            subjectHint = "Strength of Materials (Sem 3)"
        ),

        // 3. Thermodynamics
        EngineeringFormula(
            id = "th_01",
            category = "Thermodynamics",
            title = "Thermal Efficiency of Heat Engine",
            formulaDisplay = "η_th = (W_net / Q_in) = 1 - (Q_out / Q_in)",
            variables = listOf(
                VariableItem("η_th", "Thermal efficiency", "dimensionless (or %)"),
                VariableItem("W_net", "Net mechanical work produced", "kJ"),
                VariableItem("Q_in", "Total heat supplied from high temp reservoir", "kJ"),
                VariableItem("Q_out", "Heat rejected to low temp sink", "kJ")
            ),
            meaning = "The fraction of heat energy supplied to a thermodynamic engine that is successfully transformed into useful mechanical work.",
            example = "A boiler delivers 500 kJ of heat to an engine which rejects 320 kJ to cooling water. η_th = (500 - 320) / 500 = 0.36 = 36%.",
            subjectHint = "Thermal Engineering (Sem 3)"
        ),
        EngineeringFormula(
            id = "th_02",
            category = "Thermodynamics",
            title = "Carnot Maximum Efficiency",
            formulaDisplay = "η_carnot = 1 - (T_L / T_H)",
            variables = listOf(
                VariableItem("η_carnot", "Maximum ideal efficiency", "dimensionless"),
                VariableItem("T_L", "Absolute temperature of cold reservoir (sink)", "Kelvin (K)"),
                VariableItem("T_H", "Absolute temperature of hot source", "Kelvin (K)")
            ),
            meaning = "Theoretical upper limit on the efficiency that any heat engine can achieve operating between two constant thermal reservoirs.",
            example = "Operating between T_H = 600°C (873 K) and T_L = 30°C (303 K): η_max = 1 - (303 / 873) = 1 - 0.347 = 0.653 = 65.3%.",
            subjectHint = "Thermal Engineering (Sem 3)"
        ),
        EngineeringFormula(
            id = "th_03",
            category = "Thermodynamics",
            title = "Ideal Gas Characteristic Equation",
            formulaDisplay = "P · V = m · R · T",
            variables = listOf(
                VariableItem("P", "Absolute pressure", "Pa or N/m²"),
                VariableItem("V", "Gas volume", "m³"),
                VariableItem("m", "Mass of the gas", "kg"),
                VariableItem("R", "Characteristic gas constant (287 J/kg·K for air)", "J/(kg·K)"),
                VariableItem("T", "Absolute temperature", "Kelvin (K)")
            ),
            meaning = "Equation of state for ideal gases relating thermodynamic state variables at equilibrium.",
            example = "2 kg of air at 300 K under 200 kPa pressure: V = (2 × 287 × 300) / 200,000 = 0.861 m³.",
            subjectHint = "Thermal Engineering (Sem 3)"
        ),

        // 4. Fluid Mechanics
        EngineeringFormula(
            id = "fm_01",
            category = "Fluid Mechanics",
            title = "Hydrostatic Pressure Equation",
            formulaDisplay = "P = ρ · g · h",
            variables = listOf(
                VariableItem("P", "Hydrostatic fluid pressure", "Pascal (N/m²)"),
                VariableItem("ρ", "Density of fluid (1000 kg/m³ for water)", "kg/m³"),
                VariableItem("g", "Gravitational acceleration (9.81 m/s²)", "m/s²"),
                VariableItem("h", "Depth below free liquid surface", "meter (m)")
            ),
            meaning = "The pressure exerted by a static column of homogeneous liquid due to the weight of fluid above that point.",
            example = "At a water reservoir depth of 15 m: P = 1000 × 9.81 × 15 = 147,150 Pa = 147.15 kPa = 1.47 bar.",
            subjectHint = "Fluid Mechanics & Machinery (Sem 3)"
        ),
        EngineeringFormula(
            id = "fm_02",
            category = "Fluid Mechanics",
            title = "Reynolds Number (Flow Regime)",
            formulaDisplay = "Re = (ρ · v · D) / μ = (v · D) / ν",
            variables = listOf(
                VariableItem("Re", "Reynolds number", "dimensionless"),
                VariableItem("ρ", "Fluid density", "kg/m³"),
                VariableItem("v", "Mean flow velocity", "m/s"),
                VariableItem("D", "Internal pipe diameter", "meter (m)"),
                VariableItem("μ", "Dynamic viscosity", "Pa·s or N·s/m²"),
                VariableItem("ν", "Kinematic viscosity (μ/ρ)", "m²/s")
            ),
            meaning = "Ratio of inertial forces to viscous forces. In internal pipe flow: Re < 2000 is Laminar, Re > 4000 is Turbulent.",
            example = "Water (ν = 1×10⁻⁶ m²/s) flowing at 2 m/s in a 0.05 m pipe: Re = (2 × 0.05) / 10⁻⁶ = 100,000 (Turbulent flow).",
            subjectHint = "Fluid Mechanics & Machinery (Sem 3)"
        ),
        EngineeringFormula(
            id = "fm_03",
            category = "Fluid Mechanics",
            title = "Torricelli's Free Discharge Velocity",
            formulaDisplay = "v = √(2 · g · h)",
            variables = listOf(
                VariableItem("v", "Theoretical efflux jet velocity", "m/s"),
                VariableItem("g", "Acceleration due to gravity (9.81)", "m/s²"),
                VariableItem("h", "Fluid head above orifice center", "m")
            ),
            meaning = "The theoretical speed of liquid leaking out of an orifice at depth h, identical to free-fall speed from the same height.",
            example = "Orifice at 5 m water depth: v = √(2 × 9.81 × 5) = √98.1 = 9.90 m/s.",
            subjectHint = "Fluid Mechanics & Machinery (Sem 3)"
        ),

        // 5. Manufacturing
        EngineeringFormula(
            id = "mfg_01",
            category = "Manufacturing",
            title = "Cutting Speed in Turning / Milling",
            formulaDisplay = "V_c = (π · D · N) / 1000",
            variables = listOf(
                VariableItem("V_c", "Cutting speed", "meters/minute (m/min)"),
                VariableItem("D", "Workpiece or cutter diameter", "millimeter (mm)"),
                VariableItem("N", "Spindle rotational speed", "RPM (rev/min)")
            ),
            meaning = "The tangential surface velocity of the rotating component relative to the cutting edge.",
            example = "Turning a 60 mm diameter steel bar at 450 RPM: V_c = (π × 60 × 450) / 1000 = 84.82 m/min.",
            subjectHint = "Manufacturing Processes (Sem 3)"
        ),
        EngineeringFormula(
            id = "mfg_02",
            category = "Manufacturing",
            title = "Machining Time for Lathe Turning",
            formulaDisplay = "T_m = L / (f · N)",
            variables = listOf(
                VariableItem("T_m", "Machining time", "minutes"),
                VariableItem("L", "Total length of cut + approach + overtravel", "mm"),
                VariableItem("f", "Feed rate per revolution", "mm/rev"),
                VariableItem("N", "Spindle speed", "RPM")
            ),
            meaning = "Calculates total operational cutting duration for a single longitudinal turning pass.",
            example = "Length L = 180 mm, feed f = 0.25 mm/rev, N = 300 RPM: T_m = 180 / (0.25 × 300) = 180 / 75 = 2.4 minutes.",
            subjectHint = "Manufacturing Processes (Sem 3)"
        ),
        EngineeringFormula(
            id = "mfg_03",
            category = "Manufacturing",
            title = "Material Removal Rate (MRR)",
            formulaDisplay = "MRR = 1000 · V_c · f · d",
            variables = listOf(
                VariableItem("MRR", "Material Removal Rate", "mm³/min"),
                VariableItem("V_c", "Cutting speed", "m/min"),
                VariableItem("f", "Feed rate", "mm/rev"),
                VariableItem("d", "Radial depth of cut", "mm")
            ),
            meaning = "Volume of metal chips removed per minute during turning or shaping.",
            example = "V_c = 100 m/min, feed = 0.3 mm/rev, depth d = 2 mm: MRR = 1000 × 100 × 0.3 × 2 = 60,000 mm³/min = 60 cm³/min.",
            subjectHint = "Manufacturing Processes (Sem 3)"
        ),

        // 6. Theory of Machines
        EngineeringFormula(
            id = "tom_01",
            category = "Theory of Machines",
            title = "Ratio of Driving Tensions in Flat Belts",
            formulaDisplay = "T₁ / T₂ = e^(μ · θ)",
            variables = listOf(
                VariableItem("T₁", "Tension in tight side of belt", "Newton (N)"),
                VariableItem("T₂", "Tension in slack side of belt", "Newton (N)"),
                VariableItem("μ", "Coefficient of friction between belt & pulley", "dimensionless"),
                VariableItem("θ", "Angle of lap / wrap on smaller pulley", "radians")
            ),
            meaning = "Defines the limiting ratio between tight and slack side tensions before belt slip occurs over the pulley arc.",
            example = "If μ = 0.3 and wrap angle θ = 165° = 2.88 radians: T₁/T₂ = e^(0.3 × 2.88) = e^0.864 = 2.37.",
            subjectHint = "Theory of Machines (Sem 4)"
        ),
        EngineeringFormula(
            id = "tom_02",
            category = "Theory of Machines",
            title = "Power Transmitted by a Belt Drive",
            formulaDisplay = "P = (T₁ - T₂) · v / 1000",
            variables = listOf(
                VariableItem("P", "Transmitted Power", "Kilowatts (kW)"),
                VariableItem("T₁", "Tight side tension", "N"),
                VariableItem("T₂", "Slack side tension", "N"),
                VariableItem("v", "Linear belt velocity (π D N / 60)", "m/s")
            ),
            meaning = "The mechanical power transmitted through a belt drive as a function of net effective tension difference and linear speed.",
            example = "T₁ = 1800 N, T₂ = 600 N, belt speed v = 15 m/s: P = (1800 - 600) × 15 / 1000 = 1200 × 15 / 1000 = 18 kW.",
            subjectHint = "Theory of Machines (Sem 4)"
        ),

        // 7. Metrology
        EngineeringFormula(
            id = "met_01",
            category = "Metrology",
            title = "Least Count of Vernier Caliper",
            formulaDisplay = "LC = 1 MSD - 1 VSD = (Value of 1 MSD) / N",
            variables = listOf(
                VariableItem("LC", "Least Count (precision)", "mm"),
                VariableItem("MSD", "Main Scale Division value", "mm"),
                VariableItem("VSD", "Vernier Scale Division value", "mm"),
                VariableItem("N", "Total divisions on vernier scale", "integer")
            ),
            meaning = "The smallest measurement increment detectable reliably by a vernier instrument.",
            example = "If 1 MSD = 1 mm and the vernier scale contains 50 divisions: LC = 1 mm / 50 = 0.02 mm.",
            subjectHint = "Metrology & Quality Control (Sem 5)"
        ),

        // 8. Machine Design
        EngineeringFormula(
            id = "md_01",
            category = "Machine Design",
            title = "Factor of Safety (FOS)",
            formulaDisplay = "FOS = σ_yield / σ_allowable",
            variables = listOf(
                VariableItem("FOS", "Factor of safety", "ratio (> 1.0)"),
                VariableItem("σ_yield", "Yield strength of ductile material", "MPa"),
                VariableItem("σ_allowable", "Permissible working stress in design", "MPa")
            ),
            meaning = "Design margin ensuring that working loads do not exceed elastic limits under shock, fatigue, or material defects.",
            example = "Mild steel has yield strength 250 MPa. With design FOS = 2.5: Allowable stress σ_all = 250 / 2.5 = 100 MPa.",
            subjectHint = "Elements of Machine Design (Sem 5)"
        ),

        // 9. Heat Transfer
        EngineeringFormula(
            id = "ht_01",
            category = "Heat Transfer",
            title = "Fourier's Law of Thermal Conduction",
            formulaDisplay = "Q = -k · A · (dT / dx)",
            variables = listOf(
                VariableItem("Q", "Rate of heat conduction", "Watts (W or J/s)"),
                VariableItem("k", "Thermal conductivity of material", "W/(m·K)"),
                VariableItem("A", "Surface area normal to heat flow", "m²"),
                VariableItem("dT/dx", "Temperature gradient in flow direction", "K/m or °C/m")
            ),
            meaning = "Rate of conductive heat transfer is proportional to the negative temperature gradient and the cross-sectional area through which heat flows.",
            example = "A 0.1 m thick brick wall (k = 0.8 W/m·K, A = 10 m²) has surface temps 35°C and 20°C: Q = 0.8 × 10 × (15 / 0.1) = 1200 W = 1.2 kW.",
            subjectHint = "Power Engineering / Thermal (Sem 5)"
        ),

        // 10. Automobile Engineering
        EngineeringFormula(
            id = "auto_01",
            category = "Automobile Engineering",
            title = "Vehicle Engine Torque to Power Relationship",
            formulaDisplay = "P = (2 · π · N · T) / 60,000",
            variables = listOf(
                VariableItem("P", "Engine Power output", "Kilowatts (kW)"),
                VariableItem("N", "Crankshaft rotational speed", "RPM"),
                VariableItem("T", "Flywheel brake torque", "Newton-meter (N·m)")
            ),
            meaning = "Relates brake torque produced by the combustion expansion stroke to the gross mechanical kilowatt rating at specified RPM.",
            example = "An engine generates 180 N·m of torque at 4000 RPM: P = (2 × π × 4000 × 180) / 60000 = 75.4 kW ≈ 101 HP.",
            subjectHint = "Automobile Engineering (Sem 6)"
        )
    )
}
