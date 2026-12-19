package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.LockClock
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.ui.platform.testTag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AppSettings
import com.example.domain.model.QuizCategory
import com.example.domain.model.TurbineModelSpec
import com.example.ui.components.FullScreenZoomableImageDialog
import com.example.ui.components.IndustrialCard
import com.example.ui.components.SafetyDisclaimerBanner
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
fun TurbineCatalogScreen(
    settings: AppSettings,
    models: List<TurbineModelSpec>,
    onSelectModel: (String) -> Unit,
    onOpen3D: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var showCatalogZoom by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "کاتالوگ مدل‌های توربین گازی",
            subtitleEn = "Modular Turbine Catalog",
            showEnglish = settings.showEnglishTerms
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SectionHeroBanner(
                    imageRes = R.drawable.turbine_hero_banner,
                    contentDescription = "نمای برش‌خورده توربین گازی صنعتی",
                    badgeTextFa = "کاتالوگ مهندسی",
                    captionFa = "مرجع معرفی و مقایسه مدل‌های توربین گازی",
                    accentColor = CyanAccent,
                    height = 158.dp,
                    showZoomHint = true,
                    onClick = { showCatalogZoom = true }
                )
            }
            item {
                SafetyDisclaimerBanner(
                    textFa = "در این کاتالوگ تنها مشخصات عمومی تاییدشده سازندگان نمایش داده می‌شود. مقادیری که در اسناد عمومی موجود نیستند صراحتاً با عنوان «ناموجود» علامت‌گذاری شده‌اند.",
                    accentColor = CyanAccent
                )
            }
            items(models, key = { it.id }) { model ->
                IndustrialCard(
                    modifier = Modifier.fillMaxWidth(),
                    glowAccent = if (model.isFeaturedAvailable) ElectricBlue else null,
                    onClick = { onSelectModel(model.id) }
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        if (model.isFeaturedAvailable) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(142.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0xFF040D19))
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.turbine_anatomy_cutaway),
                                    contentDescription = model.nameFa,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize()
                                )
                                StageBadgePill(
                                    labelFa = model.statusBadgeFa,
                                    color = StatusSuccess,
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                StageBadgePill(
                                    labelFa = model.statusBadgeFa,
                                    color = IndustrialOrange
                                )
                                Icon(
                                    imageVector = Icons.Outlined.LockClock,
                                    contentDescription = "بسته آتی",
                                    tint = IndustrialOrange,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        Text(
                            text = model.nameFa,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (settings.showEnglishTerms) {
                            Text(
                                text = "${model.nameEn} • ${model.manufacturer}",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = CyanAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = model.summaryFa,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StageBadgePill(labelFa = model.categoryFa, color = ElectricBlue)
                            if (model.isFeaturedAvailable) {
                                Button(
                                    onClick = onOpen3D,
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.ViewInAr,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text("نمای سه‌بعدی", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    if (showCatalogZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.turbine_hero_banner,
            titleFa = "کاتالوگ مدل‌های توربین گازی",
            subtitleEn = "Industrial Gas Turbine Cutaway",
            contentDescription = "نمای برش‌خورده توربین گازی صنعتی",
            onDismiss = { showCatalogZoom = false }
        )
    }
}

@Composable
fun TurbineDetailScreen(
    model: TurbineModelSpec,
    settings: AppSettings,
    onBack: () -> Unit,
    onOpen3D: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onStartRelatedQuiz: (QuizCategory) -> Unit,
    onOpenAxialCompressor: () -> Unit = {}
) {
    val extra = LocalTurbineColors.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var showDetailBannerZoom by remember { mutableStateOf(false) }
    val detailBannerRes = if (model.isFeaturedAvailable) R.drawable.turbine_anatomy_cutaway else R.drawable.turbine_hero_banner
    val tabs = listOf("معرفی", "مشخصات عمومی", "عملکرد و اجزا", "نگهداری و عیب‌یابی", "واژه‌نامه")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = model.nameFa,
            subtitleEn = model.nameEn,
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = extra.bgSecondary,
            contentColor = CyanAccent,
            edgePadding = 12.dp
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, style = MaterialTheme.typography.labelLarge) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "detail_hero_banner") {
                SectionHeroBanner(
                    imageRes = detailBannerRes,
                    contentDescription = if (model.isFeaturedAvailable) "ساختار و اجزای توربین گازی SGT-600" else model.nameFa,
                    badgeTextFa = if (!model.isFeaturedAvailable) model.statusBadgeFa else null,
                    captionFa = if (!model.isFeaturedAvailable) model.nameFa else null,
                    accentColor = if (model.isFeaturedAvailable) CyanAccent else IndustrialOrange,
                    height = if (model.isFeaturedAvailable) null else 148.dp,
                    aspectRatio = if (model.isFeaturedAvailable) 16f / 9f else null,
                    contentScale = if (model.isFeaturedAvailable) ContentScale.Fit else ContentScale.Crop,
                    showZoomHint = true,
                    onClick = { showDetailBannerZoom = true }
                )
            }
            when (selectedTab) {
                0 -> {
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                StageBadgePill(
                                    labelFa = model.statusBadgeFa,
                                    color = if (model.isFeaturedAvailable) StatusSuccess else IndustrialOrange
                                )
                                Text(model.summaryFa, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground)
                                Text(model.architectureFa, style = MaterialTheme.typography.bodySmall, color = CyanAccent)
                            }
                        }
                    }
                    item {
                        SafetyDisclaimerBanner(
                            textFa = model.sourceCitationFa,
                            accentColor = ElectricBlue
                        )
                    }
                    if (model.isFeaturedAvailable) {
                        item {
                            AxialCompressorEntryCard(
                                showEnglish = settings.showEnglishTerms,
                                onClick = onOpenAxialCompressor
                            )
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = onOpen3D,
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                            ) {
                                Icon(Icons.Outlined.ViewInAr, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("مدل سه‌بعدی")
                            }
                            model.relatedQuizCategory?.let { cat ->
                                Button(
                                    onClick = { onStartRelatedQuiz(cat) },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange)
                                ) {
                                    Icon(Icons.Outlined.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text("آزمون مرتبط", color = Color(0xFF2B1600))
                                }
                            }
                        }
                    }
                    if (model.relatedLessonIds.isNotEmpty()) {
                        item {
                            Text("دروس مرتبط", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                        }
                        items(model.relatedLessonIds) { lid ->
                            IndustrialCard(onClick = { onOpenLesson(lid) }) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(Icons.Outlined.School, contentDescription = null, tint = CyanAccent)
                                    Text("باز کردن درس آموزشی مرتبط ($lid)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                }
                1 -> {
                    item {
                        SafetyDisclaimerBanner(
                            textFa = "منبع: ${model.sourceCitationFa}",
                            accentColor = CyanAccent
                        )
                    }
                    if (model.isFeaturedAvailable) {
                        item {
                            AxialCompressorEntryCard(
                                showEnglish = settings.showEnglishTerms,
                                onClick = onOpenAxialCompressor
                            )
                        }
                    }
                    items(model.specs) { spec ->
                        IndustrialCard {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(spec.labelFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                    if (settings.showEnglishTerms) {
                                        Text(spec.labelEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    if (spec.sourceNoteFa.isNotEmpty()) {
                                        Text(spec.sourceNoteFa, style = MaterialTheme.typography.labelSmall, color = extra.textMuted)
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (spec.isVerifiedPublic) ElectricBlue.copy(alpha = 0.16f) else IndustrialOrange.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, if (spec.isVerifiedPublic) ElectricBlue.copy(alpha = 0.5f) else IndustrialOrange.copy(alpha = 0.5f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        if (spec.isVerifiedPublic) {
                                            Icon(Icons.Outlined.Verified, contentDescription = null, tint = CyanAccent, modifier = Modifier.size(14.dp))
                                        }
                                        Text(
                                            spec.value,
                                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold),
                                            color = if (spec.isVerifiedPublic) MaterialTheme.colorScheme.onBackground else IndustrialOrange
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                2 -> {
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("اصول عملکرد", style = MaterialTheme.typography.titleMedium, color = CyanAccent)
                                model.operatingPrinciplesFa.forEach {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(18.dp))
                                        Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("اجزای اصلی", style = MaterialTheme.typography.titleMedium, color = ElectricBlue)
                                model.mainComponentsFa.forEach {
                                    Text("• $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                    if (model.isFeaturedAvailable) {
                        item {
                            AxialCompressorEntryCard(
                                showEnglish = settings.showEnglishTerms,
                                onClick = onOpenAxialCompressor
                            )
                        }
                    }
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("یادداشت‌های سیستم‌های جانبی", style = MaterialTheme.typography.titleMedium, color = IndustrialOrange)
                                model.auxiliaryNotesFa.forEach {
                                    Text("• $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                }
                3 -> {
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("مرور نگهداری و تعمیرات", style = MaterialTheme.typography.titleMedium, color = CyanAccent)
                                model.maintenanceOverviewFa.forEach {
                                    Text("• $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                    item {
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("محورهای آموزشی عیب‌یابی", style = MaterialTheme.typography.titleMedium, color = IndustrialOrange)
                                model.troubleshootingHighlightsFa.forEach {
                                    Text("• $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                }
                            }
                        }
                    }
                    item {
                        SafetyDisclaimerBanner(
                            textFa = "محتوای نگهداری و عیب‌یابی صرفاً آموزشی است و جایگزین دستورالعمل‌های رسمی OEM نیست."
                        )
                    }
                }
                4 -> {
                    items(model.glossaryTerms) { (term, def) ->
                        IndustrialCard {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(term, style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(def, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                            }
                        }
                    }
                }
            }
        }
    }
    if (showDetailBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = detailBannerRes,
            titleFa = model.nameFa,
            subtitleEn = model.nameEn,
            contentDescription = model.nameFa,
            onDismiss = { showDetailBannerZoom = false }
        )
    }
}

@Composable
private fun AxialCompressorEntryCard(
    showEnglish: Boolean,
    onClick: () -> Unit
) {
    IndustrialCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sgt600_axial_compressor_entry_card"),
        glowAccent = ElectricBlue,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.axial_compressor_overview),
                contentDescription = "کمپرسور محوری SGT-600",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(width = 108.dp, height = 61.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Column(modifier = Modifier.weight(1f)) {
                StageBadgePill("بخش تخصصی جدید", CyanAccent)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "کمپرسور محوری",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (showEnglish) {
                    Text(
                        text = "Axial Compressor • 10 Stages",
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = CyanAccent
                    )
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "باز کردن بخش کمپرسور محوری",
                tint = CyanAccent
            )
        }
    }
}

