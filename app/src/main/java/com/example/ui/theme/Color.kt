package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// =============================================================================
// INDUSTRIAL PRECISION DESIGN SYSTEM
// A refined mechanical engineering design language:
// 70% Neutral • 20% Blue/Graphite • 10% Industrial Orange Accent
// =============================================================================

// Primary Brand & Engineering Accents
val IndustrialOrange = Color(0xFFF47B20)       // Refined industrial orange for primary actions & highlights
val IndustrialOrangeHover = Color(0xFFE06B15)
val IndustrialOrangeSubtle = Color(0x1AF47B20)  // 10% opacity for selection pills/badges

val EngineeringBlue = Color(0xFF1769AA)        // Technical information, links & academic badges
val EngineeringBlueDark = Color(0xFF3A8DCC)    // Dark mode engineering blue
val EngineeringBlueSubtle = Color(0x141769AA)  // 8% opacity

// Semantic Status Colors (Restrained Engineering Palette)
val EngineeringGreen = Color(0xFF2E8B57)       // Success / Completed experiments & high attendance
val EngineeringGreenDark = Color(0xFF3EB472)
val EngineeringGreenSubtle = Color(0x172E8B57)

val EngineeringAmber = Color(0xFFD99A00)       // Warning / Pending tasks
val EngineeringAmberDark = Color(0xFFE5A820)
val EngineeringAmberSubtle = Color(0x1AD99A00)

val EngineeringRed = Color(0xFFD64545)         // Error / Low attendance
val EngineeringRedDark = Color(0xFFE55353)
val EngineeringRedSubtle = Color(0x17D64545)

// Light-First Theme Colors (Clean, Technical, Apple-level Simplicity)
val LightBgPrimary = Color(0xFFF5F7FA)         // Primary crisp neutral background
val LightBgSecondary = Color(0xFFFFFFFF)       // Surface / Card background
val LightBorder = Color(0xFFE4E8EC)            // Subtle precision divider / card border
val LightBorderSubtle = Color(0xFFECEFF2)      // Very faint divider
val LightTextPrimary = Color(0xFF17212B)       // Primary graphite text
val LightTextSecondary = Color(0xFF66717D)     // Secondary technical slate text
val LightTextTertiary = Color(0xFF8E9BA8)      // Metadata / hint text
val LightCadGrid = Color(0x0A17212B)           // Very faint technical CAD dot/grid line (4%)

// Dark Theme Colors (CAD Workstation / Professional Industrial Console)
val DarkBgPrimary = Color(0xFF0F1419)          // Primary deep CAD charcoal
val DarkBgSecondary = Color(0xFF171D23)        // Surface & TopApp bar
val DarkCard = Color(0xFF1C242B)               // Elevated precision card
val DarkBorder = Color(0xFF2C353F)             // Subtle boundary border
val DarkBorderSubtle = Color(0xFF222B33)
val DarkTextPrimary = Color(0xFFF3F5F7)        // Technical crisp white
val DarkTextSecondary = Color(0xFF9AA5AF)      // Secondary graphite
val DarkTextTertiary = Color(0xFF6B7782)       // Dim label text
val DarkCadGrid = Color(0x10FFFFFF)            // Faint CAD grid lines

// Backward Compatibility Aliases so existing code continues to compile smoothly
val MechOrange = IndustrialOrange
val MechOrangeLight = Color(0xFFFF9447)
val MechOrangeDark = IndustrialOrangeHover
val BlueprintBlue = EngineeringBlue
val BlueprintCyan = Color(0xFF0284C7)
val BlueprintGrid = LightCadGrid
val MechNavyDark = DarkBgPrimary
val MechCharcoal = DarkBgSecondary
val MechSurfaceDark = DarkCard
val MechSurfaceVariantDark = Color(0xFF242E37)
val MechWhite = Color(0xFFFFFFFF)
val MechOffWhite = LightBgPrimary
val MechSurfaceLight = LightBgSecondary
val MechBorderLight = LightBorder
val MechGreen = EngineeringGreen
val MechRed = EngineeringRed
val MechAmber = EngineeringAmber
val TextPrimaryDark = DarkTextPrimary
val TextSecondaryDark = DarkTextSecondary
val TextPrimaryLight = LightTextPrimary
val TextSecondaryLight = LightTextSecondary
