package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LessonProgressEntity
import com.example.domain.model.AppSettings
import com.example.domain.model.LearningLevel
import com.example.domain.model.Lesson
import com.example.domain.model.TurbineComponentId
import com.example.ui.components.FullScreenZoomableImageDialog
import com.example.ui.components.IndustrialCard
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SectionHeroBanner
import com.example.ui.components.StageBadgePill
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusSuccess

@Composable
fun LearningHubScreen(
    settings: AppSettings,
    lessons: List<Lesson>,
    progressMap: Map<String, LessonProgressEntity>,
    onOpenLesson: (String) -> Unit,
    onOpenAuxiliary: () -> Unit,
    onOpenTroubleshooting: () -> Unit,
    onOpenSimulator: () -> Unit,
    onOpenExams: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var selectedLevel by remember { mutableStateOf<LearningLevel?>(null) }
    var showHubBannerZoom by remember { mutableStateOf(false) }
    val filtered = remember(selectedLevel, lessons) {
        if (selectedLevel == null) lessons else lessons.filter { it.level == selectedLevel }
    }
    val completedCount = lessons.count { progressMap[it.id]?.isCompleted == true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "دوره‌ها و مسیرهای آموزشی",
            subtitleEn = "Structured Courses & Labs",
            showEnglish = settings.showEnglishTerms
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_courses_1797627798772,
                    contentDescription = "نمای برش‌خورده محفظه احتراق و مسیر آموزش توربین گازی",
                    badgeTextFa = "آکادمی تخصصی",
                    captionFa = "از آشنایی با اجزا تا تسلط بر بهره‌برداری و عیب‌یابی",
                    accentColor = CyanAccent,
                    height = 160.dp,
                    showZoomHint = true,
                    onClick = { showHubBannerZoom = true }
                )
            }
            // Progress summary
            item {
                IndustrialCard(glowAccent = ElectricBlue) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("پیشرفت کل دوره‌ها", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                            Text(
                                "$completedCount / ${lessons.size} درس",
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = CyanAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { if (lessons.isNotEmpty()) completedCount.toFloat() / lessons.size else 0f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = CyanAccent,
                            trackColor = extra.border
                        )
                    }
                }
            }

            // Quick access to auxiliary, troubleshooting, simulator, exams
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        QuickLabPill("سیستم‌های جانبی", Icons.Outlined.AccountTree, CyanAccent, onOpenAuxiliary)
                    }
                    item {
                        QuickLabPill("عیب‌یابی آموزشی", Icons.Outlined.Build, IndustrialOrange, onOpenTroubleshooting)
                    }
                    item {
                        QuickLabPill("شبیه‌ساز", Icons.Outlined.Speed, ElectricBlue, onOpenSimulator)
                    }
                    item {
                        QuickLabPill("آزمون‌های فنی", Icons.Outlined.AssignmentTurnedIn, StatusSuccess, onOpenExams)
                    }
                }
            }

            // Level filter chips
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedLevel == null,
                        onClick = { selectedLevel = null },
                        label = { Text("همه (${lessons.size})") }
                    )
                    FilterChip(
                        selected = selectedLevel == LearningLevel.BEGINNER,
                        onClick = { selectedLevel = LearningLevel.BEGINNER },
                        label = { Text("مقدماتی (۷)") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CyanAccent, selectedLabelColor = Color(0xFF04222A))
                    )
                    FilterChip(
                        selected = selectedLevel == LearningLevel.PROFESSIONAL,
                        onClick = { selectedLevel = LearningLevel.PROFESSIONAL },
                        label = { Text("تخصصی (۷)") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = IndustrialOrange, selectedLabelColor = Color(0xFF2B1600))
                    )
                }
            }

            items(filtered, key = { it.id }) { lesson ->
                val done = progressMap[lesson.id]?.isCompleted == true
                val accent = if (lesson.level == LearningLevel.BEGINNER) CyanAccent else IndustrialOrange
                IndustrialCard(onClick = { onOpenLesson(lesson.id) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (done) StatusSuccess.copy(alpha = 0.2f) else accent.copy(alpha = 0.16f),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                if (done) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "تکمیل‌شده", tint = StatusSuccess)
                                } else {
                                    Text(
                                        "${lesson.orderIndex}",
                                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold),
                                        color = accent
                                    )
                                }
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                StageBadgePill(lesson.level.titleFa, accent)
                                Text(
                                    "${lesson.durationMinutes} دقیقه",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(lesson.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            if (settings.showEnglishTerms) {
                                Text(
                                    lesson.titleEn,
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(lesson.summaryFa, style = MaterialTheme.typography.bodySmall, color = extra.textMuted)
                        }
                    }
                }
            }
        }
    }
    if (showHubBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.img_banner_courses_1797627798772,
            titleFa = "دوره‌ها و مسیرهای آموزشی",
            subtitleEn = "Structured Gas Turbine Courses",
            contentDescription = "نمای برش‌خورده محفظه احتراق و مسیر آموزش توربین گازی",
            onDismiss = { showHubBannerZoom = false }
        )
    }
}

@Composable
private fun QuickLabPill(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = accent.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(icon, contentDescription = label, tint = accent, modifier = Modifier.size(18.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onBackground)
        }
    }
}

@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    settings: AppSettings,
    isCompleted: Boolean,
    isBookmarked: Boolean,
    onViewed: () -> Unit,
    onToggleComplete: () -> Unit,
    onToggleBookmark: () -> Unit,
    onBack: () -> Unit,
    onOpen3DComponent: (TurbineComponentId) -> Unit,
    onOpenNextLesson: (String) -> Unit
) {
    val extra = LocalTurbineColors.current
    var showAnswer by remember(lesson.id) { mutableStateOf(false) }
    var showLessonBannerZoom by remember(lesson.id) { mutableStateOf(false) }
    val lessonBannerRes = remember(lesson.id) {
        when (lesson.id) {
            "l_beg_3" -> R.drawable.axial_compressor_overview
            "l_beg_2" -> R.drawable.img_banner_simulator_1797627797638
            "l_beg_4", "l_beg_5", "l_pro_2" -> R.drawable.img_banner_courses_1797627798772
            "l_beg_6", "l_pro_3", "l_pro_4", "l_pro_5" -> R.drawable.img_banner_auxiliary_1797627796660
            "l_pro_6", "l_pro_7" -> R.drawable.img_banner_troubleshooting_1797627797580
            else -> R.drawable.turbine_hero_banner
        }
    }
    val isLabeledDiagram = lessonBannerRes == R.drawable.axial_compressor_overview

    LaunchedEffect(lesson.id) { onViewed() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "درس ${lesson.orderIndex}: ${lesson.moduleTagFa}",
            subtitleEn = lesson.titleEn,
            showEnglish = settings.showEnglishTerms,
            onBack = onBack,
            actions = {
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "نشان‌کردن درس",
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
            item {
                SectionHeroBanner(
                    imageRes = lessonBannerRes,
                    contentDescription = lesson.titleFa,
                    badgeTextFa = if (!isLabeledDiagram) lesson.moduleTagFa else null,
                    accentColor = if (lesson.level == LearningLevel.BEGINNER) CyanAccent else IndustrialOrange,
                    height = if (isLabeledDiagram) null else 156.dp,
                    aspectRatio = if (isLabeledDiagram) 16f / 9f else null,
                    contentScale = if (isLabeledDiagram) ContentScale.Fit else ContentScale.Crop,
                    showZoomHint = true,
                    onClick = { showLessonBannerZoom = true }
                )
            }
            item {
                IndustrialCard(glowAccent = if (lesson.level == LearningLevel.BEGINNER) CyanAccent else IndustrialOrange) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        StageBadgePill(
                            labelFa = "${lesson.level.titleFa} • ${lesson.durationMinutes} دقیقه",
                            color = if (lesson.level == LearningLevel.BEGINNER) CyanAccent else IndustrialOrange
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(lesson.titleFa, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(lesson.summaryFa, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("اهداف یادگیری", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                        lesson.objectivesFa.forEach {
                            Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }

            items(lesson.sections) { sec ->
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(sec.headingFa, style = MaterialTheme.typography.titleMedium, color = ElectricBlue)
                        Text(sec.bodyFa, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground)
                        sec.formulaOrNote?.let { formula ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFF061221),
                                border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = formula,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = CyanAccent,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                        sec.bulletPointsFa.forEach {
                            Text("• $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            if (lesson.relatedComponents.isNotEmpty()) {
                item {
                    Text("اجزای مرتبط در مدل سه‌بعدی", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(lesson.relatedComponents) { compId ->
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = ElectricBlue.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.55f)),
                                modifier = Modifier.clickable { onOpen3DComponent(compId) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Outlined.ViewInAr, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(16.dp))
                                    Text(compId.titleFa, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("واژه‌نامه کلیدی درس", style = MaterialTheme.typography.titleSmall, color = IndustrialOrange)
                        lesson.keyTerms.forEach { (term, def) ->
                            Text(
                                text = "$term: $def",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }

            // Expandable knowledge review question
            item {
                IndustrialCard(onClick = { showAnswer = !showAnswer }) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("مرور دانش", style = MaterialTheme.typography.titleSmall, color = StatusSuccess)
                            Icon(
                                if (showAnswer) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                contentDescription = "نمایش پاسخ",
                                tint = StatusSuccess
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(lesson.reviewQuestionFa, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                        AnimatedVisibility(visible = showAnswer) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = StatusSuccess.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    lesson.reviewAnswerFa,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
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
                    lesson.nextLessonId?.let { nextId ->
                        OutlinedButton(
                            onClick = { onOpenNextLesson(nextId) },
                            modifier = Modifier.weight(0.7f)
                        ) {
                            Text("درس بعدی")
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
    if (showLessonBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = lessonBannerRes,
            titleFa = lesson.titleFa,
            subtitleEn = lesson.titleEn,
            contentDescription = lesson.titleFa,
            onDismiss = { showLessonBannerZoom = false }
        )
    }
}
