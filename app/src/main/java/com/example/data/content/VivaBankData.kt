package com.example.data.content

import com.example.data.model.ContentSourceMetadata

data class VivaQuestion(
    val id: String,
    val category: String,
    val question: String,
    val answer: String,
    val explanation: String,
    val subjectHint: String,
    val hint: String = "Think about basic fundamental definitions and industrial shopfloor safety.",
    val isExaminerFavorite: Boolean = true,
    val metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
)

object VivaBankData {

    val categories = listOf(
        "All",
        "Workshop",
        "Manufacturing",
        "SOM",
        "Thermodynamics",
        "Fluid Mechanics",
        "Metrology",
        "CAD",
        "Automobile",
        "Theory of Machines"
    )

    val questions: List<VivaQuestion> = listOf(
        // Workshop
        VivaQuestion(
            id = "viva_ws_01",
            category = "Workshop",
            question = "What is the difference between a three-jaw chuck and a four-jaw chuck on a lathe?",
            answer = "A 3-jaw chuck is self-centering and operates all jaws synchronously via a scroll plate. A 4-jaw chuck is independent, allowing each jaw to be moved separately.",
            explanation = "3-jaw chucks are fast and ideal for round and hexagonal stock. 4-jaw independent chucks provide higher holding torque, zero runout adjustment using a dial indicator, and allow clamping of irregular, square, or asymmetrical workpieces.",
            subjectHint = "Workshop Practice (Sem 1 & 2)"
        ),
        VivaQuestion(
            id = "viva_ws_02",
            category = "Workshop",
            question = "Why is flux used during welding and brazing?",
            answer = "Flux prevents atmospheric oxidation of the molten weld pool, cleans impurities, stabilizes the arc, and forms a protective slag over the cooling weld bead.",
            explanation = "Without flux or inert shielding gas (Argon/CO₂), molten iron reacts rapidly with oxygen and nitrogen at 1500°C+ to form brittle oxides and porosity (blowholes), drastically degrading weld tensile strength.",
            subjectHint = "Manufacturing Processes / Workshop"
        ),

        // Manufacturing
        VivaQuestion(
            id = "viva_mfg_01",
            category = "Manufacturing",
            question = "What is Taylor's Principle of Gauge Design in limit gauges?",
            answer = "The GO gauge should be designed to check the maximum metal condition (MMC) of all features simultaneously, while the NOT-GO gauge should check only one dimension at a time at minimum metal condition.",
            explanation = "A GO plug gauge is a full-length cylinder checking diameter, roundness, and straightness together. A NOT-GO gauge has small contact points to detect localized oversize errors without binding.",
            subjectHint = "Metrology & Manufacturing (Sem 3 & 5)"
        ),
        VivaQuestion(
            id = "viva_mfg_02",
            category = "Manufacturing",
            question = "Why is draft allowance provided on casting patterns?",
            answer = "Draft allowance (taper) of 1° to 3° is provided on vertical pattern faces to facilitate easy removal of the pattern from the sand mold without breaking the cavity edges.",
            explanation = "Without draft taper, friction between vertical pattern surfaces and compacted sand causes shear tear-out of the mold walls during withdrawal, destroying mold cavity integrity.",
            subjectHint = "Manufacturing Processes (Sem 3)"
        ),

        // SOM
        VivaQuestion(
            id = "viva_som_01",
            category = "SOM",
            question = "What is the physical significance of the Point of Contraflexure in a beam?",
            answer = "The point along a loaded beam where the bending moment changes sign (from positive sagging to negative hogging) and the bending moment magnitude is exactly zero.",
            explanation = "At this section, the curvature of the beam reverses, and internal longitudinal bending stresses are completely zero. It is critical for locating structural joints and determining reinforcement cutoffs.",
            subjectHint = "Strength of Materials (Sem 3)"
        ),
        VivaQuestion(
            id = "viva_som_02",
            category = "SOM",
            question = "Why are mild steel tensile test specimens necked down before fracture, unlike cast iron?",
            answer = "Mild steel is a ductile material showing significant plastic deformation and plastic instability (necking) beyond ultimate tensile strength. Cast iron is brittle and fractures along cleavage planes with negligible necking.",
            explanation = "Ductile slip mechanisms allow dislocations to glide along crystallographic planes, creating localized reduction of area (necking) and a cup-and-cone fracture at 45° shear. Brittle cast iron fails abruptly perpendicular to tensile stress.",
            subjectHint = "SOM Lab (UTM Test)"
        ),

        // Thermodynamics
        VivaQuestion(
            id = "viva_th_01",
            category = "Thermodynamics",
            question = "Why can thermal efficiency of an Otto cycle never reach 100% even if friction is zero?",
            answer = "According to the Kelvin-Planck statement of the Second Law of Thermodynamics, no cyclic heat engine can convert all absorbed heat entirely into work; some heat must be rejected to a low-temperature sink.",
            explanation = "Continuous cyclical work generation requires restoring the working fluid to its initial state, which unavoidably demands cooling (heat rejection to the environment) at lower temperature.",
            subjectHint = "Thermal Engineering (Sem 3)"
        ),
        VivaQuestion(
            id = "viva_th_02",
            category = "Thermodynamics",
            question = "What is the difference between Heat Pump COP and Refrigerator COP?",
            answer = "COP of a Heat Pump is always greater than Refrigerator COP by 1 when operating between the same temperature limits: COP_HP = COP_Ref + 1.",
            explanation = "A refrigerator's desired effect is cooling absorbed from the cold space (Q_L / W), whereas a heat pump's desired effect is heat rejected to the warm room (Q_H / W = (Q_L + W) / W = COP_Ref + 1).",
            subjectHint = "Thermal Engineering (Sem 3)"
        ),

        // Fluid Mechanics
        VivaQuestion(
            id = "viva_fm_01",
            category = "Fluid Mechanics",
            question = "What is Cavitation in pumps and turbines, and why is it dangerous?",
            answer = "Cavitation is the formation and violent collapse of vapor bubbles in liquid regions where static pressure falls below the vapor pressure of the liquid.",
            explanation = "When liquid moves to higher pressure regions, these vapor bubbles implode violently, generating micro-jets with shock pressures exceeding 1000 MPa. This causes pitting, severe erosion of impeller blades, vibration, and noise.",
            subjectHint = "Fluid Machinery (Sem 3 & 4)"
        ),
        VivaQuestion(
            id = "viva_fm_02",
            category = "Fluid Mechanics",
            question = "Why is a venturimeter's diverging cone longer than its converging cone?",
            answer = "To prevent boundary layer separation and eddy formation caused by adverse pressure gradient as velocity decreases and pressure increases.",
            explanation = "Fluid flows smoothly into a converging nozzle under favorable pressure gradient. In the diverging section, pressure rises, risking flow detachment and turbulent energy loss if deceleration is too sudden. Divergent cone angle is limited to 5° to 7°.",
            subjectHint = "Fluid Mechanics Lab"
        ),

        // Metrology
        VivaQuestion(
            id = "viva_met_01",
            category = "Metrology",
            question = "What is the difference between Tolerance and Allowance in engineering drawings?",
            answer = "Tolerance is the permissible variation in the size of a single part. Allowance is the intentional difference between the maximum material limits of two mating parts to achieve a specific fit.",
            explanation = "Tolerance is a manufacturing leeway for cost-effective machining (e.g. 25 ± 0.02 mm). Allowance is a design decision dictating whether the mating fit is clearance, transition, or interference.",
            subjectHint = "Metrology & QC (Sem 5)"
        ),

        // CAD
        VivaQuestion(
            id = "viva_cad_01",
            category = "CAD",
            question = "What is Parametric Modeling in modern mechanical CAD software?",
            answer = "A 3D modeling approach where geometry is defined by dimensions, geometric constraints, and mathematical relationships so that modifying one parameter updates related features automatically.",
            explanation = "In parametric systems (like SolidWorks, Creo, or Inventor), if a shaft diameter is changed from 30 mm to 35 mm, the corresponding keyway, bearing seating, and mating bore in the assembly update parametrically without redrawing.",
            subjectHint = "CAD Lab (Sem 4)"
        ),

        // Automobile
        VivaQuestion(
            id = "viva_auto_01",
            category = "Automobile",
            question = "What is the function of the Differential in an automobile rear axle?",
            answer = "It allows the outer drive wheel to rotate faster than the inner drive wheel while negotiating a turn, while continuously transmitting equal driving torque to both wheels.",
            explanation = "When turning, the outer wheel travels a larger radius arc than the inner wheel. A rigid solid axle would force tires to scrub, slip, and wear prematurely. The sun and planet bevel gears inside the differential cage provide this differential rotational speed.",
            subjectHint = "Automobile Engineering (Sem 6)"
        ),

        // Theory of Machines
        VivaQuestion(
            id = "viva_tom_01",
            category = "Theory of Machines",
            question = "What is the primary difference between a Governor and a Flywheel?",
            answer = "A flywheel regulates cyclic speed fluctuations within each cycle caused by engine torque variations. A governor controls mean engine speed over many cycles when external machine load changes.",
            explanation = "A flywheel acts as an energy reservoir (purely mechanical inertia) during power stroke and releases energy during idle strokes. A governor modulates fuel/throttle supply dynamically when external resistance changes.",
            subjectHint = "Theory of Machines (Sem 4)"
        )
    )
}
