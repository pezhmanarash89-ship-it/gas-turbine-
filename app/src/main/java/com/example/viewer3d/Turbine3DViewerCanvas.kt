package com.example.viewer3d

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import com.example.domain.model.TurbineComponentId
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

data class CameraState3D(
    val yaw: Float = -0.36f,
    val pitch: Float = 0.24f,
    val zoom: Float = 1.0f,
    val panX: Float = 0f,
    val panY: Float = 0f
)

private class HitCache3D {
    var hitMap: Map<TurbineComponentId, Offset> = emptyMap()
    var quadCenters: List<Pair<TurbineComponentId, Offset>> = emptyList()
}

private data class ProjectedQuad(
    val depth: Float,
    val s0: Offset,
    val s1: Offset,
    val s2: Offset,
    val s3: Offset,
    val fill: Color,
    val stroke: Color?,
    val componentId: TurbineComponentId,
    val center: Offset
)

@Composable
fun Turbine3DViewerCanvas(
    camera: CameraState3D,
    onCameraChange: (CameraState3D) -> Unit,
    selectedComponent: TurbineComponentId?,
    onComponentTapped: (TurbineComponentId) -> Unit,
    hiddenComponents: Set<TurbineComponentId>,
    cutawayEnabled: Boolean,
    showFlowAnimation: Boolean,
    isPlaying: Boolean,
    animationSpeed: Float,
    explodeFactor: Float,
    showComponentPins: Boolean,
    activeStageHighlight: Int?, // 0=inlet, 1=comp, 2=comb, 3=turb, 4=exhaust
    modelProvider: Turbine3DModelProvider = remember { GenericIndustrialGasTurbine3DProvider() },
    modifier: Modifier = Modifier
) {
    val mesh = remember(modelProvider) { modelProvider.buildMesh() }
    val particles = remember { buildInitialFlowParticles(110) }

    var rotorAngle by remember { mutableFloatStateOf(0f) }
    var flowProgress by remember { mutableFloatStateOf(0f) }
    val hitCache = remember { HitCache3D() }

    LaunchedEffect(isPlaying, animationSpeed) {
        if (!isPlaying) return@LaunchedEffect
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                if (lastNanos != 0L) {
                    val dt = ((nanos - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    rotorAngle = (rotorAngle + dt * 2.2f * animationSpeed) % (2f * PI.toFloat())
                    flowProgress = (flowProgress + dt * 0.48f * animationSpeed) % 1f
                }
                lastNanos = nanos
            }
        }
    }

    val lightDir = remember { Vec3(-0.45f, 0.72f, 0.52f).normalized() }
    val rimLight = remember { Vec3(0.65f, -0.35f, 0.65f).normalized() }

    val latestCamera = remember { mutableStateOf(camera) }
    latestCamera.value = camera

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF0E2948), Color(0xFF071426), Color(0xFF040B16))
                )
            )
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoomChange, _ ->
                    val curr = latestCamera.value
                    val nextZoom = (curr.zoom * zoomChange).coerceIn(0.55f, 2.6f)
                    if (abs(zoomChange - 1f) > 0.01f) {
                        onCameraChange(curr.copy(zoom = nextZoom))
                    } else {
                        val nextYaw = curr.yaw + pan.x * 0.008f
                        val nextPitch = (curr.pitch - pan.y * 0.007f).coerceIn(-1.15f, 1.15f)
                        onCameraChange(curr.copy(yaw = nextYaw, pitch = nextPitch, zoom = nextZoom))
                    }
                }
            }
            .pointerInput(Unit) {
                detectTapGestures { tap ->
                    // Pick nearest visible component anchor or projected quad center
                    var bestId: TurbineComponentId? = null
                    var bestDist = 82f
                    hitCache.hitMap.forEach { (id, pt) ->
                        val d = hypot(tap.x - pt.x, tap.y - pt.y)
                        if (d < bestDist) {
                            bestDist = d
                            bestId = id
                        }
                    }
                    if (bestId == null) {
                        var bestQDist = 64f
                        hitCache.quadCenters.forEach { (id, pt) ->
                            val d = hypot(tap.x - pt.x, tap.y - pt.y)
                            if (d < bestQDist) {
                                bestQDist = d
                                bestId = id
                            }
                        }
                    }
                    bestId?.let { onComponentTapped(it) }
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f + camera.panX
        val cy = h * 0.5f + camera.panY
        val baseScale = min(w, h * 1.45f) * 0.14f * camera.zoom
        val camDist = 9.5f

        val cosY = cos(camera.yaw)
        val sinY = sin(camera.yaw)
        val cosP = cos(camera.pitch)
        val sinP = sin(camera.pitch)
        val cosR = cos(rotorAngle)
        val sinR = sin(rotorAngle)

        fun transformAndProject(v: Vec3): Pair<Offset, Float> {
            val x1 = v.x * cosY + v.z * sinY
            val z1 = -v.x * sinY + v.z * cosY
            val y2 = v.y * cosP - z1 * sinP
            val z2 = v.y * sinP + z1 * cosP
            val zPersp = (camDist - z2).coerceAtLeast(1.5f)
            val s = baseScale * (camDist / zPersp)
            return Offset(cx + x1 * s, cy - y2 * s) to z2
        }

        fun transformOnly(v: Vec3): Vec3 {
            val x1 = v.x * cosY + v.z * sinY
            val z1 = -v.x * sinY + v.z * cosY
            val y2 = v.y * cosP - z1 * sinP
            val z2 = v.y * sinP + z1 * cosP
            return Vec3(x1, y2, z2)
        }

        // Draw subtle engineering blueprint floor grid in 3D space
        val gridY = -2.15f
        for (gx in -5..5) {
            val (a, _) = transformAndProject(Vec3(gx.toFloat(), gridY, -3.5f))
            val (b, _) = transformAndProject(Vec3(gx.toFloat(), gridY, 3.5f))
            drawLine(Color(0xFF168BFF).copy(alpha = 0.12f), a, b, strokeWidth = 1f)
        }
        for (gz in -3..3) {
            val (a, _) = transformAndProject(Vec3(-5f, gridY, gz.toFloat()))
            val (b, _) = transformAndProject(Vec3(5f, gridY, gz.toFloat()))
            drawLine(Color(0xFF168BFF).copy(alpha = 0.12f), a, b, strokeWidth = 1f)
        }

        // Project visible quads
        val projected = ArrayList<ProjectedQuad>(mesh.size)
        val stageHighlightComp = when (activeStageHighlight) {
            0 -> setOf(TurbineComponentId.AIR_INTAKE)
            1 -> setOf(TurbineComponentId.COMPRESSOR, TurbineComponentId.COMPRESSOR_ROTOR, TurbineComponentId.COMPRESSOR_STATOR)
            2 -> setOf(TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.FUEL_INJECTION)
            3 -> setOf(TurbineComponentId.TURBINE_SECTION, TurbineComponentId.TURBINE_ROTOR, TurbineComponentId.TURBINE_BLADES)
            4 -> setOf(TurbineComponentId.EXHAUST)
            else -> null
        }

        for (q in mesh) {
            if (q.componentId in hiddenComponents) continue
            if (cutawayEnabled && q.isCutawayShell) continue

            val exOff = q.axialExplodeGroup * explodeFactor * 0.9f
            fun applyMotion(v: Vec3): Vec3 {
                val base = if (q.isRotating) {
                    Vec3(v.x + exOff, v.y * cosR - v.z * sinR, v.y * sinR + v.z * cosR)
                } else {
                    Vec3(v.x + exOff, v.y, v.z)
                }
                return base
            }

            val v0 = applyMotion(q.p0)
            val v1 = applyMotion(q.p1)
            val v2 = applyMotion(q.p2)
            val v3 = applyMotion(q.p3)

            val t0 = transformOnly(v0)
            val t1 = transformOnly(v1)
            val t2 = transformOnly(v2)
            val t3 = transformOnly(v3)
            val avgZ = (t0.z + t1.z + t2.z + t3.z) * 0.25f

            val normal = (t1 - t0).cross(t2 - t0).normalized()
            val nDotL = abs(normal.dot(lightDir))
            val nDotRim = abs(normal.dot(rimLight))

            val isSelected = selectedComponent == q.componentId ||
                (stageHighlightComp != null && q.componentId in stageHighlightComp)
            val isDimmed = (selectedComponent != null && selectedComponent != q.componentId) ||
                (stageHighlightComp != null && q.componentId !in stageHighlightComp)

            val lighting = (0.34f + nDotL * 0.56f + nDotRim * 0.22f + q.emissiveBoost).coerceIn(0.25f, 1.35f)
            val effectiveAlpha = when {
                isSelected -> 1f
                isDimmed -> (q.alpha * 0.28f).coerceAtLeast(0.14f)
                else -> q.alpha
            }

            val r = (q.baseColor.red * lighting + if (isSelected) 0.14f else 0f).coerceIn(0f, 1f)
            val g = (q.baseColor.green * lighting + if (isSelected) 0.16f else 0f).coerceIn(0f, 1f)
            val b = (q.baseColor.blue * lighting + if (isSelected) 0.22f else 0f).coerceIn(0f, 1f)

            val fillColor = Color(r, g, b, effectiveAlpha)
            val strokeColor = if (isSelected) {
                Color(0xFF20D5E5).copy(alpha = 0.6f)
            } else if (q.isRotating) {
                null
            } else {
                Color(0xFF0A1B30).copy(alpha = if (isDimmed) 0.08f else 0.22f)
            }

            fun proj(t: Vec3): Offset {
                val zPersp = (camDist - t.z).coerceAtLeast(1.5f)
                val s = baseScale * (camDist / zPersp)
                return Offset(cx + t.x * s, cy - t.y * s)
            }

            val s0 = proj(t0)
            val s1 = proj(t1)
            val s2 = proj(t2)
            val s3 = proj(t3)
            val center = Offset((s0.x + s1.x + s2.x + s3.x) * 0.25f, (s0.y + s1.y + s2.y + s3.y) * 0.25f)

            projected.add(
                ProjectedQuad(avgZ, s0, s1, s2, s3, fillColor, strokeColor, q.componentId, center)
            )
        }

        // Painter's depth sort (back to front)
        projected.sortBy { it.depth }

        val quadPath = Path()
        for (pq in projected) {
            quadPath.reset()
            quadPath.moveTo(pq.s0.x, pq.s0.y)
            quadPath.lineTo(pq.s1.x, pq.s1.y)
            quadPath.lineTo(pq.s2.x, pq.s2.y)
            quadPath.lineTo(pq.s3.x, pq.s3.y)
            quadPath.close()
            drawPath(quadPath, color = pq.fill)
            pq.stroke?.let {
                drawPath(quadPath, color = it, style = Stroke(width = 0.9f))
            }
        }

        // Animated 3D Brayton cycle airflow & hot gas particles
        if (showFlowAnimation) {
            for (p in particles) {
                val u = (p.phase + flowProgress) % 1f
                val x = -4.9f + u * 9.8f
                val radius = when {
                    u < 0.20f -> 0.55f + p.radialBias * 0.65f
                    u < 0.45f -> 0.55f + (1f - (u - 0.20f) / 0.25f) * 0.42f * p.radialBias
                    u < 0.60f -> 0.68f + sin(u * 30f) * 0.08f
                    u < 0.80f -> 0.62f + ((u - 0.60f) / 0.20f) * 0.40f * p.radialBias
                    else -> 0.60f + p.radialBias * 0.85f
                }
                val swirlRate = if (u in 0.18f..0.82f) 14f else 2.2f
                val ang = p.angle + u * swirlRate
                val vHead = Vec3(x, cos(ang) * radius, sin(ang) * radius)
                val xTail = x - 0.36f
                val vTail = Vec3(xTail, cos(ang - 0.15f) * radius, sin(ang - 0.15f) * radius)
                val (sHead, _) = transformAndProject(vHead)
                val (sTail, _) = transformAndProject(vTail)

                val pColor = when {
                    u < 0.22f -> Color(0xFF42D6FF) // Cold intake air
                    u < 0.46f -> Color(0xFF1A8BFF) // Compressed air
                    u < 0.61f -> Color(0xFFFFAE2B) // Combusting flame
                    u < 0.82f -> Color(0xFFFF7A26) // Expanding hot gas
                    else -> Color(0xFFFF4632)      // Exhaust plume
                }

                drawLine(
                    color = pColor.copy(alpha = 0.82f),
                    start = sTail,
                    end = sHead,
                    strokeWidth = if (u in 0.46f..0.64f) 3.8f else 2.6f,
                    cap = StrokeCap.Round
                )
                drawCircle(
                    color = pColor,
                    radius = if (u in 0.46f..0.64f) 3.4f else 2.4f,
                    center = sHead
                )
            }
        }

        // Compute component pin positions in 3D for tapping & optional callout dots
        val pins = mutableMapOf<TurbineComponentId, Offset>()
        val anchors = mapOf(
            TurbineComponentId.AIR_INTAKE to Vec3(-3.4f - explodeFactor * 1.3f, 1.32f, 0.2f),
            TurbineComponentId.COMPRESSOR to Vec3(-1.7f - explodeFactor * 0.6f, 1.15f, 0.3f),
            TurbineComponentId.COMPRESSOR_ROTOR to Vec3(-1.3f - explodeFactor * 0.6f, 0.65f, 0.7f),
            TurbineComponentId.COMPRESSOR_STATOR to Vec3(-2.1f - explodeFactor * 0.6f, 0.78f, 0.5f),
            TurbineComponentId.COMBUSTION_CHAMBER to Vec3(0.2f, 1.15f, 0.3f),
            TurbineComponentId.FUEL_INJECTION to Vec3(-0.3f, -1.25f, 0.3f),
            TurbineComponentId.TURBINE_SECTION to Vec3(1.55f + explodeFactor * 0.65f, 1.25f, 0.3f),
            TurbineComponentId.TURBINE_ROTOR to Vec3(1.2f + explodeFactor * 0.65f, 0.55f, 0.65f),
            TurbineComponentId.TURBINE_BLADES to Vec3(1.85f + explodeFactor * 0.65f, 0.85f, 0.5f),
            TurbineComponentId.BEARINGS to Vec3(-3.0f - explodeFactor * 1.0f, -1.15f, 0.4f),
            TurbineComponentId.EXHAUST to Vec3(3.3f + explodeFactor * 1.45f, 1.28f, 0.2f),
            TurbineComponentId.LUBRICATION to Vec3(0.68f, -1.68f, 0.36f)
        )
        anchors.forEach { (id, v) ->
            if (id !in hiddenComponents) {
                val (pt, _) = transformAndProject(v)
                pins[id] = pt
                if (showComponentPins) {
                    val isSel = selectedComponent == id
                    val pinColor = when (id.group) {
                        "cold" -> Color(0xFF20D5E5)
                        "hot" -> Color(0xFFFF9B38)
                        "aux" -> Color(0xFFFFC145)
                        else -> Color(0xFF66D19E)
                    }
                    drawCircle(
                        color = pinColor.copy(alpha = if (isSel) 0.45f else 0.22f),
                        radius = if (isSel) 18f else 11f,
                        center = pt
                    )
                    drawCircle(
                        color = if (isSel) Color.White else pinColor,
                        radius = if (isSel) 7f else 5f,
                        center = pt
                    )
                }
            }
        }
        hitCache.hitMap = pins
        hitCache.quadCenters = projected.filterIndexed { idx, _ -> idx % 6 == 0 }.map { it.componentId to it.center }

        // Axis direction arrows (cold intake left, hot exhaust right)
        val (inTail, _) = transformAndProject(Vec3(-5.1f - explodeFactor * 1.2f, 0f, 0f))
        val (inHead, _) = transformAndProject(Vec3(-4.2f - explodeFactor * 1.2f, 0f, 0f))
        drawLine(Color(0xFF20D5E5), inTail, inHead, strokeWidth = 5f, cap = StrokeCap.Round)
        drawCircle(Color(0xFF20D5E5), radius = 6f, center = inHead)

        val (exTail, _) = transformAndProject(Vec3(4.1f + explodeFactor * 1.2f, 0f, 0f))
        val (exHead, _) = transformAndProject(Vec3(5.0f + explodeFactor * 1.2f, 0f, 0f))
        drawLine(Color(0xFFFF5A36), exTail, exHead, strokeWidth = 5f, cap = StrokeCap.Round)
        drawCircle(Color(0xFFFF5A36), radius = 6f, center = exHead)
    }
}
