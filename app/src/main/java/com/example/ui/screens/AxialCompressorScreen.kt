package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.AxialCompressorContent
import com.example.data.content.BladeAnswerType
import com.example.data.content.BladeIdentificationPrompt
import com.example.data.content.CompressorQuizQuestion
import com.example.domain.model.AppSettings
import com.example.ui.components.FullScreenZoomableImageDialog
import com.example.ui.components.IndustrialCard
import com.example.ui.components.ProgressRing
import com.example.ui.components.SafetyDisclaimerBanner
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.StageBadgePill
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess

private data class ZoomImagePayload(
    @DrawableRes val resId: Int,
    val titleFa: String,
    val subtitleEn: String,
    val contentDesc: String
)

@Composable
fun AxialCompressorScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onOpen3DCompressor: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var zoomPayload by remember { mutableStateOf<ZoomImagePayload?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "کمپرسور محوری",
            subtitleEn = "Axial Compressor • Siemens SGT-600",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // === SECTION A: COMPRESSOR OVERVIEW ===
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StageBadgePill("بخش A • نمای کلی کمپرسور", ElectricBlue)
                        StageBadgePill("۱۰ مرحله محوری", CyanAccent)
                    }

                    ZoomableImageCard(
                        imageRes = R.drawable.axial_compressor_overview,
                        contentDescription = "نمای کامل کمپرسور محوری توربین گازی SGT-600",
                        accent = ElectricBlue,
                        tag = "compressor_overview_image",
                        onClick = {
                            zoomPayload = ZoomImagePayload(
                                resId = R.drawable.axial_compressor_overview,
                                titleFa = "کمپرسور محوری — نمای کلی",
                                subtitleEn = "Axial Compressor Overview (1672×941)",
                                contentDesc = "تصویر کامل مجموعه روتور، شفت و مراحل کمپرسور محوری"
                            )
                        }
                    )

                    IndustrialCard(glowAccent = ElectricBlue) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "معرفی کمپرسور محوری",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "کمپرسور محوری (Axial Compressor) هوای محیط را از طریق ورودی (Air Inlet) دریافت کرده و با عبور متناوب آن از ردیف‌های پره‌های متحرک (Rotor Blades) و ثابت (Stator Vanes)، فشار هوا را به‌صورت مرحله‌به‌مرحله افزایش می‌دهد تا برای احتراق در محفظه احتراق آماده شود.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "اطلاعات آموزشی تاییدشده SGT-600:",
                                style = MaterialTheme.typography.titleSmall,
                                color = CyanAccent
                            )
                            AxialCompressorContent.verifiedOverviewFactsFa.forEach { fact ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Verified,
                                        contentDescription = null,
                                        tint = StatusSuccess,
                                        modifier = Modifier
                                            .padding(top = 3.dp)
                                            .size(16.dp)
                                    )
                                    Text(
                                        text = fact,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // === SECTION B: ROTOR AND STATOR BLADES ===
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Spacer(modifier = Modifier.height(4.dp))
                    StageBadgePill("بخش B • مقایسه پره‌های متحرک و ثابت", IndustrialOrange)
                    Column {
                        Text(
                            text = "پره‌های متحرک و ثابت کمپرسور",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (settings.showEnglishTerms) {
                            Text(
                                text = "Rotor and Stator Blades",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = IndustrialOrange
                            )
                        }
                    }

                    ZoomableImageCard(
                        imageRes = R.drawable.rotor_stator_blades_closeup,
                        contentDescription = "نمای نزدیک پره‌های متحرک (آبی) و ثابت (نارنجی/طلایی) کمپرسور",
                        accent = IndustrialOrange,
                        tag = "rotor_stator_closeup_image",
                        onClick = {
                            zoomPayload = ZoomImagePayload(
                                resId = R.drawable.rotor_stator_blades_closeup,
                                titleFa = "پره‌های متحرک و ثابت کمپرسور",
                                subtitleEn = "Rotor (Blue) & Stator (Gold) Close-up",
                                contentDesc = "تصویر نزدیک تفاوت پره‌های متحرک Rotor و ثابت Stator"
                            )
                        }
                    )

                    // Rotor Blades card (Blue accent)
                    BladeDetailCard(
                        titleFa = "پره‌های متحرک (Rotor Blades)",
                        subtitleEn = "Rotating Blades • رنگ مرجع: آبی",
                        accent = ElectricBlue,
                        icon = Icons.Outlined.Sync,
                        pointsFa = AxialCompressorContent.rotorBladePointsFa
                    )

                    // Stator Vanes card (Orange/Gold accent)
                    BladeDetailCard(
                        titleFa = "پره‌های ثابت (Stator Vanes)",
                        subtitleEn = "Stationary Vanes • رنگ مرجع: نارنجی / طلایی",
                        accent = IndustrialOrange,
                        icon = Icons.Outlined.Settings,
                        pointsFa = AxialCompressorContent.statorVanePointsFa
                    )
                }
            }

            // === EDUCATIONAL SUBSECTIONS (1–7) ===
            item {
                Text(
                    text = "مباحث آموزشی کمپرسور محوری",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            items(AxialCompressorContent.educationalSubsections, key = { it.number }) { sec ->
                val accent = when (sec.number) {
                    3, 6 -> IndustrialOrange
                    7 -> StatusDanger
                    else -> CyanAccent
                }
                IndustrialCard(borderColor = accent.copy(alpha = 0.35f)) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = accent.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, accent.copy(alpha = 0.5f)),
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${sec.number}",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontFamily = JetBrainsMonoFontFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = accent
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = sec.titleFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                if (settings.showEnglishTerms) {
                                    Text(
                                        text = sec.titleEn,
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                        color = accent
                                    )
                                }
                            }
                        }
                        Text(
                            text = sec.bodyFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        sec.bulletPointsFa.forEach { pt ->
                            Text(
                                text = "• $pt",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        if (sec.number == 3) {
                            RotorStatorComparisonStrip()
                        }
                    }
                }
            }

            // Quick link to Interactive 3D Viewer focused on Compressor
            item {
                Button(
                    onClick = onOpen3DCompressor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("compressor_open_3d_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                ) {
                    Icon(Icons.Outlined.ViewInAr, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("مشاهده کمپرسور در مدل سه‌بعدی تعاملی")
                }
            }

            // === INTERACTIVE LEARNING 1: BLADE TYPE IDENTIFICATION ===
            item {
                BladeIdentificationWidget(
                    prompts = AxialCompressorContent.bladeIdentificationPrompts
                )
            }

            // === INTERACTIVE LEARNING 2: 6-QUESTION AXIAL COMPRESSOR QUIZ ===
            item {
                CompressorMiniQuizWidget(
                    questions = AxialCompressorContent.compressorQuiz
                )
            }

            item {
                SafetyDisclaimerBanner(
                    textFa = "منبع اطلاعات ساختار کمپرسور SGT-600: برگه مشخصات عمومی Siemens Energy. این بخش صرفاً آموزشی است و جایگزین مستندات رسمی تعمیرات و بهره‌برداری سازنده نیست.",
                    accentColor = CyanAccent
                )
            }
        }
    }

    zoomPayload?.let { payload ->
        FullScreenZoomableImageDialog(
            imageRes = payload.resId,
            titleFa = payload.titleFa,
            subtitleEn = payload.subtitleEn,
            contentDescription = payload.contentDesc,
            onDismiss = { zoomPayload = null }
        )
    }
}

@Composable
private fun ZoomableImageCard(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    accent: Color,
    tag: String,
    onClick: () -> Unit
) {
    val extra = LocalTurbineColors.current
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFF061221),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1672f / 941f)
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = contentDescription,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(extra.cardBg)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "برای بزرگ‌نمایی و بررسی دقیق لمس کنید",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Fullscreen,
                        contentDescription = "نمایش تمام‌صفحه",
                        tint = accent,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "تمام‌صفحه",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = accent
                    )
                }
            }
        }
    }
}

@Composable
private fun BladeDetailCard(
    titleFa: String,
    subtitleEn: String,
    accent: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    pointsFa: List<String>
) {
    IndustrialCard(
        borderColor = accent.copy(alpha = 0.6f),
        glowAccent = accent
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = accent.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.6f)),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
                    }
                }
                Column {
                    Text(titleFa, style = MaterialTheme.typography.titleMedium, color = accent)
                    Text(
                        subtitleEn,
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            pointsFa.forEach { pt ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("•", color = accent, style = MaterialTheme.typography.titleSmall)
                    Text(pt, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                }
            }
        }
    }
}

@Composable
private fun RotorStatorComparisonStrip() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            color = ElectricBlue.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.55f))
        ) {
            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("Rotor (آبی)", style = MaterialTheme.typography.labelLarge, color = ElectricBlue)
                Text("• چرخان با شفت", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground)
                Text("• افزودن انرژی به هوا", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground)
            }
        }
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            color = IndustrialOrange.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, IndustrialOrange.copy(alpha = 0.55f))
        ) {
            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("Stator (طلایی)", style = MaterialTheme.typography.labelLarge, color = IndustrialOrange)
                Text("• ثابت روی پوسته", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground)
                Text("• تبدیل سرعت به فشار", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground)
            }
        }
    }
}

@Composable
private fun BladeIdentificationWidget(
    prompts: List<BladeIdentificationPrompt>
) {
    val extra = LocalTurbineColors.current
    var index by remember { mutableIntStateOf(0) }
    var picked by remember(index) { mutableStateOf<BladeAnswerType?>(null) }
    val item = prompts[index]

    IndustrialCard(
        glowAccent = CyanAccent,
        modifier = Modifier.testTag("blade_id_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Outlined.HelpOutline, contentDescription = null, tint = CyanAccent)
                    Text("تشخیص نوع پره", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                }
                StageBadgePill("چالش ${index + 1} از ${prompts.size}", CyanAccent)
            }

            Text(item.promptFa, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground)
            Text("راهنما: ${item.hintFa}", style = MaterialTheme.typography.labelSmall, color = extra.textMuted)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { if (picked == null) picked = BladeAnswerType.ROTOR },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("blade_id_rotor_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricBlue,
                        contentColor = Color.White
                    )
                ) {
                    Text("Rotor Blade", style = MaterialTheme.typography.labelLarge)
                }
                Button(
                    onClick = { if (picked == null) picked = BladeAnswerType.STATOR },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("blade_id_stator_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = IndustrialOrange,
                        contentColor = Color(0xFF2B1600)
                    )
                ) {
                    Text("Stator Vane", style = MaterialTheme.typography.labelLarge)
                }
            }

            AnimatedVisibility(visible = picked != null) {
                val isCorrect = picked == item.correctType
                val fbColor = if (isCorrect) StatusSuccess else StatusDanger
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = fbColor.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, fbColor.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                if (isCorrect) Icons.Outlined.CheckCircle else Icons.Outlined.Close,
                                contentDescription = null,
                                tint = fbColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isCorrect) "پاسخ صحیح!" else "پاسخ نادرست",
                                style = MaterialTheme.typography.titleSmall,
                                color = fbColor
                            )
                        }
                        Text(
                            text = item.explanationFa,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        OutlinedButton(
                            onClick = {
                                index = (index + 1) % prompts.size
                                picked = null
                            }
                        ) {
                            Text(if (index < prompts.lastIndex) "چالش بعدی" else "شروع دوباره")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompressorMiniQuizWidget(
    questions: List<CompressorQuizQuestion>
) {
    val extra = LocalTurbineColors.current
    var currentIndex by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    val selectedMap = remember { mutableStateMapOf<Int, Int>() }

    fun resetQuiz() {
        currentIndex = 0
        finished = false
        selectedMap.clear()
    }

    IndustrialCard(
        glowAccent = IndustrialOrange,
        modifier = Modifier.testTag("compressor_quiz_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Outlined.Quiz, contentDescription = null, tint = IndustrialOrange)
                    Text("آزمون کوتاه کمپرسور محوری", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                }
                if (!finished) {
                    StageBadgePill("${currentIndex + 1} / ${questions.size}", IndustrialOrange)
                }
            }

            if (finished) {
                val correct = questions.indices.count { selectedMap[it] == questions[it].correctIndex }
                val pct = (correct * 100) / questions.size
                val accent = if (pct >= 70) StatusSuccess else IndustrialOrange
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProgressRing(
                        progress = pct / 100f,
                        size = 92.dp,
                        activeColor = accent,
                        centerLabel = "$pct%"
                    )
                    Text(
                        "$correct پاسخ صحیح از ${questions.size} سوال",
                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = accent
                    )
                    Button(
                        onClick = ::resetQuiz,
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                    ) {
                        Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("تکرار آزمون کمپرسور")
                    }
                }
            } else {
                val q = questions[currentIndex]
                val picked = selectedMap[currentIndex]
                val revealed = picked != null

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = IndustrialOrange,
                    trackColor = extra.border
                )

                Text(q.promptFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)

                q.optionsFa.forEachIndexed { idx, opt ->
                    val isPicked = picked == idx
                    val isRight = idx == q.correctIndex
                    val bg = when {
                        revealed && isRight -> StatusSuccess.copy(alpha = 0.2f)
                        revealed && isPicked && !isRight -> StatusDanger.copy(alpha = 0.2f)
                        else -> extra.bgSecondary
                    }
                    val border = when {
                        revealed && isRight -> StatusSuccess
                        revealed && isPicked && !isRight -> StatusDanger
                        else -> extra.border
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !revealed) { selectedMap[currentIndex] = idx },
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        border = BorderStroke(1.2.dp, border)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.weight(1f))
                            if (revealed && isRight) {
                                Icon(Icons.Outlined.CheckCircle, contentDescription = "صحیح", tint = StatusSuccess, modifier = Modifier.size(18.dp))
                            } else if (revealed && isPicked && !isRight) {
                                Icon(Icons.Outlined.Close, contentDescription = "غلط", tint = StatusDanger, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = revealed) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = CyanAccent.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.45f))
                    ) {
                        Text(
                            q.explanationFa,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (currentIndex > 0) currentIndex-- },
                        enabled = currentIndex > 0,
                        modifier = Modifier.weight(0.45f)
                    ) {
                        Text("قبلی")
                    }
                    Button(
                        onClick = {
                            if (currentIndex < questions.lastIndex) currentIndex++
                            else finished = true
                        },
                        enabled = revealed,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange)
                    ) {
                        Text(
                            if (currentIndex == questions.lastIndex) "مشاهده نتیجه" else "سوال بعدی",
                            color = Color(0xFF2B1600)
                        )
                    }
                }
            }
        }
    }
}
