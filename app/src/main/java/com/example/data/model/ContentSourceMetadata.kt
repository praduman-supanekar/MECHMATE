package com.example.data.model

enum class SourceType(val displayName: String) {
    VERIFIED("Verified Source"),
    SAMPLE("Sample Content"),
    USER_ADDED("User Added")
}

data class ContentSourceMetadata(
    val sourceType: SourceType = SourceType.SAMPLE,
    val sourceName: String = "MSBTE Reference Framework",
    val sourceDate: String = "2024-2025",
    val sourceURL: String = "https://msbte.org.in",
    val notes: String = "Curriculum guidelines and educational references for Diploma in Mechanical Engineering.",
    val verificationDate: String = "2024-2025"
) {
    companion object {
        val VERIFIED_MSBTE = ContentSourceMetadata(
            sourceType = SourceType.VERIFIED,
            sourceName = "MSBTE Curriculum Framework (K-Scheme)",
            sourceDate = "2024-2025",
            sourceURL = "https://msbte.org.in",
            notes = "Aligned with Maharashtra State Board of Technical Education teaching & examination scheme."
        )

        val SAMPLE_PRACTICE = ContentSourceMetadata(
            sourceType = SourceType.SAMPLE,
            sourceName = "Mechanical Engineering Practice Bank",
            sourceDate = "2024-2025",
            sourceURL = "https://msbte.org.in",
            notes = "Educational exercise problems, sample question sets & formula reference. Verify with latest board circulars."
        )

        val USER_CUSTOM = ContentSourceMetadata(
            sourceType = SourceType.USER_ADDED,
            sourceName = "Student Personal Record",
            sourceDate = "Current Academic Year",
            sourceURL = "",
            notes = "Entered and saved locally on student's device."
        )
    }
}
