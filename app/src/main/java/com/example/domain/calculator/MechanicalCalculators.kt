package com.example.domain.calculator

object MechanicalCalculators {

    /**
     * Calculates Direct Stress in MPa (N/mm²)
     * @param loadKn Applied force in kilonewtons (kN)
     * @param areaMm2 Cross-sectional area in square millimeters (mm²)
     */
    fun directStress(loadKn: Double, areaMm2: Double): Double {
        if (areaMm2 <= 0.0) return 0.0
        return (loadKn * 1000.0) / areaMm2
    }

    /**
     * Calculates Cutting Speed in meters per minute (m/min) for lathe/milling
     * Vc = (π · D · N) / 1000
     * @param diameterMm Workpiece or cutter diameter in mm
     * @param rpm Spindle speed in revolutions per minute (RPM)
     */
    fun cuttingSpeed(diameterMm: Double, rpm: Double): Double {
        return (Math.PI * diameterMm * rpm) / 1000.0
    }

    /**
     * Calculates Spindle RPM from desired Cutting Speed Vc
     * N = (1000 · Vc) / (π · D)
     */
    fun spindleRpm(cuttingSpeedMpm: Double, diameterMm: Double): Double {
        if (diameterMm <= 0.0) return 0.0
        return (1000.0 * cuttingSpeedMpm) / (Math.PI * diameterMm)
    }

    /**
     * Calculates Volumetric Flow Rate / Discharge in m³/s
     * Q = Area · Velocity
     */
    fun pipeDischarge(areaM2: Double, velocityMps: Double): Double {
        return areaM2 * velocityMps
    }
}
