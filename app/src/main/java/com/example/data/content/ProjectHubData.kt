package com.example.data.content

data class EngineeringProject(
    val id: String,
    val title: String,
    val category: String,
    val type: String, // Mini Project, Major Project
    val problemStatement: String,
    val objective: String,
    val components: List<String>,
    val workingPrinciple: String,
    val estimatedBudgetInr: String,
    val difficulty: String, // Beginner, Intermediate, Advanced
    val skillsLearned: List<String>,
    val futureImprovements: List<String>
)

object ProjectHubData {

    val categories = listOf(
        "All",
        "Mini Projects",
        "Major Projects",
        "Automation",
        "Manufacturing",
        "Automobile",
        "Renewable Energy",
        "IoT + Mechanical"
    )

    val projects: List<EngineeringProject> = listOf(
        EngineeringProject(
            id = "proj_01",
            title = "Hydraulic Scissor Lift Platform for Shop Floor",
            category = "Automation",
            type = "Major Project",
            problemStatement = "Manual lifting of heavy diesel engines and raw material pallets in small MSME workshops causes musculoskeletal injuries and wastes cycle time.",
            objective = "Design and fabricate an electro-hydraulic scissor lift capable of safely elevating 250 kg loads to a height of 1.2 meters with ergonomic push-button control.",
            components = listOf(
                "Mild steel rectangular box section frame (50 × 25 × 3 mm)",
                "Hydraulic double-acting cylinder (bore 50 mm, stroke 200 mm)",
                "12V DC hydraulic power pack with directional control valve (DCV)",
                "Pivot pins (EN8 steel hardened and ground) with bronze bushings",
                "Limit switches for stroke over-travel safety",
                "Locking caster wheels with foot brakes"
            ),
            workingPrinciple = "A pantograph kinematic scissor linkage mechanism translates the horizontal stroke of the hydraulic actuator into magnified vertical platform displacement. Pascal's Law governs the hydraulic pressure generation, providing steady, non-jerking ascent and controlled descent through a flow throttling valve.",
            estimatedBudgetInr = "₹ 16,000 - ₹ 22,000",
            difficulty = "Intermediate",
            skillsLearned = listOf("Hydraulic circuit design", "Stress analysis of linkage pins", "MIG welding & structural fabrication", "Safety factor calculations"),
            futureImprovements = listOf("Solar powered battery charging option", "Proportional velocity control using microcontroller PWM", "Wireless remote control pendant")
        ),
        EngineeringProject(
            id = "proj_02",
            title = "Pneumatic Sheet Metal Shearing & Punching Machine",
            category = "Manufacturing",
            type = "Major Project",
            problemStatement = "Small educational workshops and sheet metal fabrication units struggle with manual bench shears that demand high human physical force and yield irregular burred cuts.",
            objective = "Develop a foot-pedal actuated pneumatic shearing and punching unit for cutting 1.5 mm aluminium and 1.0 mm GI sheets cleanly with uniform stroke velocity.",
            components = listOf(
                "Pneumatic double-acting cylinder (bore 80 mm, stroke 100 mm)",
                "5/2 way foot-pedal solenoid valve with spring return",
                "FRL unit (Filter, Regulator, Lubricator)",
                "HSS shearing blades ground to 7° rake angle",
                "Hardened tool steel punch and die set (d = 10 mm)",
                "Polyurethane air hoses & push-fit pneumatic fittings"
            ),
            workingPrinciple = "High-pressure compressed air (6 to 8 bar) from a workshop compressor is admitted via the 5/2 valve into the piston head end. The pneumatic cylinder develops substantial cutting force (F = P × A) transmitted to a toggle linkage that multiplies mechanical advantage at the point of sheet shearing.",
            estimatedBudgetInr = "₹ 12,000 - ₹ 18,000",
            difficulty = "Intermediate",
            skillsLearned = listOf("Pneumatic automation systems", "Sheet metal clearance calculations", "Toggle linkage mechanical advantage", "Tool steel heat treatment"),
            futureImprovements = listOf("Auto-feeder sheet strip mechanism using stepper motor", "Optical safety light curtain for operator finger protection")
        ),
        EngineeringProject(
            id = "proj_03",
            title = "Automatic Centralized Lubrication System for Lathes",
            category = "Automation",
            type = "Mini Project",
            problemStatement = "Operators frequently neglect manual daily oiling of lathe guideways, leading to metal-to-metal dry friction, stick-slip vibration, and premature carriage wear.",
            objective = "Build a programmable timed oil dispensing system that delivers metered drops of ISO VG 68 slideway oil to lathe bedways at preset machining intervals.",
            components = listOf(
                "Mini 12V DC positive displacement oil pump",
                "Acrylic lubricant reservoir with float level sensor",
                "555 Timer / Arduino Nano programmable timing relay",
                "Brass distribution manifold with needle metering valves",
                "Flexible nylon oil tubes with magnetic nozzle clamps",
                "LED low-oil level warning alarm indicator"
            ),
            workingPrinciple = "At programmed intervals (e.g. every 30 minutes of machine spindle running), the microcontroller energizes the mini oil pump for 8 seconds, pushing oil through calibrated flow restrictors directly onto the V-way guideways and cross-slide dovetails.",
            estimatedBudgetInr = "₹ 3,500 - ₹ 5,500",
            difficulty = "Beginner",
            skillsLearned = listOf("Fluid metering and viscosity dynamics", "Basic microcontroller timing relays", "Machine tool maintenance best practices"),
            futureImprovements = listOf("Integration with spindle motor current sensor to lubricate only when actively cutting", "Bluetooth alert to workshop technician")
        ),
        EngineeringProject(
            id = "proj_04",
            title = "Solar Parabolic Trough Steam Generator with Tracking",
            category = "Renewable Energy",
            type = "Major Project",
            problemStatement = "Industrial process heat in food processing and dairy plants relies heavily on polluting fossil diesel or LPG fired boilers.",
            objective = "Construct a high-reflectivity parabolic trough solar concentrator with single-axis sun tracking to produce pressurized steam at 140°C.",
            components = listOf(
                "Anodized aluminium / mirror acrylic parabolic reflector trough (2m × 1m)",
                "Copper absorber receiver tube with selective black chrome coating",
                "Concentric borosilicate glass evacuated tube envelope",
                "LDR light sensor dual circuit for solar angle sensing",
                "High-torque 12V worm gear motor for tracking rotation",
                "Pressure relief safety valve and dial temperature gauge"
            ),
            workingPrinciple = "Parallel incoming solar rays reflect from the parabolic curved mirror and focus along the focal linear axis onto the copper tube. A circulating heat transfer fluid (water/glycol) absorbs the concentrated radiative heat and flashes into steam.",
            estimatedBudgetInr = "₹ 14,000 - ₹ 20,000",
            difficulty = "Advanced",
            skillsLearned = listOf("Solar thermal energy concentration", "Parabola focal geometry layout", "Sun tracking electronics", "Pressure vessel safety"),
            futureImprovements = listOf("Phase Change Material (PCM) thermal storage for nighttime steam output", "IoT telemetry of temperature and flow rate")
        ),
        EngineeringProject(
            id = "proj_05",
            title = "IoT-Based Machine Vibration & Temperature Health Monitor",
            category = "IoT + Mechanical",
            type = "Major Project",
            problemStatement = "Unplanned machine breakdown due to spindle bearing failure causes severe factory downtime and costly secondary tooling damage.",
            objective = "Develop an IoT condition monitoring node that mounts onto machine bearing housings to detect anomalous vibration (RMS velocity) and temperature spikes before catastrophic failure.",
            components = listOf(
                "ESP32 Wi-Fi / Bluetooth IoT microcontroller board",
                "MPU6050 / ADXL345 3-axis accelerometer sensor (measuring g and mm/s)",
                "DS18B20 contact temperature sensor probe",
                "Neodymium magnetic mounting base for machine attachment",
                "0.96 inch OLED display showing live RMS vibration",
                "Blynk / ThingSpeak cloud telemetry dashboard"
            ),
            workingPrinciple = "High-frequency accelerometer data is sampled on the ESP32. Fast Fourier Transform (FFT) algorithms compute root-mean-square (RMS) vibration velocity. If vibration exceeds ISO 10816 standards (e.g. > 4.5 mm/s) or temperature exceeds 75°C, an immediate buzzer sounds and an alert is dispatched.",
            estimatedBudgetInr = "₹ 4,000 - ₹ 6,500",
            difficulty = "Intermediate",
            skillsLearned = listOf("Predictive maintenance (PdM)", "ISO 10816 vibration standards", "IoT sensor telemetry", "Signal processing basics"),
            futureImprovements = listOf("Machine learning edge model on ESP32 to classify bearing defect types (inner race, outer race, ball defect)")
        ),
        EngineeringProject(
            id = "proj_06",
            title = "Four-Wheel Steering Mechanism for Compact Urban Parking",
            category = "Automobile",
            type = "Major Project",
            problemStatement = "Tight urban turning radii and parallel parking in cramped spaces is difficult for conventional front-wheel steered vehicles.",
            objective = "Design and build a scaled functional chassis prototype featuring dual-mode four-wheel steering (in-phase crab steering for parking, opposite-phase for minimum turning radius).",
            components = listOf(
                "Mild steel square tube vehicle chassis frame",
                "Front and rear Ackermann steering linkages with tie rods",
                "Central selector dog clutch / bevel gear reverser mechanism",
                "Steering rack and pinion with universal joint steering column",
                "Go-kart pneumatic wheels and stub axles with disc brakes",
                "12V DC electric drive motor with differential axle"
            ),
            workingPrinciple = "At low speeds, the rear wheels steer in the opposite direction to the front wheels, shrinking the vehicle turning radius by up to 35%. For parallel parking, the selector shifts the rear rack in-phase with front wheels so the vehicle crabs diagonally into the parking spot.",
            estimatedBudgetInr = "₹ 18,000 - ₹ 26,000",
            difficulty = "Advanced",
            skillsLearned = listOf("Ackermann steering geometry", "Kinematics of steering linkages", "Automobile chassis fabrication", "Gearbox & differential drive"),
            futureImprovements = listOf("Electronic steer-by-wire with independent stepper actuators", "Ultrasonic collision avoidance sensors")
        )
    )
}
