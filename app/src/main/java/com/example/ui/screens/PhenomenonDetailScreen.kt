package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.AppSettings
import com.example.domain.model.PhenomenonComparisonRow
import com.example.domain.model.PhenomenonQuizQuestion
import com.example.domain.model.PhenomenonTopic
import com.example.domain.model.PhenomenonTopicId
import com.example.domain.model.TurbineComponentId
import com.example.ui.components.CompressorStallDiagram
import com.example.ui.components.CompressorSurgeDiagram
import com.example.ui.components.CooldownTimelineDiagram
import com.example.ui.components.CoolingTimeDiagram
import com.example.ui.components.DewPointDiagram
import com.example.ui.components.IndustrialCard
import com.example.ui.components.RotorBowDiagram
import com.example.ui.components.SafetyDisclaimerBanner
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.StageBadgePill
import com.example.ui.components.SurgeMarginMapDiagram
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess

@Composable
fun PhenomenonDetailScreen(
    topic: PhenomenonTopic,
    settings: AppSettings,
    isCompleted: Boolean,
    isBookmarked: Boolean,
    onViewed: () -> Unit,
    onToggleComplete: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpen3DComponent: (TurbineComponentId) -> Unit,
    onOpenNextTopic: (PhenomenonTopicId) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    val selectedAnswers = remember(topic.id) { mutableStateMapOf<String, Int>() }

    LaunchedEffect(topic.id) { onViewed() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = topic.titleFa,
            subtitleEn = topic.titleEn,
            showEnglish = settings.showEnglishTerms,
            onBack = onBack,
            actions = {
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "نشان‌کردن مبحث",
                        tint = if (isBookmarked) IndustrialOrange else MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header overview card
            item(key = "header") {
                IndustrialCard(glowAccent = ElectricBlue) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StageBadgePill(topic.scopeBadgeFa, CyanAccent)
                            StageBadgePill("${topic.durationMinutes} دقیقه", IndustrialOrange)
                        }
                        Text(topic.titleFa, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                        if (settings.showEnglishTerms) {
                            Text(topic.titleEn, style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                        }
                        Text(topic.shortSummaryFa, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            // Dedicated interactive technical infographic for each of the 7 concepts
            item(key = "diagram") {
                when (topic.id) {
                    PhenomenonTopicId.COMPRESSOR_SURGE -> CompressorSurgeDiagram()
                    PhenomenonTopicId.COMPRESSOR_STALL -> CompressorStallDiagram()
                    PhenomenonTopicId.SURGE_MARGIN -> SurgeMarginMapDiagram()
                    PhenomenonTopicId.DEW_POINT -> DewPointDiagram()
                    PhenomenonTopicId.COOLING_TIME -> CoolingTimeDiagram()
                    PhenomenonTopicId.COOLDOWN -> CooldownTimelineDiagram()
                    PhenomenonTopicId.ROTOR_BOW -> RotorBowDiagram()
                }
            }

            // 1. تعریف ساده و قابل فهم
            item(key = "s1") {
                TopicTextCard(
                    number = 1,
                    titleFa = "تعریف ساده و قابل فهم",
                    bodyFa = topic.simpleDefinitionFa,
                    accent = CyanAccent
                )
            }

            // 2. توضیح فنی و تخصصی
            item(key = "s2") {
                TopicTextCard(
                    number = 2,
                    titleFa = "توضیح فنی و تخصصی",
                    bodyFa = topic.technicalExplanationFa,
                    accent = ElectricBlue
                )
            }

            // 3. مکانیزم فیزیکی یا ترمودینامیکی
            item(key = "s3") {
                TopicTextCard(
                    number = 3,
                    titleFa = "مکانیزم فیزیکی یا ترمودینامیکی وقوع پدیده",
                    bodyFa = topic.physicalMechanismFa,
                    accent = IndustrialOrange
                )
            }

            // 4. عوامل و شرایط ایجادکننده
            item(key = "s4") {
                TopicBulletCard(
                    number = 4,
                    titleFa = "عوامل و شرایط ایجادکننده",
                    items = topic.causesFa,
                    accent = StatusDanger
                )
            }

            // 5. روند وقوع مرحله‌به‌مرحله
            item(key = "s5") {
                TopicBulletCard(
                    number = 5,
                    titleFa = "روند وقوع پدیده به‌صورت مرحله‌به‌مرحله",
                    items = topic.stepByStepFa,
                    accent = CyanAccent,
                    bulletPrefix = ""
                )
            }

            // 6. اثرات بر عملکرد توربین گازی
            item(key = "s6") {
                TopicBulletCard(
                    number = 6,
                    titleFa = "اثرات بر عملکرد توربین گازی",
                    items = topic.effectsOnPerformanceFa,
                    accent = IndustrialOrange
                )
            }

            // 7. نشانه‌های قابل مشاهده برای اپراتور
            item(key = "s7") {
                TopicBulletCard(
                    number = 7,
                    titleFa = "نشانه‌های قابل مشاهده برای اپراتور",
                    items = topic.operatorSymptomsFa,
                    accent = StatusDanger
                )
            }

            // 8. پارامترها و تجهیزات ابزار دقیق مرتبط
            item(key = "s8") {
                TopicBulletCard(
                    number = 8,
                    titleFa = "پارامترها و تجهیزات ابزار دقیق مرتبط",
                    items = topic.instrumentationFa,
                    accent = ElectricBlue,
                    icon = Icons.Outlined.Sensors
                )
            }

            // 9. روش‌های پیشگیری و ملاحظات بهره‌برداری
            item(key = "s9") {
                TopicBulletCard(
                    number = 9,
                    titleFa = "روش‌های پیشگیری و ملاحظات بهره‌برداری",
                    items = topic.preventionAndOperationFa,
                    accent = StatusSuccess,
                    icon = Icons.Outlined.Shield
                )
            }

            // Optional technical comparison card
            if (topic.comparisonTitleFa != null && topic.comparisonRows.isNotEmpty()) {
                item(key = "comparison") {
                    ComparisonTableCard(titleFa = topic.comparisonTitleFa, rows = topic.comparisonRows)
                }
            }

            // 10. ارتباط موضوع با توربین Siemens SGT-600
            item(key = "s10") {
                TopicTextCard(
                    number = 10,
                    titleFa = "ارتباط موضوع با توربین Siemens SGT-600",
                    bodyFa = topic.sgt600RelationFa,
                    accent = CyanAccent
                )
            }

            // 11. مثال کاربردی از محیط واقعی نیروگاه
            item(key = "s11") {
                TopicTextCard(
                    number = 11,
                    titleFa = "یک مثال کاربردی از محیط واقعی نیروگاه",
                    bodyFa = topic.realWorldExampleFa,
                    accent = IndustrialOrange
                )
            }

            // 12. نکات مهمی که اپراتور باید به خاطر بسپارد
            item(key = "s12") {
                TopicBulletCard(
                    number = 12,
                    titleFa = "نکات مهمی که اپراتور باید به خاطر بسپارد",
                    items = topic.operatorKeyTakeawaysFa,
                    accent = StatusSuccess,
                    icon = Icons.Outlined.Lightbulb
                )
            }

            // 3D cross-navigation link
            topic.relatedComponentId?.let { compId ->
                item(key = "link_3d") {
                    OutlinedButton(
                        onClick = { onOpen3DComponent(compId) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Outlined.ViewInAr, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("مشاهده بخش مرتبط (${compId.titleFa}) در مدل سه‌بعدی", color = CyanAccent)
                    }
                }
            }

            // 13. آزمون ارزیابی یادگیری
            item(key = "s13_quiz") {
                TopicQuizSection(
                    questions = topic.quizQuestions,
                    selectedAnswers = selectedAnswers,
                    onSelect = { qId, idx ->
                        if (qId !in selectedAnswers) selectedAnswers[qId] = idx
                    },
                    onReset = { selectedAnswers.clear() }
                )
            }

            // Technical references & reliability note
            item(key = "references") {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Outlined.MenuBook, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(18.dp))
                            Text("منابع فنی و اعتبارسنجی محتوا", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                        }
                        topic.referencesFa.forEach { ref ->
                            Text("• $ref", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Safety disclaimer
            item(key = "disclaimer") {
                SafetyDisclaimerBanner(
                    textFa = "این بخش صرفاً آموزشی است و جایگزین دستورالعمل‌های رسمی بهره‌برداری و تعمیرات سازنده (OEM) یا رویه‌های ایمنی نیروگاه نیست."
                )
            }

            // Footer actions: complete + next topic
            item(key = "footer_actions") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onToggleComplete,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) StatusSuccess else ElectricBlue
                        )
                    ) {
                        Icon(
                            if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isCompleted) "تکمیل‌شده" else "ثبت به‌عنوان تکمیل‌شده")
                    }
                    topic.nextTopicId?.let { nextId ->
                        OutlinedButton(
                            onClick = { onOpenNextTopic(nextId) },
                            modifier = Modifier.weight(0.75f)
                        ) {
                            Text("مبحث بعدی")
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicTextCard(
    number: Int,
    titleFa: String,
    bodyFa: String,
    accent: Color
) {
    IndustrialCard(borderColor = accent.copy(alpha = 0.35f)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "$number. $titleFa",
                style = MaterialTheme.typography.titleMedium,
                color = accent
            )
            Text(
                text = bodyFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun TopicBulletCard(
    number: Int,
    titleFa: String,
    items: List<String>,
    accent: Color,
    bulletPrefix: String = "• ",
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    IndustrialCard(borderColor = accent.copy(alpha = 0.35f)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (icon != null) {
                    Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                }
                Text(
                    text = "$number. $titleFa",
                    style = MaterialTheme.typography.titleMedium,
                    color = accent
                )
            }
            items.forEach { line ->
                Text(
                    text = "$bulletPrefix$line",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

@Composable
private fun ComparisonTableCard(
    titleFa: String,
    rows: List<PhenomenonComparisonRow>
) {
    IndustrialCard(glowAccent = CyanAccent) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(titleFa, style = MaterialTheme.typography.titleMedium, color = CyanAccent)
            rows.forEachIndexed { idx, row ->
                if (idx > 0) HorizontalDivider(color = Color(0xFF213C5A))
                Text(row.aspectFa, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = ElectricBlue.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(row.leftLabelFa, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = CyanAccent)
                            Text(row.leftValueFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = IndustrialOrange.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, IndustrialOrange.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(row.rightLabelFa, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = IndustrialOrange)
                            Text(row.rightValueFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicQuizSection(
    questions: List<PhenomenonQuizQuestion>,
    selectedAnswers: Map<String, Int>,
    onSelect: (String, Int) -> Unit,
    onReset: () -> Unit
) {
    val answeredCount = questions.count { it.id in selectedAnswers }
    val correctCount = questions.count { selectedAnswers[it.id] == it.correctIndex }

    IndustrialCard(glowAccent = IndustrialOrange) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Outlined.Quiz, contentDescription = null, tint = IndustrialOrange)
                    Text("13. آزمون ارزیابی یادگیری", style = MaterialTheme.typography.titleMedium, color = IndustrialOrange)
                }
                if (answeredCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFF0A1A2D),
                        modifier = Modifier.clickable { onReset() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Outlined.Refresh, contentDescription = "شروع مجدد آزمون", tint = CyanAccent, modifier = Modifier.size(14.dp))
                            Text("تلاش مجدد", style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                        }
                    }
                }
            }

            if (answeredCount == questions.size) {
                val pct = (correctCount * 100) / questions.size.coerceAtLeast(1)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = (if (pct >= 75) StatusSuccess else IndustrialOrange).copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, (if (pct >= 75) StatusSuccess else IndustrialOrange).copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "نتیجه: $correctCount پاسخ صحیح از ${questions.size} سؤال ($pct٪)",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (pct >= 75) StatusSuccess else IndustrialOrange,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            questions.forEachIndexed { qIdx, q ->
                val picked = selectedAnswers[q.id]
                val revealed = picked != null
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "سؤال ${qIdx + 1}: ${q.promptFa}",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    q.optionsFa.forEachIndexed { oIdx, opt ->
                        val isPicked = picked == oIdx
                        val isRight = oIdx == q.correctIndex
                        val bg = when {
                            revealed && isRight -> StatusSuccess.copy(alpha = 0.2f)
                            revealed && isPicked && !isRight -> StatusDanger.copy(alpha = 0.2f)
                            else -> Color(0xFF0A1A2D)
                        }
                        val brd = when {
                            revealed && isRight -> StatusSuccess
                            revealed && isPicked && !isRight -> StatusDanger
                            else -> Color(0xFF213C5A)
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !revealed) { onSelect(q.id, oIdx) },
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(1.dp, brd)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(opt, style = MaterialTheme.typography.bodySmall, color = Color(0xFFEAF1F8), modifier = Modifier.weight(1f))
                                if (revealed && isRight) {
                                    Icon(Icons.Outlined.CheckCircle, contentDescription = "پاسخ صحیح", tint = StatusSuccess, modifier = Modifier.size(18.dp))
                                } else if (revealed && isPicked && !isRight) {
                                    Icon(Icons.Outlined.Close, contentDescription = "پاسخ اشتباه", tint = StatusDanger, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                    if (revealed) {
                        Text(
                            text = "توضیح فنی: ${q.explanationFa}",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyanAccent,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                if (qIdx < questions.lastIndex) {
                    Spacer(modifier = Modifier.height(2.dp))
                    HorizontalDivider(color = Color(0xFF1D3550))
                }
            }
        }
    }
}
