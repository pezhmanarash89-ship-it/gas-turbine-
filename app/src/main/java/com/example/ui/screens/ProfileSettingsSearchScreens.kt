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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.BookmarkRemove
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LockClock
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.TurbinePhenomenaContent
import com.example.data.local.BookmarkEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.RecentActivityEntity
import com.example.domain.model.AppSettings
import com.example.domain.model.ContentPackage
import com.example.domain.model.LearningLevel
import com.example.domain.model.Lesson
import com.example.domain.model.TroubleshootingScenario
import com.example.domain.model.TurbineComponent3D
import com.example.domain.model.TurbineComponentId
import com.example.domain.model.TurbineModelSpec
import com.example.ui.components.IndustrialCard
import com.example.ui.components.MetricPillTile
import com.example.ui.components.ProgressRing
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SectionHeroBanner
import com.example.ui.components.StageBadgePill
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess

@Composable
fun ProfileProgressScreen(
    settings: AppSettings,
    lessons: List<Lesson>,
    progressMap: Map<String, LessonProgressEntity>,
    attempts: List<QuizAttemptEntity>,
    bookmarks: List<BookmarkEntity>,
    recent: List<RecentActivityEntity>,
    packages: List<ContentPackage>,
    onOpenLesson: (String) -> Unit,
    onOpenPhenomenon: (String) -> Unit = {},
    onOpenBookmarks: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val extra = LocalTurbineColors.current
    val completed = lessons.count { progressMap[it.id]?.isCompleted == true }
    val begDone = lessons.count { it.level == LearningLevel.BEGINNER && progressMap[it.id]?.isCompleted == true }
    val begTotal = lessons.count { it.level == LearningLevel.BEGINNER }
    val proDone = lessons.count { it.level == LearningLevel.PROFESSIONAL && progressMap[it.id]?.isCompleted == true }
    val proTotal = lessons.count { it.level == LearningLevel.PROFESSIONAL }
    val avgScore = if (attempts.isNotEmpty()) attempts.map { it.scorePercent }.average().toInt() else 0
    val pct = if (lessons.isNotEmpty()) completed.toFloat() / lessons.size else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "حساب من و پیشرفت یادگیری",
            subtitleEn = "Offline Progress & Packages",
            showEnglish = settings.showEnglishTerms,
            actions = {
                IconButton(onClick = onOpenSettings) {
                    Icon(Icons.Outlined.Settings, contentDescription = "تنظیمات", tint = CyanAccent)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "profile_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_exams_1797627799015,
                    contentDescription = "گزارش پیشرفت و ارزیابی یادگیری",
                    badgeTextFa = "کارنامه آفلاین",
                    captionFa = "پیگیری پیشرفت دوره‌ها و نتایج آزمون‌ها",
                    accentColor = CyanAccent,
                    height = 132.dp
                )
            }
            item {
                IndustrialCard(glowAccent = ElectricBlue) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ProgressRing(
                            progress = pct,
                            size = 86.dp,
                            centerLabel = "${(pct * 100).toInt()}%"
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            StageBadgePill("سطح انتخابی: ${settings.preferredLevel.titleFa}", CyanAccent)
                            Text("آکادمی آفلاین (بدون نیاز به ورود)", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                            Text("تمام پیشرفت شما روی حافظه دستگاه ذخیره می‌شود.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricPillTile("دروس تکمیل‌شده", "$completed/${lessons.size}", "", StatusSuccess, Modifier.weight(1f))
                    MetricPillTile("میانگین آزمون", "$avgScore", "%", IndustrialOrange, Modifier.weight(1f))
                    MetricPillTile("نشان‌شده‌ها", "${bookmarks.size}", "", CyanAccent, Modifier.weight(1f))
                }
            }

            // Track breakdown bars
            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("پیشرفت به تفکیک سطح", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                        TrackBar("مسیر مقدماتی", begDone, begTotal, CyanAccent)
                        TrackBar("مسیر تخصصی و صنعتی", proDone, proTotal, IndustrialOrange)
                    }
                }
            }

            // Bookmarks quick card
            item {
                IndustrialCard(onClick = onOpenBookmarks) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Outlined.Bookmark, contentDescription = null, tint = IndustrialOrange)
                            Text("مطالب نشان‌شده (${bookmarks.size})", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                        }
                        Text("مشاهده", style = MaterialTheme.typography.labelMedium, color = CyanAccent)
                    }
                }
            }

            // Recent activity
            if (recent.isNotEmpty()) {
                item {
                    Text("فعالیت‌های اخیر", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                }
                items(recent.take(5), key = { it.activityKey }) { act ->
                    IndustrialCard(onClick = {
                        when (act.itemType) {
                            "LESSON" -> onOpenLesson(act.itemId)
                            "PHENOMENON" -> onOpenPhenomenon(act.itemId)
                        }
                    }) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Outlined.History, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(20.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(act.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                if (settings.showEnglishTerms) {
                                    Text(act.subtitleEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }

            // Modular Monetization-Ready Packages (No fake payments)
            item {
                Text("بسته‌های آموزشی (معماری آماده توسعه)", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
            }
            items(packages, key = { it.id }) { pkg ->
                IndustrialCard(glowAccent = if (pkg.isIncludedOffline) StatusSuccess else null) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            if (pkg.isIncludedOffline) Icons.Outlined.CheckCircle else Icons.Outlined.LockClock,
                            contentDescription = null,
                            tint = if (pkg.isIncludedOffline) StatusSuccess else IndustrialOrange
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(pkg.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text(pkg.subtitleFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(4.dp))
                            StageBadgePill(
                                "${pkg.statusFa} • ${pkg.estimatedSizeMb}",
                                if (pkg.isIncludedOffline) StatusSuccess else IndustrialOrange
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrackBar(title: String, done: Int, total: Int, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                "$done / $total",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                color = color
            )
        }
        LinearProgressIndicator(
            progress = { if (total > 0) done.toFloat() / total else 0f },
            modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
            color = color,
            trackColor = LocalTurbineColors.current.border
        )
    }
}

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onToggleDarkTheme: (Boolean) -> Unit,
    onToggleEnglish: (Boolean) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onAnimSpeedChange: (Float) -> Unit,
    onLevelChange: (LearningLevel) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var showResetDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "تنظیمات اپلیکیشن",
            subtitleEn = "Settings & Offline Storage",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "settings_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_simulator_1797627797638,
                    contentDescription = "تنظیمات محیط کنترل و نمایش آکادمی",
                    badgeTextFa = "پیکربندی",
                    captionFa = "سفارشی‌سازی ظاهر، فونت و سرعت شبیه‌سازی سه‌بعدی",
                    accentColor = ElectricBlue,
                    height = 122.dp
                )
            }
            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SettingSwitchRow("تم تاریک صنعتی (Dark Mode)", settings.isDarkTheme, onToggleDarkTheme)
                        SettingSwitchRow("نمایش اصطلاحات فنی انگلیسی", settings.showEnglishTerms, onToggleEnglish)
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("اندازه فونت: ${(settings.fontScale * 100).toInt()}٪", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0.9f to "کوچک", 1.0f to "عادی", 1.15f to "بزرگ", 1.25f to "خیلی بزرگ").forEach { (sc, lbl) ->
                                FilterChip(
                                    selected = kotlin.math.abs(settings.fontScale - sc) < 0.03f,
                                    onClick = { onFontScaleChange(sc) },
                                    label = { Text(lbl) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "سرعت پیش‌فرض انیمیشن سه‌بعدی: ${"%.1f".format(settings.defaultAnimationSpeed)}x",
                            style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                            color = IndustrialOrange
                        )
                        Slider(
                            value = settings.defaultAnimationSpeed,
                            onValueChange = onAnimSpeedChange,
                            valueRange = 0.4f..2.5f,
                            colors = SliderDefaults.colors(thumbColor = IndustrialOrange, activeTrackColor = IndustrialOrange)
                        )
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("سطح آموزشی ترجیحی", style = MaterialTheme.typography.titleSmall, color = ElectricBlue)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LearningLevel.entries.forEach { lvl ->
                                FilterChip(
                                    selected = settings.preferredLevel == lvl,
                                    onClick = { onLevelChange(lvl) },
                                    label = { Text(lvl.titleFa) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                IndustrialCard {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Outlined.Storage, contentDescription = null, tint = CyanAccent)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("حافظه آفلاین اپلیکیشن", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text("تمام دروس، تصاویر، مدل سه‌بعدی و ۳۶ سوال آزمون به صورت محلی در دستگاه فعال هستند.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                IndustrialCard {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Outlined.Info, contentDescription = null, tint = ElectricBlue)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("درباره آکادمی توربین گازی", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text("نسخه 1.0.0 • زبان فارسی (RTL) • معماری آفلاین‌محور ماژولار", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = { showResetDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = StatusDanger.copy(alpha = 0.2f)),
                    border = BorderStroke(1.dp, StatusDanger.copy(alpha = 0.6f))
                ) {
                    Icon(Icons.Outlined.DeleteOutline, contentDescription = null, tint = StatusDanger)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("پاک‌سازی پیشرفت و سوابق آزمون", color = StatusDanger)
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("پاک‌سازی سوابق؟") },
            text = { Text("تمام دروس تکمیل‌شده، نتایج آزمون‌ها و نشان‌شده‌ها از حافظه محلی حذف می‌شوند.") },
            confirmButton = {
                TextButton(onClick = {
                    onResetProgress()
                    showResetDialog = false
                }) {
                    Text("پاک‌سازی", color = StatusDanger)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("انصراف")
                }
            }
        )
    }
}

@Composable
private fun SettingSwitchRow(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun SearchScreen(
    settings: AppSettings,
    lessons: List<Lesson>,
    components: List<TurbineComponent3D>,
    models: List<TurbineModelSpec>,
    scenarios: List<TroubleshootingScenario>,
    onOpenLesson: (String) -> Unit,
    onOpenTurbine: (String) -> Unit,
    onOpen3DComponent: (TurbineComponentId) -> Unit,
    onOpenTroubleshooting: () -> Unit,
    onOpenPhenomenon: (String) -> Unit = {},
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var query by remember { mutableStateOf("") }
    val q = query.trim().lowercase()

    val matchedLessons = remember(q) {
        if (q.isEmpty()) lessons.take(4)
        else lessons.filter {
            it.titleFa.lowercase().contains(q) || it.titleEn.lowercase().contains(q) || it.summaryFa.lowercase().contains(q)
        }
    }
    val matchedComponents = remember(q) {
        if (q.isEmpty()) emptyList()
        else components.filter {
            it.id.titleFa.lowercase().contains(q) || it.id.titleEn.lowercase().contains(q)
        }
    }
    val matchedModels = remember(q) {
        if (q.isEmpty()) emptyList()
        else models.filter { it.nameFa.lowercase().contains(q) || it.nameEn.lowercase().contains(q) }
    }
    val matchedScenarios = remember(q) {
        if (q.isEmpty()) emptyList()
        else scenarios.filter { it.titleFa.lowercase().contains(q) || it.titleEn.lowercase().contains(q) }
    }
    val matchedPhenomena = remember(q) {
        if (q.isEmpty()) emptyList()
        else TurbinePhenomenaContent.allTopics.filter {
            it.titleFa.lowercase().contains(q) || it.titleEn.lowercase().contains(q) || it.shortSummaryFa.lowercase().contains(q)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "جستجو در آکادمی",
            subtitleEn = "Offline Technical Search",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("جستجو: SGT-600، کمپرسور، روغن‌کاری، یاتاقان...") },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = CyanAccent) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (q.isEmpty()) {
                item(key = "search_hero_banner") {
                    SectionHeroBanner(
                        imageRes = R.drawable.turbine_hero_banner,
                        contentDescription = "جستجو در مرجع توربین‌های گازی",
                        badgeTextFa = "جستجوی آفلاین",
                        captionFa = "دروس، اجزای سه‌بعدی، مدل‌ها و سناریوهای عیب‌یابی",
                        accentColor = CyanAccent,
                        height = 122.dp
                    )
                }
            }
            if (matchedModels.isNotEmpty()) {
                item { Text("مدل‌های توربین", style = MaterialTheme.typography.labelLarge, color = CyanAccent) }
                items(matchedModels) { m ->
                    IndustrialCard(onClick = { onOpenTurbine(m.id) }) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(m.nameFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text(m.nameEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            if (matchedComponents.isNotEmpty()) {
                item { Text("اجزای مدل سه‌بعدی", style = MaterialTheme.typography.labelLarge, color = IndustrialOrange) }
                items(matchedComponents) { c ->
                    IndustrialCard(onClick = { onOpen3DComponent(c.id) }) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(c.id.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text(c.id.titleEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            if (matchedLessons.isNotEmpty()) {
                item { Text("دروس آموزشی", style = MaterialTheme.typography.labelLarge, color = ElectricBlue) }
                items(matchedLessons) { l ->
                    IndustrialCard(onClick = { onOpenLesson(l.id) }) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Outlined.School, contentDescription = null, tint = CyanAccent)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(l.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                Text(l.titleEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
            if (matchedScenarios.isNotEmpty()) {
                item { Text("سناریوهای عیب‌یابی", style = MaterialTheme.typography.labelLarge, color = StatusDanger) }
                items(matchedScenarios) { s ->
                    IndustrialCard(onClick = onOpenTroubleshooting) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(s.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text(s.titleEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            if (matchedPhenomena.isNotEmpty()) {
                item { Text("مفاهیم تخصصی توربین گازی", style = MaterialTheme.typography.labelLarge, color = CyanAccent) }
                items(matchedPhenomena) { p ->
                    IndustrialCard(onClick = { onOpenPhenomenon(p.id.storageId) }) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(p.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text(p.titleEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookmarksScreen(
    bookmarks: List<BookmarkEntity>,
    onOpenLesson: (String) -> Unit,
    onOpenPhenomenon: (String) -> Unit = {},
    onRemoveBookmark: (BookmarkEntity) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "مطالب نشان‌شده",
            subtitleEn = "Saved Bookmarks",
            onBack = onBack
        )
        if (bookmarks.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_courses_1797627798772,
                    contentDescription = "مطالب نشان‌شده آکادمی",
                    badgeTextFa = "نشان‌شده‌ها",
                    captionFa = "دسترسی سریع به دروس و نکات کلیدی ذخیره‌شده",
                    accentColor = IndustrialOrange,
                    height = 126.dp
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Outlined.Bookmark, contentDescription = null, tint = extra.textMuted, modifier = Modifier.size(48.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text("هنوز موردی نشان نشده است", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                Text("در صفحه هر درس می‌توانید آیکون نشان‌کردن را لمس کنید تا اینجا ذخیره شود.", style = MaterialTheme.typography.bodySmall, color = extra.textMuted)
                Spacer(modifier = Modifier.weight(1f))
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "bookmarks_hero_banner") {
                    SectionHeroBanner(
                        imageRes = R.drawable.img_banner_courses_1797627798772,
                        contentDescription = "مطالب نشان‌شده آکادمی",
                        badgeTextFa = "نشان‌شده‌ها",
                        captionFa = "دسترسی سریع به دروس و نکات کلیدی ذخیره‌شده",
                        accentColor = IndustrialOrange,
                        height = 126.dp
                    )
                }
                items(bookmarks, key = { it.itemKey }) { bm ->
                    IndustrialCard(onClick = {
                        when (bm.itemType) {
                            "LESSON" -> onOpenLesson(bm.itemId)
                            "PHENOMENON" -> onOpenPhenomenon(bm.itemId)
                        }
                    }) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Outlined.Bookmark, contentDescription = null, tint = IndustrialOrange)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(bm.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                Text(bm.subtitleEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onRemoveBookmark(bm) }) {
                                Icon(Icons.Outlined.BookmarkRemove, contentDescription = "حذف نشان", tint = StatusDanger)
                            }
                        }
                    }
                }
            }
        }
    }
}
