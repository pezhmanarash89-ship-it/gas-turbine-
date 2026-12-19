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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// ─────────────────────────────────────────────────────────────────────────────
// 4. DEW POINT & MOISTURE CONDENSATION INTERACTIVE DIAGRAM
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun DewPointDiagram(modifier: Modifier = Modifier) {
    // 0 = Air Inlet / Compressor, 1 = Fuel Gas, 2 = Exhaust / HRSG
    var zone by remember { mutableIntStateOf(0) }
    // Relative offset: T_surface - T_dew (-12..+18 °C conceptual)
    var marginC by remember { mutableFloatStateOf(-4f) }
    val condensing = marginC <= 0f
    val inf = rememberInfiniteTransition(label = "dew")
    val phase by inf.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "dew_phase"
    )
    val accent = if (condensing) StatusDanger else StatusSuccess

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = accent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("شبیه‌ساز مفهومی نقطه شبنم و میعان", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("Dew Point & Water Droplet Erosion", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                }
                StageBadgePill(if (condensing) "میعان فعال" else "خشک / ایمن", accent)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("کمپرسور (آب)", "سوخت گازی", "اگزوز/HRSG").forEachIndexed { idx, lbl ->
                    FilterChip(
                        selected = zone == idx,
                        onClick = { zone = idx },
                        label = { Text(lbl, style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(166.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF040D19))
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(166.dp)) {
                    val w = size.width
                    val h = size.height

                    // Left side: flow entering
                    val bladeX = w * 0.64f
                    val bladeTop = h * 0.18f
                    val bladeBot = h * 0.84f

                    // Component surface representation
                    val surfColor = when (zone) {
                        0 -> Color(0xFF5D92C4)
                        1 -> IndustrialOrange
                        else -> Color(0xFF8C6B4B)
                    }
                    val surface = Path().apply {
                        moveTo(bladeX, bladeTop)
                        quadraticTo(bladeX - 24f, h * 0.51f, bladeX + 4f, bladeBot)
                        lineTo(bladeX + 36f, bladeBot)
                        quadraticTo(bladeX + 12f, h * 0.51f, bladeX + 34f, bladeTop)
                        close()
                    }
                    drawPath(surface, surfColor.copy(alpha = 0.85f))
                    drawPath(surface, Color.White.copy(alpha = 0.45f), style = Stroke(2f))

                    // Vapor or droplets flying toward leading edge
                    for (i in 0..9) {
                        val t = (phase + i * 0.1f) % 1f
                        val x = w * (0.06f + 0.56f * t)
                        val y = h * (0.20f + ((i * 37) % 62) / 100f)
                        if (condensing) {
                            // Droplet
                            drawCircle(
                                color = if (zone == 2) IndustrialOrange else CyanAccent,
                                radius = 5.5f,
                                center = Offset(x, y)
                            )
                            drawLine(
                                (if (zone == 2) IndustrialOrange else CyanAccent).copy(alpha = 0.45f),
                                Offset(x - 14f, y),
                                Offset(x - 4f, y),
                                strokeWidth = 2f
                            )
                        } else {
                            // Dry vapor stream
                            drawLine(
                                ElectricBlue.copy(alpha = 0.5f),
                                Offset(x - 10f, y),
                                Offset(x + 8f, y),
                                strokeWidth = 2f,
                                cap = StrokeCap.Round
                            )
                        }
                    }

                    // Impact / erosion marks on leading edge when condensing
                    if (condensing) {
                        for (s in 0..4) {
                            val sy = h * (0.26f + s * 0.12f)
                            val pulse = 4f + 5f * sin((phase + s * 0.2f) * 2f * PI.toFloat()).coerceAtLeast(0f)
                            drawCircle(
                                StatusDanger.copy(alpha = 0.55f),
                                radius = pulse,
                                center = Offset(bladeX - 6f, sy)
                            )
                        }
                    }
                }

                Text(
                    text = when (zone) {
                        0 -> "لبه حمله پره کمپرسور"
                        1 -> "نازل و خط سوخت گازی"
                        else -> "دیواره سرد اگزوز / HRSG"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = Color(0xFFF4F7FB),
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                )
                Text(
                    text = if (condensing) "میعان و خطر برخورد قطرات" else "بالاتر از نقطه شبنم (بدون میعان)",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = accent,
                    modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)
                )
            }

            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("اختلاف دمای سطح نسبت به نقطه شبنم (T − T_dew)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("${if (marginC >= 0) "+" else ""}${marginC.toInt()}°C", style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFontFamily), color = accent)
                }
                Slider(
                    value = marginC,
                    onValueChange = { marginC = it },
                    valueRange = -12f..18f,
                    colors = SliderDefaults.colors(thumbColor = accent, activeTrackColor = accent)
                )
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFF0A1A2D),
                border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = when (zone) {
                        0 -> "مهم: در کارکرد عادی، میعان جوی روی پره‌های داغ توربین رخ نمی‌دهد؛ خطر قطرات آب و فرسایش لبه حمله مربوط به ورودی و مراحل ابتدایی کمپرسور است."
                        1 -> "در سیستم سوخت گازی باید دمای گاز بالاتر از نقطه شبنم آب و هیدروکربنی حفظ شود تا مایع وارد انژکتورها نشود."
                        else -> "در اگزوز و HRSG، سرد شدن گازهای گوگردی به زیر نقطه شبنم اسیدی باعث خوردگی اسیدی کانال‌های خروجی می‌شود."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFE6EDF5),
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// 5. COOLING TIME CONCEPTUAL DECAY TIMELINE DIAGRAM
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun CoolingTimeDiagram(modifier: Modifier = Modifier) {
    // 0 = Normal, 1 = NST, 2 = ESD
    var shutdownType by remember { mutableIntStateOf(0) }
    val labels = listOf("توقف عادی (Normal)", "توقف غیرعادی (NST)", "توقف اضطراری (ESD)")
    val notes = listOf(
        "در توقف عادی، کاهش بار مرحله‌ای باعث کاهش گرادیان حرارتی پیش از توقف کامل می‌شود.",
        "در توقف غیرعادی (NST)، رویه کنترل‌شده و نیازهای خنک‌کاری می‌تواند با توقف عادی متفاوت باشد.",
        "در توقف اضطراری (ESD)، سوخت ناگهان در بار بالا قطع می‌شود و انرژی حرارتی ذخیره‌شده و اختلاف دما بیشتر است."
    )
    val accent = when (shutdownType) {
        0 -> StatusSuccess
        1 -> IndustrialOrange
        else -> StatusDanger
    }

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = accent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("نمودار مفهومی افت دمای روتور و پوسته پس از توقف", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
            Text("Conceptual Cooling Time Curves (Not fixed OEM hours)", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                labels.forEachIndexed { idx, lbl ->
                    FilterChip(
                        selected = shutdownType == idx,
                        onClick = { shutdownType = idx },
                        label = { Text(lbl, style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF040D19))
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
                    val w = size.width
                    val h = size.height
                    val left = 28f
                    val right = w - 20f
                    val top = 26f
                    val bottom = h - 30f
                    val pw = right - left
                    val ph = bottom - top

                    // Axes
                    drawLine(Color(0xFF6B8FB5), Offset(left, bottom), Offset(right, bottom), strokeWidth = 2f)
                    drawLine(Color(0xFF6B8FB5), Offset(left, bottom), Offset(left, top), strokeWidth = 2f)

                    // Safe restart / maintenance zone line
                    val safeY = bottom - ph * 0.24f
                    drawLine(StatusSuccess.copy(alpha = 0.65f), Offset(left, safeY), Offset(right, safeY), strokeWidth = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))

                    val startRotor = when (shutdownType) { 0 -> 0.72f; 1 -> 0.84f; else -> 0.96f }
                    val startCasing = when (shutdownType) { 0 -> 0.60f; 1 -> 0.68f; else -> 0.76f }
                    val decayRate = when (shutdownType) { 0 -> 2.1f; 1 -> 1.75f; else -> 1.45f }

                    val rotorPath = Path()
                    val casingPath = Path()
                    for (i in 0..40) {
                        val u = i / 40f
                        val x = left + u * pw
                        val ry = bottom - ph * (0.14f + (startRotor - 0.14f) * kotlin.math.exp(-decayRate * u))
                        val cy = bottom - ph * (0.12f + (startCasing - 0.12f) * kotlin.math.exp(-(decayRate + 0.55f) * u))
                        if (i == 0) {
                            rotorPath.moveTo(x, ry)
                            casingPath.moveTo(x, cy)
                        } else {
                            rotorPath.lineTo(x, ry)
                            casingPath.lineTo(x, cy)
                        }
                    }
                    drawPath(rotorPath, IndustrialOrange, style = Stroke(3.2f, cap = StrokeCap.Round))
                    drawPath(casingPath, CyanAccent, style = Stroke(3f, cap = StrokeCap.Round))
                }

                Text("دمای نسبی (Relative Temperature)", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp), color = Color(0xFFA8B8CB), modifier = Modifier.align(Alignment.TopStart).padding(8.dp))
                Text("زمان نسبی پس از توقف (Qualitative Time →)", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp), color = Color(0xFFA8B8CB), modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 4.dp))
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(Modifier.size(10.dp).clip(CircleShape).background(IndustrialOrange))
                    Text("روتور (Rotor)", style = MaterialTheme.typography.labelSmall, color = IndustrialOrange)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(Modifier.size(10.dp).clip(CircleShape).background(CyanAccent))
                    Text("پوسته (Casing)", style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(Modifier.size(10.dp).clip(CircleShape).background(StatusSuccess))
                    Text("محدوده ایمن", style = MaterialTheme.typography.labelSmall, color = StatusSuccess)
                }
            }

            Text(notes[shutdownType], style = MaterialTheme.typography.bodySmall, color = Color(0xFFD6E2F0))
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// 6. COOLDOWN 5-STAGE INTERACTIVE TIMELINE
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun CooldownTimelineDiagram(modifier: Modifier = Modifier) {
    val stages = remember {
        listOf(
            "قطع سوخت" to "جریان سوخت قطع شده و احتراق متوقف می‌شود؛ تغذیه حرارتی اصلی پایان می‌یابد.",
            "کاهش دور" to "روتور در فاز Run Down به دلیل اینرسی به آرامی از سرعت کارکرد به دور پایین‌تر می‌آید.",
            "درگیری TG" to "پس از رسیدن به محدوده مجاز سازنده، سیستم چرخش آهسته (Turning Gear) درگیر می‌شود.",
            "چرخش یکنواخت" to "چرخش آهسته باعث توزیع یکنواخت گرما و جلوگیری از خمیدگی حرارتی روتور می‌گردد.",
            "تکمیل دوره" to "با رسیدن دما به محدوده ایمن طبق دستورالعمل سازنده، واحد آماده توقف کامل یا استارت بعدی است."
        )
    }
    var activeStage by remember { mutableIntStateOf(3) }

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = CyanAccent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("خط زمانی مفهومی فرآیند کول‌داون", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
            Text("Cooldown Conceptual Sequence (Educational Only)", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                stages.forEachIndexed { idx, (label, _) ->
                    val isSelected = idx == activeStage
                    val isDone = idx < activeStage
                    val c = when {
                        isSelected -> IndustrialOrange
                        isDone -> StatusSuccess
                        else -> ElectricBlue.copy(alpha = 0.45f)
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(60.dp)
                            .clickable { activeStage = idx },
                        shape = RoundedCornerShape(10.dp),
                        color = c.copy(alpha = if (isSelected) 0.25f else 0.14f),
                        border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, c)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 2.dp, vertical = 4.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold),
                                color = c
                            )
                            Text(
                                label,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF0A1A2D),
                border = BorderStroke(1.dp, IndustrialOrange.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "مرحله ${activeStage + 1}: ${stages[activeStage].first}",
                        style = MaterialTheme.typography.titleSmall,
                        color = IndustrialOrange
                    )
                    Text(stages[activeStage].second, style = MaterialTheme.typography.bodySmall, color = Color(0xFFE6EDF5))
                    Text(
                        "توجه: این نمودار آموزشی است و جایگزین دستورالعمل رسمی توقف OEM نمی‌باشد.",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyanAccent
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// 7. ROTOR BOW / THERMAL BOW INTERACTIVE COMPARISON DIAGRAM
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun RotorBowDiagram(modifier: Modifier = Modifier) {
    var uniformCooling by remember { mutableStateOf(false) } // false = bowed, true = straight on TG
    val inf = rememberInfiniteTransition(label = "bow")
    val spin by inf.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(3000, easing = LinearEasing), RepeatMode.Restart),
        label = "bow_spin"
    )
    val accent = if (uniformCooling) StatusSuccess else StatusDanger

    IndustrialCard(modifier = modifier.fillMaxWidth(), glowAccent = accent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("مقایسه روتور مستقیم و خمیده حرارتی", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Text("Straight vs. Thermally Bowed Rotor", style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                }
                StageBadgePill(if (uniformCooling) "خنک‌کاری یکنواخت" else "خمیدگی حرارتی", accent)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(
                    selected = !uniformCooling,
                    onClick = { uniformCooling = false },
                    label = { Text("روتور ساکن (غیریکنواخت)", style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = uniformCooling,
                    onClick = { uniformCooling = true },
                    label = { Text("Turning Gear (یکنواخت)", style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.weight(1f)
                )
            }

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
                    val leftB = w * 0.14f
                    val rightB = w * 0.86f
                    val midY = h * 0.52f

                    // Casing thermal gradient background
                    val casingBrush = if (uniformCooling) {
                        Brush.verticalGradient(
                            colors = listOf(Color(0xFF1F4B73).copy(alpha = 0.45f), Color(0xFF1F4B73).copy(alpha = 0.45f)),
                            startY = h * 0.18f, endY = h * 0.84f
                        )
                    } else {
                        Brush.verticalGradient(
                            colors = listOf(StatusDanger.copy(alpha = 0.34f), Color(0xFF133052).copy(alpha = 0.30f), ElectricBlue.copy(alpha = 0.32f)),
                            startY = h * 0.18f, endY = h * 0.84f
                        )
                    }
                    drawRect(casingBrush, Offset(w * 0.18f, h * 0.18f), Size(w * 0.64f, h * 0.66f))
                    drawLine(Color(0xFF5D7FA3), Offset(w * 0.18f, h * 0.18f), Offset(w * 0.82f, h * 0.18f), strokeWidth = 3f)
                    drawLine(Color(0xFF5D7FA3), Offset(w * 0.18f, h * 0.84f), Offset(w * 0.82f, h * 0.84f), strokeWidth = 3f)

                    // Center reference dashed axis
                    drawLine(
                        Color.White.copy(alpha = 0.25f),
                        Offset(leftB - 14f, midY),
                        Offset(rightB + 14f, midY),
                        strokeWidth = 1.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                    )

                    // Shaft path (straight vs exaggerated upward bow)
                    val bowPx = if (uniformCooling) 0f else -30f - 4f * sin(spin * 2f * PI.toFloat())
                    val shaftPath = Path().apply {
                        moveTo(leftB, midY)
                        quadraticTo(w * 0.50f, midY + bowPx * 2f, rightB, midY)
                    }
                    drawPath(shaftPath, accent, style = Stroke(12f, cap = StrokeCap.Round))
                    drawPath(shaftPath, Color.White.copy(alpha = 0.5f), style = Stroke(2f, cap = StrokeCap.Round))

                    // Bearings
                    drawRect(Color(0xFF47698C), Offset(leftB - 14f, midY - 22f), Size(24f, 44f))
                    drawRect(Color(0xFF47698C), Offset(rightB - 10f, midY - 22f), Size(24f, 44f))

                    // Rotating indicator mark when TG active
                    if (uniformCooling) {
                        val markerY = midY + sin(spin * 2f * PI.toFloat()) * 4f
                        drawCircle(CyanAccent, radius = 5f, center = Offset(w * 0.50f, markerY))
                    } else {
                        // Reduced upper clearance warning zone
                        drawCircle(StatusDanger.copy(alpha = 0.45f), radius = 12f, center = Offset(w * 0.50f, h * 0.20f))
                    }
                }

                Text(
                    text = if (uniformCooling) "دمای بالا و پایین متعادل (Turning Gear فعال)" else "هوای گرم در بالا ← انبساط بیشتر نیمه فوقانی",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = if (uniformCooling) StatusSuccess else IndustrialOrange,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 6.dp)
                )
                Text(
                    text = if (uniformCooling) "لقی شعاعی ایمن و محور مستقیم" else "کاهش لقی و خطر سایش (Rubbing) در استارت!",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = accent,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 6.dp)
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF0A1A2D),
                    border = BorderStroke(1.dp, StatusDanger.copy(alpha = 0.35f)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text("بدون چرخش آهسته", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = StatusDanger)
                        Text("گرادیان دمای بالا/پایین، خمیدگی موقت و ارتعاش شدید هنگام استارت", style = MaterialTheme.typography.bodySmall, color = Color(0xFFD6E2F0))
                    }
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF0A1A2D),
                    border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.35f)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text("با Turning Gear", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = StatusSuccess)
                        Text("خنک‌شدن متوازن اطراف محور، حفظ لقی داخلی و راه‌اندازی ایمن", style = MaterialTheme.typography.bodySmall, color = Color(0xFFD6E2F0))
                    }
                }
            }
        }
    }
}
