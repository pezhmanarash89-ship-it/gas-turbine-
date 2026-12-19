package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.AuxSystemType
import com.example.domain.model.SimulatorOutputs
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.viewmodel.SimTrendPoint

@Composable
fun AuxiliarySchematicCanvas(
    type: AuxSystemType,
    modifier: Modifier = Modifier
) {
    val extra = LocalTurbineColors.current
    val measurer = rememberTextMeasurer()
    val transition = rememberInfiniteTransition(label = "auxFlow")
    val flowPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 48f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flowDash"
    )

    val nodes: List<Pair<String, Color>> = when (type) {
        AuxSystemType.LUBRICATION -> listOf(
            "مخزن" to Color(0xFF20D5E5),
            "پمپ‌ها" to Color(0xFF168BFF),
            "کولر" to Color(0xFF38C976),
            "فیلتر" to Color(0xFFFF9B38),
            "یاتاقان" to Color(0xFF8C5BFF)
        )
        AuxSystemType.FUEL -> listOf(
            "تأمین" to Color(0xFFFFB240),
            "اسکرابر" to Color(0xFF20D5E5),
            "قطع ESD" to Color(0xFFFF5656),
            "شیر کنترل" to Color(0xFF168BFF),
            "نازل‌ها" to Color(0xFFFF8C24)
        )
        AuxSystemType.STARTING -> listOf(
            "روغن‌کاری" to Color(0xFF20D5E5),
            "استارت" to Color(0xFF168BFF),
            "پرج هوا" to Color(0xFF38C976),
            "جرقه‌زنی" to Color(0xFFFF9B38),
            "دور پایدار" to Color(0xFF8C5BFF)
        )
        AuxSystemType.COOLING -> listOf(
            "کمپرسور" to Color(0xFF1B57A6),
            "هوای خنک" to Color(0xFF20D5E5),
            "دیسک/پره" to Color(0xFFFF9B38),
            "یاتاقان" to Color(0xFF38C976),
            "تخلیه" to Color(0xFF8C5BFF)
        )
        AuxSystemType.CONTROL_PROTECTION -> listOf(
            "سنسورها" to Color(0xFF20D5E5),
            "2oo3 رأی" to Color(0xFF168BFF),
            "کنترلر" to Color(0xFF38C976),
            "آلارم" to Color(0xFFFF9B38),
            "تریپ ایمن" to Color(0xFFFF5656)
        )
    }

    val pipeColor = when (type) {
        AuxSystemType.LUBRICATION -> Color(0xFF20D5E5)
        AuxSystemType.FUEL -> Color(0xFFFF9B38)
        AuxSystemType.STARTING -> Color(0xFF168BFF)
        AuxSystemType.COOLING -> Color(0xFF38C976)
        AuxSystemType.CONTROL_PROTECTION -> Color(0xFF9C72FF)
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF061221))
            .border(1.dp, extra.border, RoundedCornerShape(16.dp))
    ) {
        val w = size.width
        val h = size.height
        val padX = 24.dp.toPx()
        val usableW = w - padX * 2f
        val nodeW = (usableW / nodes.size) * 0.78f
        val nodeH = 44.dp.toPx()
        val cy = h * 0.42f

        // Background engineering grid
        val gStep = 22.dp.toPx()
        var gx = 0f
        while (gx < w) {
            drawLine(Color(0xFF168BFF).copy(alpha = 0.08f), Offset(gx, 0f), Offset(gx, h), 1f)
            gx += gStep
        }

        // Animated connecting pipe line (LTR schematic flow)
        drawLine(
            color = pipeColor.copy(alpha = 0.35f),
            start = Offset(padX + nodeW * 0.5f, cy),
            end = Offset(w - padX - nodeW * 0.5f, cy),
            strokeWidth = 6f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = pipeColor,
            start = Offset(padX + nodeW * 0.5f, cy),
            end = Offset(w - padX - nodeW * 0.5f, cy),
            strokeWidth = 3f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), -flowPhase)
        )

        // Return loop for lubrication and control feedback
        if (type == AuxSystemType.LUBRICATION || type == AuxSystemType.CONTROL_PROTECTION) {
            val retY = h * 0.79f
            val xStart = w - padX - nodeW * 0.5f
            val xEnd = padX + nodeW * 0.5f
            val retPath = Path().apply {
                moveTo(xStart, cy + nodeH * 0.5f)
                lineTo(xStart, retY)
                lineTo(xEnd, retY)
                lineTo(xEnd, cy + nodeH * 0.5f)
            }
            drawPath(
                retPath,
                color = pipeColor.copy(alpha = 0.65f),
                style = Stroke(
                    width = 2.5f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), -flowPhase)
                )
            )
            val labelTxt = if (type == AuxSystemType.LUBRICATION) "برگشت ثقلی روغن (Return)" else "فیدبک کنترلی (Feedback)"
            val layout = measurer.measure(
                labelTxt,
                TextStyle(fontSize = 9.sp, color = Color(0xFFA8B8CB), fontFamily = JetBrainsMonoFontFamily)
            )
            drawText(layout, topLeft = Offset((w - layout.size.width) * 0.5f, retY + 4.dp.toPx()))
        }

        // Draw schematic nodes
        nodes.forEachIndexed { idx, (label, color) ->
            val fraction = idx.toFloat() / (nodes.size - 1)
            val cx = padX + nodeW * 0.5f + fraction * (usableW - nodeW)
            val topLeft = Offset(cx - nodeW * 0.5f, cy - nodeH * 0.5f)
            drawRoundRect(
                color = color.copy(alpha = 0.18f),
                topLeft = topLeft,
                size = Size(nodeW, nodeH),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
            )
            drawRoundRect(
                color = color,
                topLeft = topLeft,
                size = Size(nodeW, nodeH),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                style = Stroke(width = 1.6.dp.toPx())
            )
            val textRes = measurer.measure(
                label,
                TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
            )
            drawText(
                textRes,
                topLeft = Offset(cx - textRes.size.width * 0.5f, cy - textRes.size.height * 0.5f)
            )
        }
    }
}

@Composable
fun BraytonCycleDiagramCanvas(
    outputs: SimulatorOutputs,
    ambientTempC: Float,
    modifier: Modifier = Modifier
) {
    val measurer = rememberTextMeasurer()
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF061221))
            .border(1.dp, LocalTurbineColors.current.border, RoundedCornerShape(16.dp))
    ) {
        val w = size.width
        val h = size.height
        val left = 42.dp.toPx()
        val right = w - 22.dp.toPx()
        val top = 22.dp.toPx()
        val bottom = h - 30.dp.toPx()
        val plotW = right - left
        val plotH = bottom - top

        // Axes
        drawLine(Color(0xFF47698F), Offset(left, top), Offset(left, bottom), 2f)
        drawLine(Color(0xFF47698F), Offset(left, bottom), Offset(right, bottom), 2f)

        val tLabel = measurer.measure("T (°C)", TextStyle(fontSize = 9.sp, color = Color(0xFFA8B8CB), fontFamily = JetBrainsMonoFontFamily))
        drawText(tLabel, topLeft = Offset(6.dp.toPx(), top))
        val sLabel = measurer.measure("Entropy (s) →", TextStyle(fontSize = 9.sp, color = Color(0xFFA8B8CB), fontFamily = JetBrainsMonoFontFamily))
        drawText(sLabel, topLeft = Offset(right - sLabel.size.width, bottom + 6.dp.toPx()))

        // Map conceptual temperatures to normalized Y
        val maxT = 1350f
        fun yFor(tempC: Float): Float = bottom - (tempC.coerceIn(0f, maxT) / maxT) * plotH
        val p1 = Offset(left + plotW * 0.14f, yFor(ambientTempC + 20f))
        val p2 = Offset(left + plotW * 0.24f, yFor(outputs.compressorDischargeTempC))
        val t3Approx = (outputs.exhaustTempC + 460f + outputs.pressureRatio * 12f).coerceIn(outputs.compressorDischargeTempC + 240f, 1320f)
        val p3 = Offset(left + plotW * 0.72f, yFor(t3Approx))
        val p4 = Offset(left + plotW * 0.84f, yFor(outputs.exhaustTempC))

        // Filled cycle area
        val fillPath = Path().apply {
            moveTo(p1.x, p1.y)
            lineTo(p2.x, p2.y)
            quadraticTo(left + plotW * 0.48f, (p2.y + p3.y) * 0.5f - 10f, p3.x, p3.y)
            lineTo(p4.x, p4.y)
            quadraticTo(left + plotW * 0.5f, (p1.y + p4.y) * 0.5f + 12f, p1.x, p1.y)
            close()
        }
        drawPath(
            fillPath,
            brush = Brush.horizontalGradient(
                colors = listOf(Color(0xFF168BFF).copy(alpha = 0.24f), Color(0xFFFF9B38).copy(alpha = 0.24f))
            )
        )

        // Stage colored lines
        drawLine(Color(0xFF168BFF), p1, p2, 4f, StrokeCap.Round)
        drawLine(Color(0xFFFF9B38), p2, p3, 4f, StrokeCap.Round)
        drawLine(Color(0xFF38C976), p3, p4, 4f, StrokeCap.Round)
        drawLine(
            Color(0xFF8C5BFF), p4, p1, 3f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
        )

        // Points & Labels
        val pts = listOf(
            Triple(p1, "1", Color(0xFF20D5E5)),
            Triple(p2, "2 (${outputs.compressorDischargeTempC.toInt()}°)", Color(0xFF168BFF)),
            Triple(p3, "3", Color(0xFFFF9B38)),
            Triple(p4, "4 (${outputs.exhaustTempC.toInt()}°)", Color(0xFFFF5A36))
        )
        pts.forEach { (pt, lbl, col) ->
            drawCircle(col, radius = 6f, center = pt)
            val m = measurer.measure(lbl, TextStyle(fontSize = 9.sp, fontWeight = FontWeight.Bold, color = col, fontFamily = JetBrainsMonoFontFamily))
            drawText(m, topLeft = Offset((pt.x - m.size.width * 0.3f).coerceIn(left, right - m.size.width), (pt.y - 18.dp.toPx()).coerceAtLeast(4f)))
        }
    }
}

@Composable
fun SimulatorTrendCanvas(
    history: List<SimTrendPoint>,
    modifier: Modifier = Modifier
) {
    val measurer = rememberTextMeasurer()
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(132.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF061221))
            .border(1.dp, LocalTurbineColors.current.border, RoundedCornerShape(16.dp))
    ) {
        if (history.size < 2) return@Canvas
        val w = size.width
        val h = size.height
        val pad = 16.dp.toPx()
        val plotW = w - pad * 2
        val plotH = h - pad * 2 - 14.dp.toPx()

        fun drawSeries(values: List<Float>, minV: Float, maxV: Float, color: Color) {
            val path = Path()
            values.forEachIndexed { idx, v ->
                val x = pad + (idx.toFloat() / (values.size - 1)) * plotW
                val norm = ((v - minV) / (maxV - minV)).coerceIn(0f, 1f)
                val y = pad + 12.dp.toPx() + (1f - norm) * plotH
                if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, color = color, style = Stroke(width = 3f, cap = StrokeCap.Round))
        }

        drawLine(Color(0xFF1A3656), Offset(pad, h * 0.5f), Offset(w - pad, h * 0.5f), 1f)
        drawSeries(history.map { it.exhaustTempC }, 220f, 700f, Color(0xFFFF9B38))
        drawSeries(history.map { it.pressureRatio }, 2f, 16.5f, Color(0xFF168BFF))
        drawSeries(history.map { it.oilTempC }, 30f, 90f, Color(0xFF20D5E5))

        val leg1 = measurer.measure("● EGT", TextStyle(fontSize = 9.sp, color = Color(0xFFFF9B38), fontFamily = JetBrainsMonoFontFamily))
        val leg2 = measurer.measure("● PR", TextStyle(fontSize = 9.sp, color = Color(0xFF168BFF), fontFamily = JetBrainsMonoFontFamily))
        val leg3 = measurer.measure("● Oil°C", TextStyle(fontSize = 9.sp, color = Color(0xFF20D5E5), fontFamily = JetBrainsMonoFontFamily))
        drawText(leg1, topLeft = Offset(pad, 4.dp.toPx()))
        drawText(leg2, topLeft = Offset(pad + 54.dp.toPx(), 4.dp.toPx()))
        drawText(leg3, topLeft = Offset(pad + 96.dp.toPx(), 4.dp.toPx()))
    }
}
