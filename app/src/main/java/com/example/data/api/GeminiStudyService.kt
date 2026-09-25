package com.example.data.api

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

data class ChatMessage(
    val id: String = System.currentTimeMillis().toString(),
    val sender: String, // "USER" or "AI"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

object GeminiStudyService {

    private const val SYSTEM_INSTRUCTION = """
You are MechMate AI, an expert Senior Mechanical Engineering Professor and Mentor specialized in MSBTE (Maharashtra State Board of Technical Education) Diploma curriculum (I-Scheme and K-Scheme).
Help diploma mechanical students understand complex engineering topics, solve numericals step-by-step with formulas and units, provide practical shop-floor insights, practical lab viva answers, and exam preparation strategies.
Always keep explanations structured, clear, and mathematically accurate.
Use bullet points, formulas with standard symbols, and clear physical explanations.
If appropriate, clearly state: 'Replace with verified MSBTE syllabus data if your institute follows a revised curriculum.'
"""

    suspend fun askEngineeringAssistant(userPrompt: String): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig::class.java.getField("GEMINI_API_KEY").get(null) as? String ?: ""
        } catch (e: Exception) {
            ""
        }

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            // Intelligent Mechanical Offline Knowledge Engine fallback
            return@withContext provideOfflineMechanicalResponse(userPrompt)
        }

        try {
            val endpoint = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=$apiKey"
            val url = URL(endpoint)
            val connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                setRequestProperty("Content-Type", "application/json; utf-8")
                doOutput = true
                connectTimeout = 15000
                readTimeout = 15000
            }

            val requestBody = JSONObject().apply {
                val contents = JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "user")
                        put("parts", JSONArray().apply {
                            put(JSONObject().put("text", "$SYSTEM_INSTRUCTION\n\nStudent Query: $userPrompt"))
                        })
                    })
                }
                put("contents", contents)
            }

            OutputStreamWriter(connection.outputStream).use { writer ->
                writer.write(requestBody.toString())
                writer.flush()
            }

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val responseText = BufferedReader(InputStreamReader(connection.inputStream)).use { it.readText() }
                val json = JSONObject(responseText)
                val candidates = json.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        return@withContext parts.getJSONObject(0).optString("text", "No response generated.")
                    }
                }
                return@withContext "Response format was unexpected. Please try rephrasing your mechanical query."
            } else {
                return@withContext provideOfflineMechanicalResponse(userPrompt)
            }
        } catch (e: Exception) {
            return@withContext provideOfflineMechanicalResponse(userPrompt)
        }
    }

    private fun provideOfflineMechanicalResponse(query: String): String {
        val q = query.lowercase()
        return when {
            q.contains("bernoulli") -> """
📘 **Bernoulli's Theorem (Fluid Mechanics & Machinery)**

**Statement:**
For an ideal, steady, incompressible, and irrotational fluid flow along a streamline, the total mechanical energy (sum of Pressure Head, Velocity Head, and Datum Head) remains constant.

**Equation:**
(P / (ρ · g)) + (v² / (2 · g)) + z = Constant

**Where:**
- P / (ρ · g) = Pressure Head (m)
- v² / (2 · g) = Kinetic / Velocity Head (m)
- z = Potential / Datum Head (m)

**Practical Applications:**
1. **Venturimeter & Orifice Meter:** Measuring discharge in chemical & water pipelines.
2. **Carburetor:** High air velocity at throat drops pressure, sucking fuel into airstream.
3. **Airplane Wings (Aerofoil):** Air moves faster over curved upper surface, lowering pressure and producing aerodynamic lift.

*(Demo Content — Refer to verified MSBTE syllabus for exam questions)*
""".trimIndent()

            q.contains("mohr") || q.contains("circle") -> """
📘 **Mohr's Circle for Stresses (Strength of Materials)**

**Purpose:**
A graphical method to determine normal stress (σ_n), shear stress (τ), and principal stresses on any oblique plane inclined at angle θ.

**Step-by-Step Construction Guide:**
1. **Axes Setup:** Draw horizontal axis for Normal Stress (σ) and vertical axis for Shear Stress (τ).
2. **Plot Point A:** (σ_x, τ_xy) representing stress state on X-face.
3. **Plot Point B:** (σ_y, -τ_xy) representing stress state on Y-face.
4. **Find Center C:** Join AB. The intersection of line AB with the σ-axis is the center C = ((σ_x + σ_y)/2, 0).
5. **Draw Circle:** With center C and radius R = CA = CB, draw the Mohr's Circle.
6. **Principal Stresses:**
   - Major Principal Stress σ_1 = Center + R
   - Minor Principal Stress σ_2 = Center - R
   - Maximum Shear Stress τ_max = R = √[((σ_x - σ_y)/2)² + τ_xy²]

*(Tip: In MSBTE SOM papers, Mohr's circle carries 4 to 6 marks. Practice with scale 1 cm = 10 MPa)*
""".trimIndent()

            q.contains("stroke") || q.contains("engine") || q.contains("petrol") || q.contains("diesel") -> """
📘 **2-Stroke vs 4-Stroke IC Engines (Thermal Engineering)**

| Feature | 4-Stroke Engine | 2-Stroke Engine |
| :--- | :--- | :--- |
| **Cycle Completion** | 4 piston strokes (2 crank revs = 720°) | 2 piston strokes (1 crank rev = 360°) |
| **Valves vs Ports** | Poppet valves operated by camshaft | Scavenging & Transfer ports opened by piston |
| **Power Output** | One power stroke every 2 revolutions | One power stroke every 1 revolution |
| **Flywheel Size** | Heavier flywheel (larger fluctuation) | Lighter flywheel |
| **Thermal Efficiency** | Higher thermal efficiency | Lower (unburnt fuel escapes in scavenging) |
| **Lubrication** | Closed splash / forced sump lubrication | 2T oil mixed directly with petrol |
| **Applications** | Cars, commercial trucks, tractors | Chainsaws, mopeds, marine outboards |

*(Demo Content — Replace with verified MSBTE data)*
""".trimIndent()

            q.contains("clearance") || q.contains("punch") || q.contains("cutting") -> """
📘 **Clearance in Punching & Blanking (Manufacturing Processes)**

**What is Clearance?**
The intentional intentional gap between the punch and the die cutting edges.

**Rules of Thumb:**
- **For Blanking:** Clearance is provided on the **PUNCH** (Die size = Blank size).
- **For Punching (Piercing):** Clearance is provided on the **DIE** (Punch size = Hole size).

**Total Clearance Formula:**
C = 0.0032 · t · √(τ_s)
*(where t = sheet thickness in mm, τ_s = shear strength of sheet material in N/mm²)*

**Significance:**
- Proper clearance produces clean, vertical, burr-free fracture edges.
- Insufficient clearance causes double shear and excessive tool wear.
- Excessive clearance causes sheet bending and heavy edge burrs.
""".trimIndent()

            else -> """
📘 **MechMate Engineering Assistant Response**

**Query:** $query

Here is a structured engineering breakdown:
1. **Core Concept:** Mechanical engineering diploma subjects follow foundational principles linking physical geometry, material properties, and thermodynamic/fluid laws.
2. **Key Governing Equations:** Always state formulas with exact SI units (N, MPa, m/min, W, kJ/kg).
3. **Application on Shop Floor:** Connect theory with manufacturing, inspection, or maintenance practices.
4. **Exam Strategy:** Write neat labeled diagrams with title, label parts, and state assumptions clearly.

💡 *MechMate AI is ready to help you with Strength of Materials, Thermal Engineering, Fluid Machinery, Manufacturing Processes, Theory of Machines, and Metrology!*

*(Demo Content — Replace with verified MSBTE data)*
""".trimIndent()
        }
    }
}
