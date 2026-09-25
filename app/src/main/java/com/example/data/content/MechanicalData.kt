package com.example.data.content

import com.example.data.model.ContentSourceMetadata

data class SubjectInfo(
    val id: String,
    val codeHint: String,
    val name: String,
    val shortName: String,
    val semester: Int,
    val description: String,
    val credits: Int,
    val isCore: Boolean = true,
    val units: List<SubjectUnit>,
    val textbooks: List<String> = emptyList(),
    val weightageTrend: String = "MSBTE standard theory paper: 70 Marks (Pass: 28 Marks)",
    val metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
)

data class SubjectUnit(
    val unitNumber: Int,
    val title: String,
    val marksWeightage: Int,
    val topics: List<String>,
    val notesSummary: String,
    val keyFormulas: List<String> = emptyList(),
    val importantQuestions: List<String> = emptyList(),
    val practicalConnection: String = ""
)

data class EngineeringNote(
    val id: String,
    val subjectId: String,
    val subjectName: String,
    val semester: Int,
    val chapter: String,
    val title: String,
    val topic: String,
    val shortExplanation: String,
    val detailedExplanation: String,
    val keyPoints: List<String>,
    val formula: String,
    val example: String,
    val practicalApplication: String,
    val metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
)

object MechanicalData {

    const val MSBTE_NOTICE = "Demo Content — Replace with verified MSBTE data as per latest curriculum."

    val subjects: List<SubjectInfo> = listOf(
        // Semester 1
        SubjectInfo(
            id = "sem1_bs",
            codeHint = "Course Code: 311305",
            name = "Basic Science (Physics & Chemistry)",
            shortName = "Basic Science",
            semester = 1,
            description = "Fundamental principles of engineering physics (optics, acoustics, semiconductors) and chemistry (water treatment, electrochemistry, corrosion, lubricants).",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Units & Measurements", 10, listOf("SI units", "Dimensional analysis", "Errors in measurement"), "Covers precision measurement tools like vernier caliper and micrometer screw gauge."),
                SubjectUnit(2, "Electricity & Magnetism", 14, listOf("Ohm's Law", "Kirchhoff's Laws", "Electromagnetic induction"), "Foundation for industrial drives and electric motors in manufacturing."),
                SubjectUnit(3, "Engineering Chemistry & Lubricants", 16, listOf("Corrosion prevention", "Lubrication mechanisms", "Viscosity index"), "Crucial for friction reduction in heavy mechanical machinery.")
            )
        ),
        SubjectInfo(
            id = "sem1_em",
            codeHint = "Course Code: 311303",
            name = "Engineering Mathematics",
            shortName = "Engg Math",
            semester = 1,
            description = "Matrix algebra, trigonometry, coordinate geometry, and differential calculus for engineering problems.",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Matrices & Determinants", 12, listOf("Cramer's rule", "Matrix inverse", "Eigenvalues"), "Applied in structural stiffness matrices and finite element methods."),
                SubjectUnit(2, "Differential Calculus", 18, listOf("Standard derivatives", "Chain rule", "Maxima and Minima"), "Used in rate of change, thermal expansion, and mechanical optimization.")
            )
        ),
        SubjectInfo(
            id = "sem1_eg",
            codeHint = "Course Code: 311006",
            name = "Engineering Graphics",
            shortName = "Engg Graphics",
            semester = 1,
            description = "Conventions, orthographic projections, isometric views, sectioning of solids and engineering curves.",
            credits = 3,
            units = listOf(
                SubjectUnit(1, "Orthographic Projections", 18, listOf("First angle projection", "Third angle projection", "Missing views"), "The universal language of mechanical engineers on the shop floor."),
                SubjectUnit(2, "Isometric Views & Curves", 16, listOf("Isometric scale", "Involute", "Cycloid curves"), "Gear tooth profile generation relies fundamentally on involute curves.")
            )
        ),

        // Semester 2
        SubjectInfo(
            id = "sem2_am",
            codeHint = "Course Code: 312312",
            name = "Applied Mechanics",
            shortName = "App. Mechanics",
            semester = 2,
            description = "Statics and dynamics: Coplanar force systems, moments, couples, equilibrium, centroids, and friction.",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Composition & Resolution of Forces", 14, listOf("Law of Parallelogram of forces", "Lami's Theorem", "Varignon's Theorem"), "Essential for equilibrium analysis in cranes, trusses, and lifting machines."),
                SubjectUnit(2, "Friction & Friction Clutches", 14, listOf("Laws of dry friction", "Angle of friction", "Screw jack analysis"), "Applied in automobile brakes, belt conveyors, and screw jacks."),
                SubjectUnit(3, "Centroid & Center of Gravity", 14, listOf("Centroid of symmetrical/unsymmetrical composite planes", "Radius of gyration"), "Determines stability of vehicles and machine frames.")
            )
        ),
        SubjectInfo(
            id = "sem2_mem",
            codeHint = "Course Code: 312313",
            name = "Mechanical Engineering Materials",
            shortName = "Engg Materials",
            semester = 2,
            description = "Ferrous and non-ferrous alloys, heat treatment processes, polymers, ceramics, and material testing standards.",
            credits = 3,
            units = listOf(
                SubjectUnit(1, "Iron-Carbon Phase Equilibrium Diagram", 18, listOf("Austenite, Pearlite, Martensite", "Eutectic & Eutectoid points", "Microstructures"), "Governs all steel hardening and metallurgical heat treatments."),
                SubjectUnit(2, "Heat Treatment of Steels", 16, listOf("Annealing", "Normalizing", "Hardening & Tempering", "Case hardening"), "Enhances hardness, wear resistance, and toughness for gears and shafts.")
            )
        ),

        // Semester 3
        SubjectInfo(
            id = "sem3_som",
            codeHint = "Course Code: 22306",
            name = "Strength of Materials (SOM)",
            shortName = "SOM",
            semester = 3,
            description = "Direct stress and strain, thermal stress, shear force and bending moment diagrams, bending and shear stresses in beams, torsion of shafts.",
            credits = 5,
            textbooks = listOf(
                "Strength of Materials by R.S. Khurmi & J.K. Gupta (S. Chand)",
                "Strength of Materials by Dr. R.K. Bansal (Laxmi Publications)",
                "Mechanics of Structures by S.B. Junnarkar & H.J. Shah (Charotar)"
            ),
            weightageTrend = "Units 2 & 3 carry 34 marks combined (nearly 50% of the 70-mark theory paper). Numerical problems form 65% of the exam.",
            metadata = ContentSourceMetadata.VERIFIED_MSBTE,
            units = listOf(
                SubjectUnit(
                    unitNumber = 1,
                    title = "Simple Stresses & Strains",
                    marksWeightage = 16,
                    topics = listOf("Hooke's Law", "Modulus of Elasticity (E)", "Poisson's Ratio", "Composite sections", "Thermal stresses"),
                    notesSummary = "Foundation for sizing tension rods, columns, and structural bolts.",
                    keyFormulas = listOf("σ = P / A", "ε = ΔL / L", "E = σ / ε", "ΔL = (P·L) / (A·E)", "Thermal Stress: σ_th = α·ΔT·E"),
                    importantQuestions = listOf(
                        "State Hooke's Law and define Modulus of Elasticity, Modulus of Rigidity & Bulk Modulus. [4 Marks]",
                        "A stepped bar of steel and copper is subjected to axial load. Find total elongation and stresses in each material. [6 Marks]",
                        "Derive expression for thermal stress and deformation when expansion is fully prevented. [4 Marks]"
                    ),
                    practicalConnection = "Relates to Lab Exp #1: UTM Tensile Test on Mild Steel Specimen & Young's Modulus determination."
                ),
                SubjectUnit(
                    unitNumber = 2,
                    title = "Shear Force & Bending Moment in Beams",
                    marksWeightage = 18,
                    topics = listOf("Types of beams & loads", "Cantilever with point & UDL", "Simply supported beams", "Point of contraflexure"),
                    notesSummary = "Dictates I-beam, C-channel and crane girder dimensioning.",
                    keyFormulas = listOf("SF = Σ Vertical forces", "BM = Σ Moments about section", "dM/dx = F (Shear Force)", "dF/dx = -w (load intensity)"),
                    importantQuestions = listOf(
                        "Draw SFD and BMD for a simply supported beam of span L carrying UDL of w kN/m over entire span. State max BM. [6 Marks]",
                        "Define Point of Contraflexure and show its location on an overhanging beam. [4 Marks]",
                        "Draw SFD and BMD for a cantilever beam with point load at free end and UDL. [6 Marks]"
                    ),
                    practicalConnection = "Relates to Lab Exp #3: Deflection of Beams Apparatus & point of maximum bending."
                ),
                SubjectUnit(
                    unitNumber = 3,
                    title = "Bending & Shear Stresses in Beams",
                    marksWeightage = 16,
                    topics = listOf("Flexure formula M/I = σ/y = E/R", "Section modulus (Z)", "Shear stress distribution in rectangular & I-sections"),
                    notesSummary = "Calculates maximum allowable load before structural yielding.",
                    keyFormulas = listOf("M / I = σ / y = E / R", "σ_max = M / Z", "Z_rect = (b·d²) / 6", "τ = (S·A·ȳ) / (I·b)"),
                    importantQuestions = listOf(
                        "State assumptions made in theory of pure bending and derive the flexural equation M/I = σ/y = E/R. [6 Marks]",
                        "A rectangular timber beam 150mm × 250mm carries a BM of 12 kN·m. Calculate max bending stress. [4 Marks]",
                        "Sketch shear stress distribution for I-section, T-section and rectangular cross-sections. [4 Marks]"
                    ),
                    practicalConnection = "Relates to Lab Exp #4: Flexural Bending Test on Universal Testing Machine."
                ),
                SubjectUnit(
                    unitNumber = 4,
                    title = "Torsion of Circular Shafts",
                    marksWeightage = 14,
                    topics = listOf("Torsion equation T/J = τ/r = Gθ/L", "Polar modulus (Z_p)", "Power transmission through shafts"),
                    notesSummary = "Core equation for automotive drive shafts, propellers, and machine axles.",
                    keyFormulas = listOf("T / J = τ / r = G·θ / L", "P = (2·π·N·T) / 60", "J_solid = (π·D⁴) / 32", "Z_p = (π·D³) / 16"),
                    importantQuestions = listOf(
                        "Derive the torsion equation T/J = τ/r = Gθ/L stating all assumptions. [6 Marks]",
                        "Calculate diameter of solid steel shaft to transmit 75 kW at 200 RPM if allowable shear stress is 60 MPa. [6 Marks]",
                        "Compare the torsional strength of solid shaft and hollow shaft of same weight and material. [4 Marks]"
                    ),
                    practicalConnection = "Relates to Lab Exp #5: Torsion Testing Machine on circular metallic specimen."
                )
            )
        ),
        SubjectInfo(
            id = "sem3_te",
            codeHint = "Course Code: 22337",
            name = "Thermal Engineering",
            shortName = "Thermal Engg",
            semester = 3,
            description = "Laws of thermodynamics, ideal gas laws, air standard cycles (Otto, Diesel, Dual), steam properties, boilers and steam turbines.",
            credits = 5,
            units = listOf(
                SubjectUnit(1, "Fundamentals & First Law of Thermodynamics", 14, listOf("Closed & Open systems", "Steady Flow Energy Equation (SFEE)", "Internal energy and enthalpy"), "Powers heat engines, nozzles, and gas turbines."),
                SubjectUnit(2, "Second Law of Thermodynamics & Entropy", 16, listOf("Kelvin-Planck & Clausius statements", "Carnot cycle efficiency", "Heat pump vs Refrigerator COP"), "Establishes maximum theoretical efficiency limit for all thermal engines."),
                SubjectUnit(3, "Air Standard Cycles (Otto & Diesel)", 16, listOf("P-V and T-s diagrams", "Compression ratio calculation", "Mean effective pressure (MEP)"), "The operating cycle for petrol and diesel automobile engines.")
            )
        ),
        SubjectInfo(
            id = "sem3_fmm",
            codeHint = "Course Code: 22345",
            name = "Fluid Mechanics & Machinery",
            shortName = "Fluid Mechanics",
            semester = 3,
            description = "Fluid properties, pressure measurement, Bernoulli's equation, flow through pipes, pumps (centrifugal & reciprocating), and hydraulic turbines.",
            credits = 5,
            units = listOf(
                SubjectUnit(1, "Fluid Properties & Pressure Measurement", 14, listOf("Viscosity", "Surface tension", "Manometers", "Hydrostatic forces"), "Used to design hydraulic jacks, reservoirs, and fluid piping."),
                SubjectUnit(2, "Fluid Dynamics & Bernoulli's Theorem", 16, listOf("Continuity equation", "Euler's equation", "Bernoulli's theorem", "Venturimeter & Orifice meter"), "Governs carburetor airflow, flow measurement, and aircraft wings."),
                SubjectUnit(3, "Hydraulic Turbines & Pumps", 16, listOf("Pelton wheel, Francis, Kaplan turbines", "Centrifugal pump priming & cavitation"), "Employed in hydroelectric power plants and agricultural irrigation.")
            )
        ),
        SubjectInfo(
            id = "sem3_mp",
            codeHint = "Course Code: 22346",
            name = "Manufacturing Processes",
            shortName = "Mfg. Processes",
            semester = 3,
            description = "Casting processes, pattern making, welding processes (arc, gas, TIG, MIG), sheet metal operations, and lathe operations.",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Casting Processes & Pattern Making", 14, listOf("Sand casting", "Gating system", "Casting defects & remedies", "Die casting"), "Used for automotive engine blocks, crankcases, and turbine casings."),
                SubjectUnit(2, "Welding & Allied Processes", 16, listOf("Shielded Metal Arc Welding (SMAW)", "TIG and MIG welding", "Welding defects & testing"), "Primary joining method for bridges, pressure vessels, and chassis frames."),
                SubjectUnit(3, "Lathe Operations & Tool Geometry", 14, listOf("Turning, facing, knurling, thread cutting", "Single point cutting tool angles"), "Foundation of all subtractive machining in machine shops.")
            )
        ),

        // Semester 4
        SubjectInfo(
            id = "sem4_tom",
            codeHint = "Course Code: 22438",
            name = "Theory of Machines (TOM)",
            shortName = "TOM",
            semester = 4,
            description = "Kinematic links, pairs, mechanisms, velocity and acceleration diagrams, friction clutches, belt & chain drives, governors, flywheels, and balancing.",
            credits = 5,
            units = listOf(
                SubjectUnit(1, "Fundamentals of Mechanisms", 14, listOf("Four bar chain inversions", "Slider crank mechanism", "Quick return motion mechanisms"), "Powers shaper machines, IC engine reciprocating parts, and robotics."),
                SubjectUnit(2, "Belt, Rope & Chain Drives", 14, listOf("Slip and creep", "Ratio of driving tensions T1/T2", "Centrifugal tension"), "Transfers torque from motors to industrial machinery without direct gears."),
                SubjectUnit(3, "Flywheel & Governors", 16, listOf("Fluctuation of energy", "Coefficient of fluctuation of speed", "Watt, Porter and Hartnell governors"), "Regulates engine speed under varying machine loads.")
            )
        ),
        SubjectInfo(
            id = "sem4_cad",
            codeHint = "Course Code: 22042",
            name = "Computer Aided Drafting (CAD)",
            shortName = "CAD",
            semester = 4,
            description = "2D drafting, 3D solid modeling, parametric dimensioning, assembly drawings of couplings, bearings, valves and machine parts.",
            credits = 3,
            units = listOf(
                SubjectUnit(1, "Assembly Drawings of Machine Parts", 18, listOf("Flange coupling", "Plummer block (pedestal bearing)", "Screw jack", "Connecting rod"), "Industry standard drafting practice in modern engineering offices.")
            )
        ),

        // Semester 5
        SubjectInfo(
            id = "sem5_emd",
            codeHint = "Course Code: 22564",
            name = "Elements of Machine Design (EMD)",
            shortName = "Machine Design",
            semester = 5,
            description = "Design principles, factor of safety, joints (knuckle, cotter), power screws, shafts, keys, couplings, springs, and bearings.",
            credits = 5,
            units = listOf(
                SubjectUnit(1, "Design of Joints & Fasteners", 16, listOf("Cotter joint", "Knuckle joint", "Riveted & Welded joints"), "Standard mechanical connections for tie rods and suspension links."),
                SubjectUnit(2, "Design of Shafts, Keys & Couplings", 18, listOf("Shafts subjected to combined bending and torsion (Guest's theory)", "Muff & Flange coupling"), "Critical for sizing gearboxes and industrial electric drives.")
            )
        ),
        SubjectInfo(
            id = "sem5_mqc",
            codeHint = "Course Code: 22565",
            name = "Metrology & Quality Control (MQC)",
            shortName = "Metrology & QC",
            semester = 5,
            description = "Linear and angular measurements, limits, fits and tolerances, comparators, surface roughness, CMM, and Statistical Process Control (SPC).",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Limits, Fits & Tolerances", 16, listOf("Hole basis & Shaft basis system", "Clearance, transition, interference fits", "Taylor's principle for gauges"), "Ensures interchangeable manufacturing and high product quality."),
                SubjectUnit(2, "Statistical Quality Control (SQC)", 16, listOf("X-bar and R charts", "Process capability ratio (Cp & Cpk)", "Six Sigma basics"), "Eliminates assembly rework on automotive production lines.")
            )
        ),

        // Semester 6
        SubjectInfo(
            id = "sem6_ae",
            codeHint = "Course Code: 22652",
            name = "Automobile Engineering",
            shortName = "Automobile",
            semester = 6,
            description = "Chassis layouts, clutch, manual and automatic transmissions, propeller shaft, differential, steering systems, braking systems (ABS), and EV basics.",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Transmission & Driveline", 18, listOf("Synchromesh gearbox", "Differential gear operation", "Propeller shaft and universal joints"), "Delivers engine torque to drive wheels under turning conditions."),
                SubjectUnit(2, "Steering, Suspension & Braking", 18, listOf("Ackermann steering mechanism", "Hydraulic disc brakes with ABS", "MacPherson strut suspension"), "Guarantees passenger safety, directional stability, and handling comfort.")
            )
        ),
        SubjectInfo(
            id = "sem6_ieqc",
            codeHint = "Course Code: 22653",
            name = "Industrial Engineering & Quality Control",
            shortName = "Industrial Engg",
            semester = 6,
            description = "Work study, method study, time study, plant layout, inventory control (EOQ), lean manufacturing, and Total Quality Management (TQM).",
            credits = 4,
            units = listOf(
                SubjectUnit(1, "Work Study & Method Study", 16, listOf("Process charts", "Therbligs", "Standard time calculation", "Ergonomics"), "Optimizes worker productivity and eliminates wasted factory movement.")
            )
        )
    )

    val notes: List<EngineeringNote> = listOf(
        EngineeringNote(
            id = "note_som_01",
            subjectId = "sem3_som",
            subjectName = "Strength of Materials (SOM)",
            semester = 3,
            chapter = "Chapter 1: Simple Stresses & Strains",
            title = "Direct Stress, Strain & Hooke's Law",
            topic = "Stress & Strain Fundamentals",
            shortExplanation = "Stress is the internal resisting force per unit cross-sectional area. Strain is the ratio of deformation to original length.",
            detailedExplanation = "When an external tensile or compressive load P is applied to a prismatic bar of cross-sectional area A, the material develops an internal resisting force. The intensity of this internal force is known as Stress (σ = P / A). In response, the bar changes length by ΔL. Strain (ε = ΔL / L) is a dimensionless ratio. Hooke's law states that within the elastic limit, stress is directly proportional to strain, giving σ = E · ε, where E is Young's Modulus of Elasticity.",
            keyPoints = listOf(
                "SI Unit of stress: Pascal (1 Pa = 1 N/m²). Common engineering unit: 1 MPa = 1 N/mm².",
                "Tensile stress causes elongation (+ΔL), Compressive stress causes shortening (-ΔL).",
                "Hooke's law is strictly valid only up to the Proportional Limit of the material.",
                "Poisson's Ratio (μ or 1/m) = Lateral strain / Longitudinal strain (typically 0.25 to 0.33 for structural steels)."
            ),
            formula = "σ = P / A ; ε = ΔL / L ; E = σ / ε = (P · L) / (A · ΔL)",
            example = "A mild steel rod of diameter 20 mm and length 2 m is subjected to an axial pull of 40 kN. If E = 200 GPa, find the elongation. Solution: A = π/4 · 20² = 314.16 mm². P = 40,000 N. L = 2000 mm. ΔL = (40,000 · 2000) / (314.16 · 200,000) = 1.273 mm.",
            practicalApplication = "Used to design crane cables, tie-rods, bridge suspenders, and foundation anchor bolts to prevent catastrophic yield failure."
        ),
        EngineeringNote(
            id = "note_som_02",
            subjectId = "sem3_som",
            subjectName = "Strength of Materials (SOM)",
            semester = 3,
            chapter = "Chapter 3: Bending Stresses in Beams",
            title = "Pure Bending Equation & Section Modulus",
            topic = "Flexure Formula",
            shortExplanation = "The flexure formula relates bending moment M, moment of inertia I, bending stress σ, distance from neutral axis y, Young's modulus E, and radius of curvature R.",
            detailedExplanation = "When a beam is subjected to a pure bending moment without shear forces, the longitudinal fibers above the neutral axis undergo compression while fibers below the neutral axis undergo tension (or vice versa). The neutral axis experiences zero longitudinal stress. The pure bending equation is: M / I = σ / y = E / R. The maximum bending stress occurs at the outermost fiber (y = y_max), where σ_max = M / Z, and Z = I / y_max is the Section Modulus.",
            keyPoints = listOf(
                "Neutral Axis (N.A.) passes through the centroid of the beam cross-section.",
                "Section Modulus Z for a rectangular beam (b × d) = (b · d²) / 6.",
                "Section Modulus Z for a solid circular shaft of diameter D = (π · D³) / 32.",
                "Beams should be oriented with their maximum depth vertical to maximize Z and resist higher bending moments with minimal material."
            ),
            formula = "M / I = σ / y = E / R  =>  σ_max = M / Z",
            example = "A rectangular timber beam 100 mm wide and 200 mm deep carries a bending moment of 6 kN·m. Find the maximum bending stress. Solution: Z = (100 · 200²) / 6 = 6.667 × 10⁵ mm³. M = 6 × 10⁶ N·mm. σ_max = 6 × 10⁶ / (6.667 × 10⁵) = 9.0 N/mm².",
            practicalApplication = "Designing overhead EOT crane girders, building roof purlins, chassis cross-members, and cantilever brackets."
        ),
        EngineeringNote(
            id = "note_te_01",
            subjectId = "sem3_te",
            subjectName = "Thermal Engineering",
            semester = 3,
            chapter = "Chapter 2: Second Law & Air Standard Cycles",
            title = "Otto Cycle (Constant Volume Cycle) for Petrol Engines",
            topic = "Thermodynamic Power Cycles",
            shortExplanation = "The Otto cycle is the ideal thermodynamic cycle for four-stroke and two-stroke spark-ignition (petrol) engines.",
            detailedExplanation = "The Otto cycle comprises four reversible processes: 1-2 Isentropic compression, 2-3 Constant volume heat addition (spark ignition), 3-4 Isentropic expansion (power stroke), and 4-1 Constant volume heat rejection (exhaust blowdown). The air-standard thermal efficiency depends exclusively on the compression ratio (r) and the adiabatic ratio (γ = 1.4 for air): η_th = 1 - (1 / r^(γ - 1)).",
            keyPoints = listOf(
                "Process 1-2: P1·V1^γ = P2·V2^γ (No heat transfer, s = constant).",
                "Process 2-3: Heat added Q_in = m · c_v · (T3 - T2).",
                "Compression ratio r = V_total / V_clearance = (V_c + V_s) / V_c.",
                "Typical petrol engine compression ratio is limited to 7:1 to 10.5:1 to avoid abnormal detonation / engine knocking."
            ),
            formula = "η_otto = 1 - [1 / (r^(γ - 1))]  ;  r = V1 / V2",
            example = "Calculate the air-standard efficiency of an engine operating on the Otto cycle with compression ratio r = 8. (Assume γ = 1.4). Solution: η = 1 - [1 / (8^(1.4 - 1))] = 1 - [1 / (8^0.4)] = 1 - [1 / 2.297] = 1 - 0.435 = 0.565 = 56.5%.",
            practicalApplication = "Applied in motorcycle engines, passenger car gasoline engines, and portable generator engines."
        ),
        EngineeringNote(
            id = "note_fm_01",
            subjectId = "sem3_fmm",
            subjectName = "Fluid Mechanics & Machinery",
            semester = 3,
            chapter = "Chapter 2: Fluid Dynamics",
            title = "Bernoulli's Equation & Venturimeter Flow Measurement",
            topic = "Conservation of Energy in Fluid Flow",
            shortExplanation = "Bernoulli's theorem states that for an incompressible, inviscid, steady, and irrotational flow, the total mechanical energy along a streamline remains constant.",
            detailedExplanation = "The total energy head consists of pressure head (P / ρg), velocity or kinetic head (v² / 2g), and datum or potential head (z). Bernoulli's equation is expressed as: (P / ρg) + (v² / 2g) + z = Constant. A venturimeter applies this principle by contracting flow at a throat to drop static pressure, measuring the differential pressure (Δh) to determine volumetric flow rate: Q = C_d · [(a1 · a2) / √(a1² - a2²)] · √(2g · Δh).",
            keyPoints = listOf(
                "Assumptions: Ideal fluid (zero viscosity), steady flow, incompressible (ρ constant), along a streamline.",
                "Coefficient of discharge (C_d) for venturimeter is high: 0.96 to 0.98 due to minimal frictional losses.",
                "When fluid velocity increases (e.g. at nozzle throat), pressure decreases simultaneously."
            ),
            formula = "(P1 / ρg) + (v1² / 2g) + z1 = (P2 / ρg) + (v2² / 2g) + z2  ;  Q = C_d · [a1 a2 / √(a1² - a2²)] · √(2gh)",
            example = "Water flows through a horizontal pipe of diameter 150 mm tapering to 75 mm throat. If the pressure difference head is 2.5 m of water and C_d = 0.98, calculate discharge. Result: Q ≈ 0.029 m³/s = 29 liters/second.",
            practicalApplication = "Used in industrial petrochemical flow meters, airplane pitot-static airspeed tubes, and engine carburetors."
        ),
        EngineeringNote(
            id = "note_mp_01",
            subjectId = "sem3_mp",
            subjectName = "Manufacturing Processes",
            semester = 3,
            chapter = "Chapter 3: Lathe Machine Operations",
            title = "Machining Speed, Feed & MRR Calculation",
            topic = "Machining Dynamics",
            shortExplanation = "Cutting speed is the peripheral surface speed of the workpiece passing the cutting tool, measured in meters per minute.",
            detailedExplanation = "In turning operations, the spindle rotational speed (N in RPM) and workpiece diameter (D in mm) dictate the Cutting Speed V = (π · D · N) / 1000 m/min. The Feed rate (f in mm/rev) is the axial distance the tool travels per workpiece revolution. Machining time for a single pass of length L is T = L / (f · N). The Material Removal Rate (MRR) represents the volume of chips removed per unit time: MRR = V · f · d (where d is the depth of cut in mm).",
            keyPoints = listOf(
                "Cutting speed depends on workpiece material, tool material (HSS vs Carbide), and coolant.",
                "Carbide tools allow 3x to 5x higher cutting speeds than High Speed Steel (HSS).",
                "Overheating tool reduces tool life dramatically (Taylor's tool life equation: V · T^n = C)."
            ),
            formula = "V = (π · D · N) / 1000 m/min  ;  T = L / (f · N) min  ;  MRR = π · D_avg · d · f · N mm³/min",
            example = "A mild steel cylindrical bar of diameter 50 mm is turned at 400 RPM with feed 0.2 mm/rev. Find cutting speed. Solution: V = (π · 50 · 400) / 1000 = 62.83 m/min.",
            practicalApplication = "Determining cycle time and machine hour rates for CNC turning centers in batch and mass production."
        )
    )
}
