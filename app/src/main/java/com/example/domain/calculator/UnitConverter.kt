package com.example.domain.calculator

data class UnitCategory(
    val name: String,
    val units: List<UnitItem>
)

data class UnitItem(
    val name: String,
    val symbol: String,
    val toBaseFactor: Double = 1.0 // Base: Length=m, Mass=kg, Force=N, Pressure=Pa, Power=W, Velocity=m/s, Energy=J
)

object UnitConverter {

    val categories: List<UnitCategory> = listOf(
        UnitCategory(
            name = "Length",
            units = listOf(
                UnitItem("Millimeter", "mm", 0.001),
                UnitItem("Centimeter", "cm", 0.01),
                UnitItem("Meter", "m", 1.0),
                UnitItem("Kilometer", "km", 1000.0),
                UnitItem("Inch", "in", 0.0254),
                UnitItem("Foot", "ft", 0.3048)
            )
        ),
        UnitCategory(
            name = "Mass",
            units = listOf(
                UnitItem("Gram", "g", 0.001),
                UnitItem("Kilogram", "kg", 1.0),
                UnitItem("Tonne (Metric)", "t", 1000.0),
                UnitItem("Pound", "lb", 0.453592)
            )
        ),
        UnitCategory(
            name = "Force",
            units = listOf(
                UnitItem("Newton", "N", 1.0),
                UnitItem("Kilonewton", "kN", 1000.0),
                UnitItem("Kilogram-force", "kgf", 9.80665),
                UnitItem("Pound-force", "lbf", 4.44822)
            )
        ),
        UnitCategory(
            name = "Pressure",
            units = listOf(
                UnitItem("Pascal", "Pa", 1.0),
                UnitItem("Kilopascal", "kPa", 1000.0),
                UnitItem("Megapascal (N/mm²)", "MPa", 1000000.0),
                UnitItem("Bar", "bar", 100000.0),
                UnitItem("psi (lb/in²)", "psi", 6894.76),
                UnitItem("Atmosphere", "atm", 101325.0)
            )
        ),
        UnitCategory(
            name = "Power",
            units = listOf(
                UnitItem("Watt", "W", 1.0),
                UnitItem("Kilowatt", "kW", 1000.0),
                UnitItem("Horsepower (Metric)", "HP", 735.499),
                UnitItem("Horsepower (Imperial)", "bhp", 745.7)
            )
        ),
        UnitCategory(
            name = "Temperature",
            units = listOf(
                UnitItem("Celsius", "°C"),
                UnitItem("Fahrenheit", "°F"),
                UnitItem("Kelvin", "K")
            )
        ),
        UnitCategory(
            name = "Velocity",
            units = listOf(
                UnitItem("Meters per second", "m/s", 1.0),
                UnitItem("Kilometers per hour", "km/h", 0.277778),
                UnitItem("Feet per second", "ft/s", 0.3048),
                UnitItem("Miles per hour", "mph", 0.44704)
            )
        ),
        UnitCategory(
            name = "Energy",
            units = listOf(
                UnitItem("Joule", "J", 1.0),
                UnitItem("Kilojoule", "kJ", 1000.0),
                UnitItem("Calorie", "cal", 4.184),
                UnitItem("Kilocalorie", "kcal", 4184.0),
                UnitItem("Kilowatt-hour", "kWh", 3600000.0)
            )
        )
    )

    fun convert(category: String, fromUnit: String, toUnit: String, value: Double): Double {
        if (fromUnit == toUnit) return value

        if (category == "Temperature") {
            // First convert fromUnit to Celsius
            val celsius = when (fromUnit) {
                "°C" -> value
                "°F" -> (value - 32.0) * (5.0 / 9.0)
                "K" -> value - 273.15
                else -> value
            }
            // Then convert Celsius to toUnit
            return when (toUnit) {
                "°C" -> celsius
                "°F" -> (celsius * (9.0 / 5.0)) + 32.0
                "K" -> celsius + 273.15
                else -> celsius
            }
        }

        val cat = categories.find { it.name == category } ?: return value
        val from = cat.units.find { it.symbol == fromUnit } ?: return value
        val to = cat.units.find { it.symbol == toUnit } ?: return value

        val baseValue = value * from.toBaseFactor
        return baseValue / to.toBaseFactor
    }

    fun convert(category: String, value: Double, fromUnit: String, toUnit: String): Double =
        convert(category, fromUnit, toUnit, value)
}
