package com.example.viewer3d

import androidx.compose.ui.graphics.Color
import com.example.domain.model.TurbineComponentId
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class Vec3(val x: Float, val y: Float, val z: Float) {
    operator fun plus(o: Vec3) = Vec3(x + o.x, y + o.y, z + o.z)
    operator fun minus(o: Vec3) = Vec3(x - o.x, y - o.y, z - o.z)
    operator fun times(s: Float) = Vec3(x * s, y * s, z * s)
    fun cross(o: Vec3) = Vec3(
        y * o.z - z * o.y,
        z * o.x - x * o.z,
        x * o.y - y * o.x
    )
    fun dot(o: Vec3) = x * o.x + y * o.y + z * o.z
    fun normalized(): Vec3 {
        val len = sqrt(x * x + y * y + z * z)
        return if (len > 1e-6f) Vec3(x / len, y / len, z / len) else Vec3(0f, 1f, 0f)
    }
}

data class MeshQuad(
    val p0: Vec3,
    val p1: Vec3,
    val p2: Vec3,
    val p3: Vec3,
    val baseColor: Color,
    val componentId: TurbineComponentId,
    val isRotating: Boolean = false,
    val isCutawayShell: Boolean = false,
    val alpha: Float = 1f,
    val emissiveBoost: Float = 0f,
    val axialExplodeGroup: Float = 0f // negative = inlet, positive = exhaust, 0 = core
)

data class FlowParticle3D(
    val phase: Float,     // 0..1 along turbine axis
    val angle: Float,     // radians around shaft
    val radialBias: Float // 0..1 between inner hub and outer shroud
)

/**
 * Modular provider interface so future verified GLB/glTF asset packages
 * (e.g., official Siemens SGT-600 CAD mesh) can replace the procedural
 * generic educational model without altering the viewer screen or controls.
 */
interface Turbine3DModelProvider {
    val modelDisplayNameFa: String
    val isGenericEducationalModel: Boolean
    val formatTag: String
    fun buildMesh(): List<MeshQuad>
}

class GenericIndustrialGasTurbine3DProvider : Turbine3DModelProvider {
    override val modelDisplayNameFa: String = "مدل آموزشی سه‌بعدی عمومی توربین گازی"
    override val isGenericEducationalModel: Boolean = true
    override val formatTag: String = "Procedural Mesh • glTF-Ready Architecture"

    override fun buildMesh(): List<MeshQuad> {
        val quads = mutableListOf<MeshQuad>()

        // 1. AIR INTAKE (x: -4.1 to -2.75)
        addCylinderShell(
            quads, x0 = -4.1f, x1 = -3.45f, r0 = 1.48f, r1 = 1.24f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF4A789F), id = TurbineComponentId.AIR_INTAKE,
            isCutaway = true, explode = -1.6f
        )
        addCylinderShell(
            quads, x0 = -3.45f, x1 = -2.75f, r0 = 1.24f, r1 = 1.04f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF5D8BB3), id = TurbineComponentId.AIR_INTAKE,
            isCutaway = true, explode = -1.5f
        )
        // Spinner nose cone
        addCylinderShell(
            quads, x0 = -3.95f, x1 = -2.75f, r0 = 0.05f, r1 = 0.42f,
            segments = 16, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFFBBD4EA), id = TurbineComponentId.AIR_INTAKE,
            isRotating = true, explode = -1.5f
        )
        // Intake guide struts
        for (i in 0 until 6) {
            val a = i * (2.0 * PI / 6.0).toFloat()
            addBladeQuad(
                quads, x = -3.15f, rInner = 0.4f, rOuter = 1.12f,
                angle = a, chord = 0.28f, pitch = 0.25f,
                color = Color(0xFF7FA6C9), id = TurbineComponentId.AIR_INTAKE,
                isRotating = false, explode = -1.5f
            )
        }

        // 2. COMPRESSOR CASING (x: -2.75 to -0.45)
        addCylinderShell(
            quads, x0 = -2.75f, x1 = -0.45f, r0 = 1.08f, r1 = 0.88f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF28588E), id = TurbineComponentId.COMPRESSOR,
            isCutaway = true, alpha = 0.86f, explode = -0.7f
        )
        // Compressor flange rings
        addRingBand(quads, -2.72f, 1.08f, 1.18f, Color(0xFF4284C8), TurbineComponentId.COMPRESSOR, true, -0.7f)
        addRingBand(quads, -0.48f, 0.88f, 0.99f, Color(0xFF3E78BA), TurbineComponentId.COMPRESSOR, true, -0.65f)

        // 3. COMPRESSOR ROTOR (6 visible axial stages, spinning)
        addCylinderShell(
            quads, x0 = -2.78f, x1 = -0.42f, r0 = 0.42f, r1 = 0.56f,
            segments = 16, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF8AA8C7), id = TurbineComponentId.COMPRESSOR_ROTOR,
            isRotating = true, explode = -0.7f
        )
        val compStages = 6
        for (s in 0 until compStages) {
            val t = s / (compStages - 1f)
            val x = -2.55f + t * 1.92f
            val rHub = 0.43f + t * 0.13f
            val rTip = 1.01f - t * 0.17f
            val bladeCount = 14
            for (b in 0 until bladeCount) {
                val a = (b * 2.0 * PI / bladeCount + s * 0.18).toFloat()
                addBladeQuad(
                    quads, x = x, rInner = rHub, rOuter = rTip,
                    angle = a, chord = 0.13f, pitch = 0.42f,
                    color = if (s % 2 == 0) Color(0xFF2FA4FF) else Color(0xFF6BC2FF),
                    id = TurbineComponentId.COMPRESSOR_ROTOR,
                    isRotating = true, emissive = 0.1f, explode = -0.7f
                )
            }
        }

        // 4. COMPRESSOR STATOR VANES (between rotor stages, stationary)
        for (s in 0 until compStages - 1) {
            val t = (s + 0.5f) / (compStages - 1f)
            val x = -2.55f + t * 1.92f
            val rHub = 0.46f + t * 0.12f
            val rTip = 1.00f - t * 0.16f
            val vaneCount = 12
            for (b in 0 until vaneCount) {
                val a = (b * 2.0 * PI / vaneCount + 0.09).toFloat()
                addBladeQuad(
                    quads, x = x, rInner = rHub, rOuter = rTip,
                    angle = a, chord = 0.10f, pitch = -0.35f,
                    color = Color(0xFF1F4F87),
                    id = TurbineComponentId.COMPRESSOR_STATOR,
                    isRotating = false, isCutaway = false, explode = -0.7f
                )
            }
        }

        // 5. COMBUSTION CHAMBER (x: -0.45 to +0.85)
        addCylinderShell(
            quads, x0 = -0.45f, x1 = 0.85f, r0 = 1.08f, r1 = 1.08f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF8C531D), id = TurbineComponentId.COMBUSTION_CHAMBER,
            isCutaway = true, alpha = 0.88f, explode = 0f
        )
        // Glowing annular combustion liner cans
        val flameCans = 8
        for (c in 0 until flameCans) {
            val a = (c * 2.0 * PI / flameCans).toFloat()
            val cy = cos(a) * 0.72f
            val cz = sin(a) * 0.72f
            addSmallTube(
                quads, x0 = -0.25f, x1 = 0.68f, cy = cy, cz = cz, r = 0.21f,
                segments = 8, color = Color(0xFFFF8C24),
                id = TurbineComponentId.COMBUSTION_CHAMBER, emissive = 0.68f, explode = 0f
            )
            // Bright flame core inside each can
            addSmallTube(
                quads, x0 = -0.05f, x1 = 0.56f, cy = cy, cz = cz, r = 0.11f,
                segments = 6, color = Color(0xFFFFE066),
                id = TurbineComponentId.COMBUSTION_CHAMBER, emissive = 0.92f, explode = 0f
            )
        }
        // Central connecting shaft through combustor
        addCylinderShell(
            quads, x0 = -0.45f, x1 = 0.85f, r0 = 0.34f, r1 = 0.34f,
            segments = 14, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF6B7785), id = TurbineComponentId.TURBINE_ROTOR,
            isRotating = true, explode = 0f
        )

        // 6. FUEL INJECTION SYSTEM (manifold ring + injector pipes around x = -0.28)
        addRingBand(quads, -0.34f, 1.12f, 1.24f, Color(0xFFFFC145), TurbineComponentId.FUEL_INJECTION, false, 0f)
        for (c in 0 until 8) {
            val a = (c * 2.0 * PI / 8.0).toFloat()
            addRadialPipe(
                quads, x = -0.30f, r0 = 0.78f, r1 = 1.18f, angle = a, width = 0.06f,
                color = Color(0xFFFFB22E), id = TurbineComponentId.FUEL_INJECTION, explode = 0f
            )
        }
        // Lower fuel supply line connecting toward manifold
        addBoxBeam(quads, -0.60f, -0.24f, -1.48f, -1.16f, -0.10f, 0.10f, Color(0xFFEFA526), TurbineComponentId.FUEL_INJECTION, 0f)
        addBoxBeam(quads, -1.35f, -0.24f, -1.52f, -1.38f, -0.07f, 0.07f, Color(0xFFEFA526), TurbineComponentId.FUEL_INJECTION, 0f)

        // 7. TURBINE SECTION CASING (x: 0.85 to 2.25)
        addCylinderShell(
            quads, x0 = 0.85f, x1 = 2.25f, r0 = 0.94f, r1 = 1.18f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF2B6F52), id = TurbineComponentId.TURBINE_SECTION,
            isCutaway = true, alpha = 0.86f, explode = 0.75f
        )
        addRingBand(quads, 0.88f, 0.94f, 1.06f, Color(0xFF39A96B), TurbineComponentId.TURBINE_SECTION, true, 0.75f)
        addRingBand(quads, 2.22f, 1.18f, 1.29f, Color(0xFF39A96B), TurbineComponentId.TURBINE_SECTION, true, 0.8f)

        // 8. TURBINE ROTOR (central hot shaft + 3 discs)
        addCylinderShell(
            quads, x0 = 0.82f, x1 = 2.30f, r0 = 0.50f, r1 = 0.42f,
            segments = 16, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFFA89070), id = TurbineComponentId.TURBINE_ROTOR,
            isRotating = true, explode = 0.75f
        )

        // 9. TURBINE BLADES (3 expanding stages, spinning golden-amber alloy)
        val turbStages = 3
        for (s in 0 until turbStages) {
            val t = s / (turbStages - 1f)
            val x = 1.08f + t * 0.92f
            val rHub = 0.49f - t * 0.06f
            val rTip = 0.89f + t * 0.21f
            val count = 14
            for (b in 0 until count) {
                val a = (b * 2.0 * PI / count + s * 0.22).toFloat()
                addBladeQuad(
                    quads, x = x, rInner = rHub, rOuter = rTip,
                    angle = a, chord = 0.19f, pitch = -0.45f,
                    color = when (s) {
                        0 -> Color(0xFFFFB84D)
                        1 -> Color(0xFFE7A94B)
                        else -> Color(0xFFC5A86E)
                    },
                    id = TurbineComponentId.TURBINE_BLADES,
                    isRotating = true, emissive = 0.24f - s * 0.06f, explode = 0.75f
                )
            }
        }

        // 10. BEARINGS (Front & Rear pillow-block housings + steel race rings)
        val bearingXs = listOf(-3.00f, 2.52f)
        bearingXs.forEachIndexed { idx, bx ->
            val ex = if (idx == 0) -1.2f else 1.2f
            addRingBand(quads, bx, 0.36f, 0.56f, Color(0xFFCED8E3), TurbineComponentId.BEARINGS, false, ex)
            addBoxBeam(quads, bx - 0.18f, bx + 0.18f, -1.36f, -0.50f, -0.34f, 0.34f, Color(0xFF5D7692), TurbineComponentId.BEARINGS, ex)
            addBoxBeam(quads, bx - 0.26f, bx + 0.26f, -1.52f, -1.32f, -0.52f, 0.52f, Color(0xFF3E5570), TurbineComponentId.BEARINGS, ex)
        }

        // 11. EXHAUST SECTION (x: 2.25 to 3.95)
        addCylinderShell(
            quads, x0 = 2.25f, x1 = 3.95f, r0 = 1.18f, r1 = 1.38f,
            segments = 24, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFF6B5399), id = TurbineComponentId.EXHAUST,
            isCutaway = true, alpha = 0.88f, explode = 1.65f
        )
        // Exhaust inner diffuser cone
        addCylinderShell(
            quads, x0 = 2.28f, x1 = 3.55f, r0 = 0.42f, r1 = 0.06f,
            segments = 14, angleStart = 0.0, angleEnd = 2.0 * PI,
            color = Color(0xFFD9643A), id = TurbineComponentId.EXHAUST,
            isRotating = false, emissive = 0.2f, explode = 1.65f
        )

        // 12. LUBRICATION SYSTEM (Skid tank + filter drum + oil return/feed lines)
        addSmallTube(
            quads, x0 = 0.10f, x1 = 1.25f, cy = -1.68f, cz = 0.0f, r = 0.34f,
            segments = 12, color = Color(0xFF20C4D4),
            id = TurbineComponentId.LUBRICATION, emissive = 0.12f, explode = 0f
        )
        // Vertical filter canister beside oil tank
        addBoxBeam(quads, -0.30f, 0.04f, -1.96f, -1.34f, -0.22f, 0.22f, Color(0xFF2FA1BA), TurbineComponentId.LUBRICATION, 0f)
        // Oil line forward to front bearing
        addBoxBeam(quads, -2.96f, 0.10f, -1.62f, -1.50f, -0.07f, 0.07f, Color(0xFF20D5E5), TurbineComponentId.LUBRICATION, 0f)
        // Oil line aft to rear bearing
        addBoxBeam(quads, 1.25f, 2.52f, -1.62f, -1.50f, -0.07f, 0.07f, Color(0xFF20D5E5), TurbineComponentId.LUBRICATION, 0f)

        return quads
    }

    private fun addCylinderShell(
        quads: MutableList<MeshQuad>,
        x0: Float, x1: Float,
        r0: Float, r1: Float,
        segments: Int,
        angleStart: Double, angleEnd: Double,
        color: Color,
        id: TurbineComponentId,
        isRotating: Boolean = false,
        isCutaway: Boolean = false,
        alpha: Float = 1f,
        emissive: Float = 0f,
        explode: Float = 0f
    ) {
        val step = (angleEnd - angleStart) / segments
        for (i in 0 until segments) {
            val a0 = (angleStart + i * step).toFloat()
            val a1 = (angleStart + (i + 1) * step).toFloat()
            // Leave front-facing top quadrant open in cutaway mode
            val midAngle = ((a0 + a1) * 0.5f).toDouble()
            val normalizedAngle = ((midAngle % (2 * PI)) + 2 * PI) % (2 * PI)
            val cutSlot = isCutaway && (normalizedAngle in 0.20..1.95)
            val shade = if (i % 2 == 0) color else color.copy(
                red = (color.red * 0.92f).coerceIn(0f, 1f),
                green = (color.green * 0.92f).coerceIn(0f, 1f),
                blue = (color.blue * 0.92f).coerceIn(0f, 1f)
            )
            quads.add(
                MeshQuad(
                    p0 = Vec3(x0, cos(a0) * r0, sin(a0) * r0),
                    p1 = Vec3(x1, cos(a0) * r1, sin(a0) * r1),
                    p2 = Vec3(x1, cos(a1) * r1, sin(a1) * r1),
                    p3 = Vec3(x0, cos(a1) * r0, sin(a1) * r0),
                    baseColor = shade,
                    componentId = id,
                    isRotating = isRotating,
                    isCutawayShell = cutSlot,
                    alpha = alpha,
                    emissiveBoost = emissive,
                    axialExplodeGroup = explode
                )
            )
        }
    }

    private fun addRingBand(
        quads: MutableList<MeshQuad>,
        x: Float, rInner: Float, rOuter: Float,
        color: Color, id: TurbineComponentId,
        isCutaway: Boolean, explode: Float
    ) {
        val segs = 20
        val step = 2.0 * PI / segs
        for (i in 0 until segs) {
            val a0 = (i * step).toFloat()
            val a1 = ((i + 1) * step).toFloat()
            val mid = ((a0 + a1) * 0.5f).toDouble()
            val cutSlot = isCutaway && (mid in 0.20..1.95)
            quads.add(
                MeshQuad(
                    p0 = Vec3(x, cos(a0) * rInner, sin(a0) * rInner),
                    p1 = Vec3(x, cos(a0) * rOuter, sin(a0) * rOuter),
                    p2 = Vec3(x, cos(a1) * rOuter, sin(a1) * rOuter),
                    p3 = Vec3(x, cos(a1) * rInner, sin(a1) * rInner),
                    baseColor = color,
                    componentId = id,
                    isCutawayShell = cutSlot,
                    axialExplodeGroup = explode
                )
            )
        }
    }

    private fun addBladeQuad(
        quads: MutableList<MeshQuad>,
        x: Float, rInner: Float, rOuter: Float,
        angle: Float, chord: Float, pitch: Float,
        color: Color, id: TurbineComponentId,
        isRotating: Boolean, isCutaway: Boolean = false,
        emissive: Float = 0f, explode: Float = 0f
    ) {
        val ca = cos(angle)
        val sa = sin(angle)
        val tx = -sa * pitch * chord
        val ty = ca * pitch * chord
        val p0 = Vec3(x - chord * 0.5f, ca * rInner, sa * rInner)
        val p1 = Vec3(x - chord * 0.5f, ca * rOuter, sa * rOuter)
        val p2 = Vec3(x + chord * 0.5f, ca * rOuter + tx * 0.6f, sa * rOuter + ty * 0.6f)
        val p3 = Vec3(x + chord * 0.5f, ca * rInner + tx * 0.3f, sa * rInner + ty * 0.3f)
        quads.add(
            MeshQuad(
                p0 = p0, p1 = p1, p2 = p2, p3 = p3,
                baseColor = color, componentId = id,
                isRotating = isRotating, isCutawayShell = isCutaway,
                emissiveBoost = emissive, axialExplodeGroup = explode
            )
        )
    }

    private fun addSmallTube(
        quads: MutableList<MeshQuad>,
        x0: Float, x1: Float, cy: Float, cz: Float, r: Float,
        segments: Int, color: Color, id: TurbineComponentId,
        emissive: Float = 0f, explode: Float = 0f
    ) {
        val step = 2.0 * PI / segments
        for (i in 0 until segments) {
            val a0 = (i * step).toFloat()
            val a1 = ((i + 1) * step).toFloat()
            quads.add(
                MeshQuad(
                    p0 = Vec3(x0, cy + cos(a0) * r, cz + sin(a0) * r),
                    p1 = Vec3(x1, cy + cos(a0) * r, cz + sin(a0) * r),
                    p2 = Vec3(x1, cy + cos(a1) * r, cz + sin(a1) * r),
                    p3 = Vec3(x0, cy + cos(a1) * r, cz + sin(a1) * r),
                    baseColor = color, componentId = id,
                    emissiveBoost = emissive, axialExplodeGroup = explode
                )
            )
        }
    }

    private fun addRadialPipe(
        quads: MutableList<MeshQuad>,
        x: Float, r0: Float, r1: Float, angle: Float, width: Float,
        color: Color, id: TurbineComponentId, explode: Float
    ) {
        val ca = cos(angle)
        val sa = sin(angle)
        quads.add(
            MeshQuad(
                p0 = Vec3(x - width, ca * r0, sa * r0),
                p1 = Vec3(x - width, ca * r1, sa * r1),
                p2 = Vec3(x + width, ca * r1, sa * r1),
                p3 = Vec3(x + width, ca * r0, sa * r0),
                baseColor = color, componentId = id,
                axialExplodeGroup = explode
            )
        )
    }

    private fun addBoxBeam(
        quads: MutableList<MeshQuad>,
        x0: Float, x1: Float, y0: Float, y1: Float, z0: Float, z1: Float,
        color: Color, id: TurbineComponentId, explode: Float
    ) {
        val v000 = Vec3(x0, y0, z0)
        val v001 = Vec3(x0, y0, z1)
        val v010 = Vec3(x0, y1, z0)
        val v011 = Vec3(x0, y1, z1)
        val v100 = Vec3(x1, y0, z0)
        val v101 = Vec3(x1, y0, z1)
        val v110 = Vec3(x1, y1, z0)
        val v111 = Vec3(x1, y1, z1)
        quads.add(MeshQuad(v001, v101, v111, v011, color, id, axialExplodeGroup = explode))
        quads.add(MeshQuad(v100, v000, v010, v110, color, id, axialExplodeGroup = explode))
        quads.add(MeshQuad(v011, v111, v110, v010, color, id, axialExplodeGroup = explode))
        quads.add(MeshQuad(v000, v100, v101, v001, color, id, axialExplodeGroup = explode))
        quads.add(MeshQuad(v000, v001, v011, v010, color, id, axialExplodeGroup = explode))
        quads.add(MeshQuad(v101, v100, v110, v111, color, id, axialExplodeGroup = explode))
    }
}

fun buildInitialFlowParticles(count: Int = 96): List<FlowParticle3D> = List(count) { i ->
    FlowParticle3D(
        phase = (i.toFloat() / count),
        angle = (i * 2.39996f), // golden angle spiral distribution
        radialBias = 0.25f + (i % 7) * 0.1f
    )
}
