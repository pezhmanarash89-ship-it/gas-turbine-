package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StageCombustor
import com.example.ui.theme.StageCompressor
import com.example.ui.theme.StageExhaust
import com.example.ui.theme.StageInlet
import com.example.ui.theme.StageTurbine

@Composable
fun IndustrialCard(
    modifier: Modifier = Modifier,
    borderColor: Color = LocalTurbineColors.current.border,
    glowAccent: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val extra = LocalTurbineColors.current
    val shape = RoundedCornerShape(18.dp)
    val baseMod = modifier
        .clip(shape)
        .background(
            Brush.verticalGradient(
                colors = listOf(
                    extra.cardElevated.copy(alpha = if (extra.isDark) 0.94f else 1f),
                    extra.cardBg.copy(alpha = if (extra.isDark) 0.96f else 1f)
                )
            )
        )
        .border(
            BorderStroke(
                width = 1.dp,
                color = glowAccent?.copy(alpha = 0.55f) ?: borderColor.copy(alpha = 0.85f)
            ),
            shape = shape
        )
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    Box(modifier = baseMod) {
        content()
    }
}

@Composable
fun AcademyLogoHeader(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.turbine_logo_mark),
            contentDescription = "لوگوی آکادمی توربین گازی",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .width(1.5.dp)
                .height(30.dp)
                .background(LocalTurbineColors.current.borderGlow.copy(alpha = 0.7f))
        )
        Column {
            Text(
                text = "Gas Turbine",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.4.sp
                ),
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1
            )
            Text(
                text = "Academy",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.4.sp
                ),
                color = LocalTurbineColors.current.cyan,
                maxLines = 1
            )
        }
    }
}

@Composable
fun ScreenTopBar(
    titleFa: String,
    subtitleEn: String? = null,
    showEnglish: Boolean = true,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {}
) {
    val extra = LocalTurbineColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "بازگشت",
                    tint = extra.cyan
                )
            }
        } else {
            Spacer(modifier = Modifier.width(6.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = titleFa,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (showEnglish && !subtitleEn.isNullOrBlank()) {
                Text(
                    text = subtitleEn,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            actions()
        }
    }
}

@Composable
fun StageChevronStrip(
    activeStage: Int?,
    onStageClick: ((Int) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val stages = listOf(
        Triple("ورود هوا", "Air Inlet", StageInlet),
        Triple("کمپرسور", "Compressor", StageCompressor),
        Triple("احتراق", "Combustion", StageCombustor),
        Triple("توربین", "Turbine", StageTurbine),
        Triple("اگزوز", "Exhaust", StageExhaust)
    )
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        stages.forEachIndexed { idx, (fa, en, color) ->
            val isActive = activeStage == null || activeStage == idx
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .then(
                        if (onStageClick != null) Modifier.clickable { onStageClick(idx) }
                        else Modifier
                    ),
                shape = RoundedCornerShape(10.dp),
                color = color.copy(alpha = if (isActive) 0.92f else 0.25f),
                border = if (activeStage == idx) BorderStroke(2.dp, Color.White) else null
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 3.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = fa,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = en,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 8.5.sp,
                            fontFamily = JetBrainsMonoFontFamily
                        ),
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun SafetyDisclaimerBanner(
    textFa: String,
    accentColor: Color = LocalTurbineColors.current.orange,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = accentColor.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.WarningAmber,
                contentDescription = "هشدار آموزشی",
                tint = accentColor,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = textFa,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
fun ProgressRing(
    progress: Float,
    size: Dp = 76.dp,
    strokeWidth: Dp = 8.dp,
    trackColor: Color = LocalTurbineColors.current.border,
    activeColor: Color = LocalTurbineColors.current.cyan,
    centerLabel: String
) {
    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val s = strokeWidth.toPx()
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = s, cap = StrokeCap.Round)
            )
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(Color(0xFF168BFF), activeColor, Color(0xFF168BFF))
                ),
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                style = Stroke(width = s, cap = StrokeCap.Round)
            )
        }
        Text(
            text = centerLabel,
            style = MaterialTheme.typography.titleSmall.copy(
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

fun Modifier.blueprintGridBackground(isDark: Boolean): Modifier = this.drawBehind {
    val lineColor = if (isDark) Color(0xFF168BFF).copy(alpha = 0.06f) else Color(0xFF0D6FE0).copy(alpha = 0.05f)
    val step = 36.dp.toPx()
    var x = 0f
    while (x < size.width) {
        drawLine(lineColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
        x += step
    }
    var y = 0f
    while (y < size.height) {
        drawLine(lineColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
        y += step
    }
}

@Composable
fun StageBadgePill(
    labelFa: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = color.copy(alpha = 0.18f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.55f))
    ) {
        Text(
            text = labelFa,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = color,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun MetricPillTile(
    labelFa: String,
    valueText: String,
    unit: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val extra = LocalTurbineColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = extra.cardBg,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = labelFa,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = valueText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold
                    ),
                    color = accent,
                    maxLines = 1
                )
                if (unit.isNotEmpty()) {
                    Text(
                        text = unit,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFontFamily
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 2.dp),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeroBanner(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    badgeTextFa: String? = null,
    captionFa: String? = null,
    accentColor: Color = LocalTurbineColors.current.cyan,
    height: Dp? = 160.dp,
    aspectRatio: Float? = null,
    contentScale: ContentScale = ContentScale.Crop,
    showZoomHint: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    val shape = RoundedCornerShape(18.dp)
    val sizingMod = when {
        aspectRatio != null -> Modifier.fillMaxWidth().aspectRatio(aspectRatio)
        height != null -> Modifier.fillMaxWidth().height(height)
        else -> Modifier.fillMaxWidth().height(160.dp)
    }
    val hasBottomOverlay = !captionFa.isNullOrBlank()
    Box(
        modifier = modifier
            .then(sizingMod)
            .clip(shape)
            .background(Color(0xFF040D19))
            .border(
                BorderStroke(1.dp, accentColor.copy(alpha = 0.45f)),
                shape = shape
            )
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = Modifier.fillMaxSize()
        )
        if (hasBottomOverlay) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(74.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xFF071426).copy(alpha = 0.88f)
                            )
                        )
                    )
            )
        }
        if (!badgeTextFa.isNullOrBlank()) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp),
                shape = RoundedCornerShape(50),
                color = Color(0xFF071426).copy(alpha = 0.78f),
                border = BorderStroke(1.dp, accentColor.copy(alpha = 0.65f))
            ) {
                Text(
                    text = badgeTextFa,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = accentColor,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (hasBottomOverlay || (showZoomHint && onClick != null)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (!captionFa.isNullOrBlank()) {
                    Text(
                        text = captionFa,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = Color(0xFFF4F7FB),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }
                if (showZoomHint && onClick != null) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFF071426).copy(alpha = 0.8f),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.55f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ZoomIn,
                                contentDescription = "بزرگ‌نمایی تصویر",
                                tint = accentColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "زوم",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF4F7FB)
                            )
                        }
                    }
                }
            }
        }
    }
}

