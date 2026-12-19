package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StageCombustor
import com.example.ui.theme.StageCompressor
import com.example.ui.theme.StageInlet
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// ─────────────────────────────────────────────────────────────────────────────
// 1. COMPRESSOR SURGE INTERACTIVE DIAGRAM
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun CompressorSurgeDiagram(modifier: Modifier = Modifier) {
    // 0 = Normal, 1 = Mild Surge, 2 = Deep Surge (Reverse Flow)
    var mode by remember { mutableIntStateOf(2) }
    var selectedPart by remember { mutableIntStateOf(1) }
    val partDescriptions = listOf(
        "ورودی هوا (Air Inlet)" to "هوای محیط با فشار کم از فیلترها عبور کرده و وارد ردیف اول کمپرسور می‌شود.",
        "کمپرسور محوری (Compressor)" to "در سرج، کاهش دبی و افزایش فشار برگشتی باعث نوسان شدید فشار و در سرج عمیق، برگشت لحظه‌ای هوا می‌شود.",
        "دیفیوزر و محفظه احتراق (Diffuser / Combustor)" to "حجم پرفشار پایین‌دست که در صورت افت توان کمپرسور، فشار برگشتی را به سمت ورودی می‌راند."
    )
    val inf = rememberInfiniteTransition(label = "surge")
    val phase by inf.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "surge_phase"
    )
    val modeAccent = when (mode) {
        0 -> StatusSuccess
        1 -> IndustrialOrange
        else -> StatusDanger
    }

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = modeAccent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("شبیه‌سازی مفهومی جریان در سرج کمپرسور", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("Compressor Surge • Flow & Pressure Oscillation", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                }
                StageBadgePill(
                    when (mode) {
                        0 -> "عادی"
                        1 -> "سرج خفیف"
                        else -> "سرج عمیق"
                    },
                    modeAccent
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("جریان عادی (Normal)", "سرج خفیف (Mild)", "سرج عمیق (Deep)").forEachIndexed { idx, lbl ->
                    FilterChip(
                        selected = mode == idx,
                        onClick = { mode = idx },
                        label = { Text(lbl, style = MaterialTheme.typography.labelSmall) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (idx) {
                                0 -> StatusSuccess.copy(alpha = 0.25f)
                                1 -> IndustrialOrange.copy(alpha = 0.25f)
                                else -> StatusDanger.copy(alpha = 0.28f)
                            },
                            selectedLabelColor = MaterialTheme.colorScheme.onBackground
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Duct & Pressure Wave Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(178.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF040D19))
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(178.dp)) {
                    val w = size.width
                    val h = size.height
                    val ductTop = h * 0.16f
                    val ductBot = h * 0.56f
                    val ductMid = (ductTop + ductBot) / 2f

                    // Duct outline sections
                    val inletEnd = w * 0.22f
                    val compEnd = w * 0.70f

                    // Inlet shading
                    drawRect(StageInlet.copy(alpha = 0.10f), Offset(w * 0.04f, ductTop), Size(inletEnd - w * 0.04f, ductBot - ductTop))
                    // Compressor shading
                    drawRect(StageCompressor.copy(alpha = 0.14f), Offset(inletEnd, ductTop + 6f), Size(compEnd - inletEnd, (ductBot - ductTop) - 12f))
                    // Combustor shading
                    drawRect(StageCombustor.copy(alpha = 0.16f), Offset(compEnd, ductTop), Size(w * 0.26f, ductBot - ductTop))

                    // Casing walls (converging slightly in compressor)
                    val topWall = Path().apply {
                        moveTo(w * 0.04f, ductTop)
                        lineTo(inletEnd, ductTop)
                        lineTo(compEnd, ductTop + 14f)
                        lineTo(w * 0.96f, ductTop + 4f)
                    }
                    val botWall = Path().apply {
                        moveTo(w * 0.04f, ductBot)
                        lineTo(inletEnd, ductBot)
                        lineTo(compEnd, ductBot - 14f)
                        lineTo(w * 0.96f, ductBot - 4f)
                    }
                    drawPath(topWall, Color(0xFF5A7B9E), style = Stroke(3f))
                    drawPath(botWall, Color(0xFF5A7B9E), style = Stroke(3f))

                    // Compressor rotor shaft + blade rows
                    drawLine(Color(0xFF8CA5C0), Offset(inletEnd - 12f, ductMid), Offset(compEnd + 16f, ductMid), strokeWidth = 5f)
                    for (r in 0..5) {
                        val rx = inletEnd + (compEnd - inletEnd) * (r + 0.5f) / 6f
                        val half = (ductBot - ductTop) * (0.44f - r * 0.025f)
                        drawLine(
                            if (r % 2 == 0) CyanAccent.copy(alpha = 0.7f) else IndustrialOrange.copy(alpha = 0.65f),
                            Offset(rx, ductMid - half),
                            Offset(rx, ductMid + half),
                            strokeWidth = 3f,
                            cap = StrokeCap.Round
                        )
                    }

                    // Animated airflow particles & surge reversal
                    val surgeWave = sin(phase * 2f * PI.toFloat())
                    val isReversing = mode == 2 && surgeWave < -0.25f
                    val pCount = 12
                    for (i in 0 until pCount) {
                        val baseT = (phase + i.toFloat() / pCount) % 1f
                        val t = when (mode) {
                            0 -> baseT
                            1 -> (baseT + 0.04f * sin(phase * 4f * PI.toFloat() + i)).coerceIn(0f, 1f)
                            else -> if (isReversing) (1f - baseT) else baseT
                        }
                        val x = w * (0.06f + 0.86f * t)
                        val lane = ((i % 3) - 1) * ((ductBot - ductTop) * 0.24f)
                        val jitter = if (mode == 2) sin(phase * 12f + i * 2f) * 6f else if (mode == 1) sin(phase * 6f + i) * 3f else 0f
                        val y = ductMid + lane + jitter
                        val pColor = if (isReversing) StatusDanger else if (mode == 1) IndustrialOrange else CyanAccent
                        val dir = if (isReversing) -1f else 1f
                        drawLine(pColor, Offset(x - dir * 10f, y), Offset(x + dir * 10f, y), strokeWidth = 3f, cap = StrokeCap.Round)
                        drawCircle(pColor, radius = 3.2f, center = Offset(x + dir * 10f, y))
                    }

                    // Pressure wave graph ΔP at bottom
                    val gTop = h * 0.68f
                    val gBot = h * 0.90f
                    val gMid = (gTop + gBot) / 2f
                    drawLine(Color(0xFF28425E), Offset(w * 0.06f, gMid), Offset(w * 0.94f, gMid), strokeWidth = 1.5f)
                    val wavePath = Path()
                    val steps = 60
                    for (s in 0..steps) {
                        val u = s.toFloat() / steps
                        val px = w * (0.06f + 0.88f * u)
                        val amp = when (mode) {
                            0 -> 2.5f
                            1 -> (gBot - gTop) * 0.28f
                            else -> (gBot - gTop) * 0.46f
                        }
                        val py = gMid - sin((u * 3f - phase) * 2f * PI.toFloat()) * amp
                        if (s == 0) wavePath.moveTo(px, py) else wavePath.lineTo(px, py)
                    }
                    drawPath(wavePath, modeAccent, style = Stroke(2.5f, cap = StrokeCap.Round))
                }

                // Clear RTL overlay labels inside dark frame
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("محفظه احتراق", style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = IndustrialOrange)
                    Text("کمپرسور محوری", style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = CyanAccent)
                    Text("ورودی هوا", style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = StageInlet)
                }
                Text(
                    text = if (mode == 2) "نوسان شدید فشار (ΔP) و احتمال برگشت لحظه‌ای جریان" else if (mode == 1) "نوسان فشار (ΔP) بدون برگشت کامل جریان" else "جریان پیوسته رو به جلو و فشار پایدار",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = Color(0xFFA8B8CB),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 4.dp)
                )
            }

            // Selectable component pills
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("ورودی", "کمپرسور", "دیفیوزر/احتراق").forEachIndexed { idx, label ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (selectedPart == idx) ElectricBlue.copy(alpha = 0.24f) else Color(0xFF0B1C31),
                        border = BorderStroke(1.dp, if (selectedPart == idx) CyanAccent else Color(0xFF23405F)),
                        modifier = Modifier.weight(1f).clickable { selectedPart = idx }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
                        )
                    }
                }
            }
            val (pTitle, pDesc) = partDescriptions[selectedPart]
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF0A1A2D),
                border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(pTitle, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = CyanAccent)
                    Text(pDesc, style = MaterialTheme.typography.bodySmall, color = Color(0xFFE6EDF5))
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// 2. COMPRESSOR STALL / BOUNDARY-LAYER SEPARATION INTERACTIVE DIAGRAM
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun CompressorStallDiagram(modifier: Modifier = Modifier) {
    var incidenceDeg by remember { mutableFloatStateOf(16f) } // 4..26 deg
    val isStalled = incidenceDeg >= 15f
    val severity = ((incidenceDeg - 13f) / 13f).coerceIn(0f, 1f)
    val inf = rememberInfiniteTransition(label = "stall")
    val phase by inf.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Restart),
        label = "stall_phase"
    )
    val accent = when {
        incidenceDeg < 12f -> StatusSuccess
        incidenceDeg < 15f -> IndustrialOrange
        else -> StatusDanger
    }

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = accent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("جدایش لایه‌مرزی روی پره کمپرسور", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("Boundary-Layer Separation & Stall Cell", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                }
                StageBadgePill(
                    when {
                        incidenceDeg < 12f -> "جریان چسبیده"
                        incidenceDeg < 15f -> "آستانه جدایش"
                        else -> "استال (Stall)"
                    },
                    accent
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(172.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF040D19))
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
                    val w = size.width
                    val h = size.height
                    val cx = w * 0.50f
                    val cy = h * 0.50f

                    // Incoming airflow streamlines rotated by incidence angle
                    val flowAngle = -incidenceDeg * 0.9f
                    for (row in -2..2) {
                        val baseY = cy + row * 24f
                        val p = Path()
                        for (i in 0..32) {
                            val u = i / 32f
                            val x = w * (0.06f + 0.88f * u)
                            val nearBlade = x in (cx - w * 0.20f)..(cx + w * 0.22f)
                            val wakeOffset = if (isStalled && row <= 0 && nearBlade) {
                                -severity * 18f * sin(((x - (cx - w * 0.2f)) / (w * 0.42f)) * PI.toFloat())
                            } else 0f
                            val slopeOffset = (0.5f - u) * flowAngle * 1.4f
                            val y = baseY + wakeOffset + slopeOffset
                            if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
                        }
                        val lineColor = if (isStalled && row <= 0) IndustrialOrange.copy(alpha = 0.72f) else CyanAccent.copy(alpha = 0.65f)
                        drawPath(p, lineColor, style = Stroke(2.2f, cap = StrokeCap.Round))

                        // Traveling flow dot
                        val dotU = (phase + (row + 2) * 0.14f) % 1f
                        val dx = w * (0.06f + 0.88f * dotU)
                        val dy = baseY + (0.5f - dotU) * flowAngle * 1.4f
                        drawCircle(lineColor, radius = 3.2f, center = Offset(dx, dy))
                    }

                    // Airfoil compressor blade profile
                    rotate(degrees = -12f, pivot = Offset(cx, cy)) {
                        val foil = Path().apply {
                            moveTo(cx - 86f, cy + 8f)
                            cubicTo(cx - 48f, cy - 30f, cx + 22f, cy - 26f, cx + 92f, cy + 12f)
                            cubicTo(cx + 28f, cy - 4f, cx - 32f, cy - 2f, cx - 86f, cy + 8f)
                            close()
                        }
                        drawPath(
                            foil,
                            Brush.linearGradient(listOf(Color(0xFF3E6F9E), Color(0xFF8EC5F0), Color(0xFF28496B)))
                        )
                        drawPath(foil, Color.White.copy(alpha = 0.55f), style = Stroke(1.6f))
                    }

                    // Separation vortex eddies above suction surface when stalled
                    if (isStalled) {
                        for (e in 0..2) {
                            val ex = cx - 8f + e * 38f + sin(phase * 2f * PI.toFloat() + e) * 6f
                            val ey = cy - 28f - e * 6f * severity
                            val rad = 9f + severity * 10f
                            drawCircle(
                                StatusDanger.copy(alpha = 0.25f + severity * 0.2f),
                                radius = rad,
                                center = Offset(ex, ey)
                            )
                            drawArc(
                                color = IndustrialOrange,
                                startAngle = phase * 360f + e * 90f,
                                sweepAngle = 220f,
                                useCenter = false,
                                topLeft = Offset(ex - rad, ey - rad),
                                size = Size(rad * 2f, rad * 2f),
                                style = Stroke(2.2f, cap = StrokeCap.Round)
                            )
                        }
                    }
                }

                Text(
                    text = if (isStalled) "ناحیه جدایش جریان (Stall Cell)" else "جریان آرام چسبیده به سطح مکش پره",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = accent,
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                )
                Text(
                    text = "لبه حمله (Leading Edge)",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = Color(0xFFA8B8CB),
                    modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)
                )
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("زاویه حمله مفهومی (Incidence Angle)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("${incidenceDeg.toInt()}°", style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold), color = accent)
                }
                Slider(
                    value = incidenceDeg,
                    onValueChange = { incidenceDeg = it },
                    valueRange = 4f..26f,
                    colors = SliderDefaults.colors(thumbColor = accent, activeTrackColor = accent)
                )
            }

            // Rotating stall conceptual strip
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFF0A1A2D),
                border = BorderStroke(1.dp, Color(0xFF23405F)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("نکته: استال چرخان (Rotating Stall) در ردیف پره‌ها", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = CyanAccent)
                    Text(
                        text = if (isStalled) "سلول استال کانال را مسدود کرده و با انحراف جریان به پره کناری، حول رینگ می‌چرخد؛ اما لزوماً به سرج کل سیستم تبدیل نمی‌شود."
                        else "در زاویه حمله مناسب، هوا بدون جدایش از کانال بین پره‌ها عبور کرده و فشار به‌صورت پایدار افزایش می‌یابد.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD6E2F0)
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// 3. INTERACTIVE COMPRESSOR PERFORMANCE MAP (SURGE MARGIN)
// ─────────────────────────────────────────────────────────────────────────────
private data class SurgeMapScenario(
    val id: String,
    val labelFa: String,
    val flowOffset: Float,   // shifts operating point left toward surge line
    val prOffset: Float,     // shifts operating point up toward surge line
    val explanationFa: String
)

@Composable
fun SurgeMarginMapDiagram(modifier: Modifier = Modifier) {
    val scenarios = remember {
        listOf(
            SurgeMapScenario("normal", "عادی", 0f, 0f, "نقطه کارکرد در ناحیه پایدار با فاصله ایمن مناسب از خط سرج قرار دارد."),
            SurgeMapScenario("fouling", "آلودگی پره‌ها", -0.13f, 0.08f, "آلودگی (Fouling) دبی عبوری را کم می‌کند و نقطه کارکرد به خط سرج نزدیک‌تر می‌شود."),
            SurgeMapScenario("backpressure", "افزایش فشار خروجی", -0.18f, 0.14f, "افزایش فشار برگشتی، نسبت فشار مورد نیاز را بالا برده و حاشیه سرج را به‌شدت کاهش می‌دهد."),
            SurgeMapScenario("vigv", "خطای VIGV / Bleed", -0.22f, 0.17f, "اختلال در پره‌های راهنمای ورودی یا شیرهای تخلیه می‌تواند سیستم را به آستانه ناپایداری نزدیک کند.")
        )
    }
    var activeScenarioIdx by remember { mutableIntStateOf(0) }
    val active = scenarios[activeScenarioIdx]
    val marginFactor = (1f + active.flowOffset * 3.1f - active.prOffset * 1.4f).coerceIn(0.12f, 1f)
    val accent = when {
        marginFactor > 0.65f -> StatusSuccess
        marginFactor > 0.35f -> IndustrialOrange
        else -> StatusDanger
    }

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = accent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("نقشه عملکرد مفهومی کمپرسور", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("Compressor Map • Surge Margin (Conceptual)", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                }
                StageBadgePill(
                    when {
                        marginFactor > 0.65f -> "حاشیه مناسب"
                        marginFactor > 0.35f -> "حاشیه کاهش‌یافته"
                        else -> "نزدیک به مرز سرج"
                    },
                    accent
                )
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                itemsIndexed(scenarios) { idx, sc ->
                    FilterChip(
                        selected = activeScenarioIdx == idx,
                        onClick = { activeScenarioIdx = idx },
                        label = { Text(sc.labelFa, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF040D19))
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(210.dp)) {
                    val w = size.width
                    val h = size.height
                    val left = 36f
                    val right = w - 22f
                    val top = 26f
                    val bottom = h - 30f
                    val plotW = right - left
                    val plotH = bottom - top

                    fun pt(x: Float, y: Float) = Offset(left + x * plotW, bottom - y * plotH)

                    // Grid lines
                    for (g in 1..4) {
                        val f = g / 5f
                        drawLine(Color(0xFF142A44), pt(0f, f), pt(1f, f), strokeWidth = 1f)
                        drawLine(Color(0xFF142A44), pt(f, 0f), pt(f, 1f), strokeWidth = 1f)
                    }

                    // Shaded Stable Operating Region (right of surge line)
                    val stablePath = Path().apply {
                        moveTo(pt(0.18f, 0.24f).x, pt(0.18f, 0.24f).y)
                        cubicTo(pt(0.32f, 0.56f).x, pt(0.32f, 0.56f).y, pt(0.46f, 0.80f).x, pt(0.46f, 0.80f).y, pt(0.58f, 0.94f).x, pt(0.58f, 0.94f).y)
                        lineTo(pt(0.95f, 0.94f).x, pt(0.95f, 0.94f).y)
                        lineTo(pt(0.95f, 0.14f).x, pt(0.95f, 0.14f).y)
                        lineTo(pt(0.18f, 0.24f).x, pt(0.18f, 0.24f).y)
                        close()
                    }
                    drawPath(stablePath, StatusSuccess.copy(alpha = 0.08f))

                    // Shaded Unstable / Surge Region (left of surge line)
                    val surgeRegion = Path().apply {
                        moveTo(pt(0f, 0.24f).x, pt(0f, 0.24f).y)
                        lineTo(pt(0.18f, 0.24f).x, pt(0.18f, 0.24f).y)
                        cubicTo(pt(0.32f, 0.56f).x, pt(0.32f, 0.56f).y, pt(0.46f, 0.80f).x, pt(0.46f, 0.80f).y, pt(0.58f, 0.94f).x, pt(0.58f, 0.94f).y)
                        lineTo(pt(0f, 0.94f).x, pt(0f, 0.94f).y)
                        close()
                    }
                    drawPath(surgeRegion, StatusDanger.copy(alpha = 0.13f))

                    // Constant speed lines (illustrative curves)
                    val speedColors = Color(0xFF476D93)
                    listOf(0.40f, 0.62f, 0.82f).forEach { sp ->
                        val p = Path().apply {
                            val sx = 0.18f + sp * 0.34f
                            val sy = 0.26f + sp * 0.62f
                            moveTo(pt(sx, sy).x, pt(sx, sy).y)
                            quadraticTo(pt(sx + 0.18f, sy - 0.06f).x, pt(sx + 0.18f, sy - 0.06f).y, pt(sx + 0.25f, (sy - 0.30f).coerceAtLeast(0.12f)).x, pt(sx + 0.25f, (sy - 0.30f).coerceAtLeast(0.12f)).y)
                        }
                        drawPath(p, speedColors, style = Stroke(1.8f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))))
                    }

                    // Axes
                    drawLine(Color(0xFF6B8FB5), pt(0f, 0f), pt(1f, 0f), strokeWidth = 2.5f)
                    drawLine(Color(0xFF6B8FB5), pt(0f, 0f), pt(0f, 1f), strokeWidth = 2.5f)

                    // Surge Line (red)
                    val surgeLine = Path().apply {
                        moveTo(pt(0.18f, 0.24f).x, pt(0.18f, 0.24f).y)
                        cubicTo(pt(0.32f, 0.56f).x, pt(0.32f, 0.56f).y, pt(0.46f, 0.80f).x, pt(0.46f, 0.80f).y, pt(0.58f, 0.94f).x, pt(0.58f, 0.94f).y)
                    }
                    drawPath(surgeLine, StatusDanger, style = Stroke(3.6f, cap = StrokeCap.Round))

                    // Operating Line (cyan)
                    val opLine = Path().apply {
                        moveTo(pt(0.32f, 0.20f).x, pt(0.32f, 0.20f).y)
                        cubicTo(pt(0.50f, 0.44f).x, pt(0.50f, 0.44f).y, pt(0.68f, 0.66f).x, pt(0.68f, 0.66f).y, pt(0.84f, 0.80f).x, pt(0.84f, 0.80f).y)
                    }
                    drawPath(opLine, CyanAccent, style = Stroke(3f, cap = StrokeCap.Round))

                    // Operating Point & Surge Margin bracket
                    val opX = (0.64f + active.flowOffset).coerceIn(0.38f, 0.82f)
                    val opY = (0.60f + active.prOffset).coerceIn(0.28f, 0.84f)
                    val surgeAtFlowY = (0.24f + ((opX - 0.18f) / 0.40f) * 0.70f).coerceIn(0.24f, 0.94f)
                    val opPt = pt(opX, opY)
                    val surgeNearPt = pt(opX, surgeAtFlowY)

                    // Margin double-arrow vertical connector
                    drawLine(accent, opPt, surgeNearPt, strokeWidth = 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))
                    drawCircle(accent, radius = 4f, center = surgeNearPt)
                    drawCircle(accent.copy(alpha = 0.28f), radius = 14f, center = opPt)
                    drawCircle(accent, radius = 7f, center = opPt)
                    drawCircle(Color.White, radius = 2.8f, center = opPt)
                }

                // Clear labels around the map
                Text("ناحیه ناپایدار (سرج)", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp), color = StatusDanger, modifier = Modifier.align(Alignment.TopStart).padding(start = 26.dp, top = 8.dp))
                Text("ناحیه پایدار (Stable Region)", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp), color = StatusSuccess, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 12.dp, bottom = 26.dp))
                Text("دبی جرمی اصلاح‌شده (Corrected Mass Flow)", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp), color = Color(0xFFA8B8CB), modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 3.dp))
            }

            // Legend row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                LegendChip("خط سرج", StatusDanger)
                LegendChip("خط کارکرد", CyanAccent)
                LegendChip("نقطه کارکرد", accent)
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFF0A1A2D),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(active.explanationFa, style = MaterialTheme.typography.bodySmall, color = Color(0xFFE6EDF5))
                    Text(
                        "یادآوری: این نمودار صرفاً مفهومی است و عدد ثابتی برای حاشیه سرج SGT-600 ارائه نمی‌دهد.",
                        style = MaterialTheme.typography.labelSmall,
                        color = IndustrialOrange
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendChip(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(color))
        Text(label, style = MaterialTheme.typography.labelSmall, color = LocalTurbineColors.current.textMuted)
    }
}
