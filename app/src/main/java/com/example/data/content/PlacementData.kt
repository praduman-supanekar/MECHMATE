package com.example.data.content

data class InterviewQuestion(
    val id: String,
    val category: String, // Technical, HR, Project
    val topicOrRole: String,
    val question: String,
    val keyAnswerPoints: List<String>,
    val sampleAnswer: String,
    val interviewerTip: String
)

data class StudentResumeData(
    val fullName: String = "Aditya Kulkarni",
    val email: String = "aditya.kulkarni@example.com",
    val phone: String = "+91 98765 43210",
    val location: String = "Pune, Maharashtra",
    val linkedinOrGithub: String = "linkedin.com/in/adityak-mech",
    val careerObjective: String = "Enthusiastic and detail-oriented Diploma Mechanical Engineering student seeking an entry-level Graduate/Diploma Engineer Trainee (DET) role in automotive manufacturing, CAD design, or production engineering.",
    val diplomaCollege: String = "Government Polytechnic, Pune",
    val diplomaAggregate: String = "86.4% (Aggregate - Sem 1 to 5)",
    val tenthSchool: String = "Vidya Niketan High School, Pune (SSC 89.2%)",
    val technicalSkills: List<String> = listOf("AutoCAD 2D/3D", "SolidWorks Part Modeling", "CNC G & M-Codes", "Engineering Drawing Reading (GD&T)", "Metrology & Vernier/Micrometer Inspection", "MIG & Arc Welding Basics"),
    val primaryProjectTitle: String = "Design & Fabrication of Hydraulic Scissor Lift",
    val primaryProjectSummary: String = "Designed a 250 kg capacity hydraulic scissor lift linkage with safety factor of 2.2. Conducted stress analysis on pins and fabricated frame using MIG welding.",
    val inPlantTrainingCompany: String = "Tata Motors Vendor Ancillary, Bhosari MIDC (4 Weeks In-Plant Training)",
    val inPlantTrainingSummary: String = "Observed production line stamping presses, assembly fixtures, and quality control SPC charts.",
    val certifications: List<String> = listOf("Certified SolidWorks Associate (CSWA) Preparation", "Industrial Hydraulics & Pneumatics Workshop Certificate"),
    val extracurricular: List<String> = listOf("Lead Coordinator - Mechanical Engineering Students Association (MESA)", "Winner - State Level Technical Paper Presentation on Solar Thermal Energy")
)

object PlacementData {

    val technicalTopics = listOf(
        "All Topics",
        "Manufacturing & CNC",
        "Strength of Materials",
        "Thermodynamics & IC Engines",
        "Fluid Mechanics",
        "Metrology & GD&T",
        "Machine Design",
        "Automobile Engg"
    )

    val interviewQuestions: List<InterviewQuestion> = listOf(
        InterviewQuestion(
            id = "tech_01",
            category = "Technical",
            topicOrRole = "Manufacturing & CNC",
            question = "What is the difference between G-code and M-code in CNC machining?",
            keyAnswerPoints = listOf(
                "G-codes are Preparatory codes governing tool geometry, linear/circular interpolation, and positioning.",
                "M-codes are Miscellaneous / Machine auxiliary codes controlling machine hardware functions like coolant on/off, spindle forward/stop, and tool change.",
                "Common examples: G00 (Rapid traverse), G01 (Linear interpolation), G02 (CW arc), G03 (CCW arc).",
                "Common M-codes: M03 (Spindle CW), M05 (Spindle stop), M08 (Coolant ON), M09 (Coolant OFF), M30 (Program end and rewind)."
            ),
            sampleAnswer = "In CNC programming, G-codes prepare the controller for motion and coordinate systems (e.g. G01 for linear feed cutting), whereas M-codes operate machine peripheral functions like starting the spindle motor (M03) or triggering flood coolant (M08).",
            interviewerTip = "Interviewers want to see if you can quickly write a 5-line CNC turning program on the whiteboard during the interview."
        ),
        InterviewQuestion(
            id = "tech_02",
            category = "Technical",
            topicOrRole = "Strength of Materials",
            question = "Explain the difference between Ultimate Tensile Strength and Yield Strength.",
            keyAnswerPoints = listOf(
                "Yield Strength is the stress at which permanent plastic deformation starts; below this stress, the material returns to original shape upon unloading.",
                "Ultimate Tensile Strength (UTS) is the maximum engineering stress the material can sustain before necking starts.",
                "In mechanical design, structures are sized against Yield Strength (with Factor of Safety) so permanent deformation never occurs."
            ),
            sampleAnswer = "Yield strength marks the boundary between elastic and plastic behavior where dislocations begin permanent glide. UTS represents the peak load bearing capacity. In mechanical engineering design, we design against yield strength so that machine components don't permanently deform under operating loads.",
            interviewerTip = "Clarify that for brittle materials like cast iron where distinct yield is absent, 0.2% offset proof stress is used instead."
        ),
        InterviewQuestion(
            id = "tech_03",
            category = "Technical",
            topicOrRole = "Metrology & GD&T",
            question = "What is GD&T (Geometric Dimensioning and Tolerancing) and name five common symbols?",
            keyAnswerPoints = listOf(
                "GD&T is an international engineering language (ASME Y14.5 / ISO 1101) specifying the allowable variation of geometric form, orientation, location, and runout.",
                "Flatness (parallelogram symbol)",
                "Cylindricity (circle between parallel lines)",
                "Perpendicularity (inverted T symbol)",
                "True Position (crosshair inside circle)",
                "Concentricity / Coaxiality (concentric circles)"
            ),
            sampleAnswer = "GD&T defines the allowable geometric deviation of features rather than just linear plus/minus tolerances. It ensures mating parts fit together reliably during high-volume assembly while giving manufacturing the maximum allowable tolerance zone.",
            interviewerTip = "Mention Feature Control Frames and datum reference planes (Primary, Secondary, Tertiary datums)."
        ),
        InterviewQuestion(
            id = "hr_01",
            category = "HR",
            topicOrRole = "HR Interview",
            question = "Tell me about yourself and why you chose Diploma in Mechanical Engineering.",
            keyAnswerPoints = listOf(
                "Keep answer structured: Education -> Technical Strengths -> Projects / Practical Exposure -> Career Goal.",
                "Highlight passion for physical machinery, mechanisms, and workshop fabrication.",
                "Mention MSBTE diploma curriculum provides extensive hands-on lathe, welding, and CAD practical experience."
            ),
            sampleAnswer = "I am Aditya Kulkarni, currently in the final year of my Diploma in Mechanical Engineering at Government Polytechnic, Pune with an 86% aggregate. From a young age, I was fascinated by how vehicle engines and factory mechanisms work. During my diploma, I gained practical proficiency in AutoCAD, SolidWorks, and machine shop operations. For my capstone project, I led the fabrication of an electro-hydraulic scissor lift. I am eager to apply my practical foundation as a Diploma Engineer Trainee in your production team.",
            interviewerTip = "Deliver in a confident, clear tone within 90 seconds. Focus on real technical capabilities and willingness to learn."
        ),
        InterviewQuestion(
            id = "hr_02",
            category = "HR",
            topicOrRole = "HR Interview",
            question = "Are you willing to work in rotational factory shifts including night shifts?",
            keyAnswerPoints = listOf(
                "Demonstrate enthusiasm and professional commitment to manufacturing reality.",
                "Acknowledge that manufacturing plants operate 24/7 and shift work is standard for Graduate/Diploma Engineer Trainees (DET).",
                "Mention adaptability and physical stamina developed during workshop sessions."
            ),
            sampleAnswer = "Yes, absolutely. I understand that modern manufacturing facilities operate on continuous 24-hour cycle times to meet production targets. As a fresh mechanical diploma engineer, working across morning, afternoon, and night shifts will expose me to different production lines, maintenance changeovers, and diverse operator teams, accelerating my learning curve.",
            interviewerTip = "Never hesitate or show reluctance. Manufacturing employers actively prioritize candidates with flexible, hands-on shop-floor mindsets."
        ),
        InterviewQuestion(
            id = "proj_prep_01",
            category = "Project",
            topicOrRole = "Project Defense",
            question = "What was your individual contribution to your capstone diploma project?",
            keyAnswerPoints = listOf(
                "Clearly distinguish your personal engineering contribution from the team effort.",
                "Mention calculations (stress calculations, pin sizing, motor power selection).",
                "Mention procurement, CAD drafting, fabrication, and testing."
            ),
            sampleAnswer = "While we worked as a team of four, my primary responsibility was the design calculations and 3D modeling in SolidWorks. I computed the bending moment on the scissor arms, calculated the required hydraulic cylinder bore and operating pressure (35 bar), and sized the pivot pins to resist shear failure. I also participated actively in the workshop during frame cutting and MIG welding assembly.",
            interviewerTip = "Be ready with exact numbers: Load capacity, dimensions, motor wattage, factor of safety, and material grades used (e.g. MS IS 2062 or EN8 steel)."
        )
    )
}
