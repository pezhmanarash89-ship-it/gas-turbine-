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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AppSettings
import com.example.domain.model.AuxiliarySystem
import com.example.domain.model.DiagnosticTreeNode
import com.example.domain.model.TroubleshootingScenario
import com.example.domain.model.TurbineComponentId
import com.example.ui.components.AuxiliarySchematicCanvas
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
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess

@Composable
fun AuxiliarySystemsScreen(
    settings: AppSettings,
    systems: List<AuxiliarySystem>,
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    val extra = LocalTurbineColors.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var showAuxBannerZoom by remember { mutableStateOf(false) }
    val active = systems[selectedTab.coerceIn(0, systems.lastIndex)]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "سیستم‌های جانبی توربین",
            subtitleEn = "Auxiliary Systems & Schematics",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = extra.bgSecondary,
            contentColor = CyanAccent,
            edgePadding = 12.dp
        ) {
            systems.forEachIndexed { idx, sys ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(sys.titleFa, style = MaterialTheme.typography.labelLarge) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "auxiliary_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_auxiliary_1797627796660,
                    contentDescription = "سیستم‌های جانبی روغن‌کاری و سوخت توربین گازی",
                    badgeTextFa = "سیستم‌های جانبی",
                    captionFa = "پایش روغن‌کاری، سوخت، استارت، فیلتراسیون و آب‌بندی",
                    accentColor = CyanAccent,
                    height = 158.dp,
                    showZoomHint = true,
                    onClick = { showAuxBannerZoom = true }
                )
            }
            item {
                IndustrialCard(glowAccent = CyanAccent) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.AccountTree, contentDescription = null, tint = CyanAccent)
                            Text(active.titleFa, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onBackground)
                        }
                        if (settings.showEnglishTerms) {
                            Text(active.titleEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = ElectricBlue)
                        }
                        Text(active.overviewFa, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }

            item {
                Text("شماتیک مفهومی و جریان کاری", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                Spacer(modifier = Modifier.height(6.dp))
                AuxiliarySchematicCanvas(type = active.type)
            }

            item {
                SafetyDisclaimerBanner(
                    textFa = active.modelCaveatFa,
                    accentColor = IndustrialOrange
                )
            }

            item {
                Text("اجزای اصلی و نقش هر بخش", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
            }

            items(active.components) { node ->
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(node.nameFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            if (settings.showEnglishTerms) {
                                Text(node.nameEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                            }
                        }
                        Text(node.roleFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("پایش کلیدی: ${node.monitoringNoteFa}", style = MaterialTheme.typography.labelSmall, color = IndustrialOrange)
                    }
                }
            }

            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("ارتباط اجزا", style = MaterialTheme.typography.titleSmall, color = StatusSuccess)
                        active.relationshipsFa.forEach {
                            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }

            if (active.relatedLessonIds.isNotEmpty()) {
                item {
                    Button(
                        onClick = { onOpenLesson(active.relatedLessonIds.first()) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                    ) {
                        Icon(Icons.Outlined.School, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("مطالعه درس مرتبط")
                    }
                }
            }
        }
    }
    if (showAuxBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.img_banner_auxiliary_1797627796660,
            titleFa = "سیستم‌های جانبی توربین",
            subtitleEn = "Auxiliary Lubrication & Fuel Skid",
            contentDescription = "سیستم‌های جانبی روغن‌کاری و سوخت توربین گازی",
            onDismiss = { showAuxBannerZoom = false }
        )
    }
}

@Composable
fun TroubleshootingScreen(
    settings: AppSettings,
    scenarios: List<TroubleshootingScenario>,
    treeNodes: Map<String, DiagnosticTreeNode>,
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onOpen3DComponent: (TurbineComponentId) -> Unit
) {
    val extra = LocalTurbineColors.current
    var showTreeMode by remember { mutableStateOf(false) }
    var showDiagBannerZoom by remember { mutableStateOf(false) }
    var expandedId by remember { mutableStateOf<String?>(scenarios.firstOrNull()?.id) }
    var currentNodeId by remember { mutableStateOf("root") }
    var historyPath by remember { mutableStateOf(listOf("root")) }

    val currentNode = treeNodes[currentNodeId] ?: treeNodes["root"]!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "عیب‌یابی و تشخیص آموزشی",
            subtitleEn = "Educational Diagnostics & Tree",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "troubleshooting_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_troubleshooting_1797627797580,
                    contentDescription = "عیب‌یابی ارتعاشات و حرارتی یاتاقان توربین گازی",
                    badgeTextFa = "تحلیل و عیب‌یابی",
                    captionFa = "پایش ارتعاشات، دما و درخت تصمیم آموزشی",
                    accentColor = IndustrialOrange,
                    height = 158.dp,
                    showZoomHint = true,
                    onClick = { showDiagBannerZoom = true }
                )
            }
            item {
                SafetyDisclaimerBanner(
                    textFa = "هشدار ایمنی: این بخش صرفاً یک راهنمای آموزشی است و هرگز جایگزین دستورالعمل‌های سازنده، روش‌های تعمیرات مجاز، مقررات ایمنی سایت یا قضاوت مهندسی متخصص نیست. هیچ‌گاه سیستم‌های حفاظتی را بای‌پس نکنید.",
                    accentColor = StatusDanger
                )
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !showTreeMode,
                        onClick = { showTreeMode = false },
                        label = { Text("سناریوها (${scenarios.size})") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ElectricBlue, selectedLabelColor = Color.White),
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = showTreeMode,
                        onClick = { showTreeMode = true },
                        label = { Text("درخت تصمیم تعاملی") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = IndustrialOrange, selectedLabelColor = Color(0xFF2B1600)),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (showTreeMode) {
                item {
                    IndustrialCard(glowAccent = IndustrialOrange) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                StageBadgePill("گام ${historyPath.size}", IndustrialOrange)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = extra.cardElevated,
                                    modifier = Modifier.clickable {
                                        currentNodeId = "root"
                                        historyPath = listOf("root")
                                    }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Outlined.RestartAlt, contentDescription = "شروع مجدد", tint = CyanAccent, modifier = Modifier.size(16.dp))
                                        Text("شروع مجدد", style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                                    }
                                }
                            }

                            if (currentNode.conclusionTitleFa == null) {
                                Text(
                                    currentNode.promptFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                currentNode.options.forEach { opt ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                currentNodeId = opt.nextNodeId
                                                historyPath = historyPath + opt.nextNodeId
                                            },
                                        shape = RoundedCornerShape(14.dp),
                                        color = ElectricBlue.copy(alpha = 0.14f),
                                        border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.5f))
                                    ) {
                                        Text(
                                            opt.labelFa,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onBackground,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                }
                            } else {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    color = StatusSuccess.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.55f))
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(currentNode.conclusionTitleFa, style = MaterialTheme.typography.titleMedium, color = StatusSuccess)
                                        Text(currentNode.conclusionDetailFa ?: "", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                }
                                currentNode.relatedScenarioId?.let { scId ->
                                    Button(
                                        onClick = {
                                            expandedId = scId
                                            showTreeMode = false
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                                    ) {
                                        Icon(Icons.Outlined.Build, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("مشاهده جزئیات کامل سناریو")
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                items(scenarios, key = { it.id }) { sc ->
                    val isOpen = expandedId == sc.id
                    IndustrialCard(
                        glowAccent = if (isOpen) CyanAccent else null,
                        onClick = { expandedId = if (isOpen) null else sc.id }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    StageBadgePill(sc.severityTagFa, IndustrialOrange)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(sc.titleFa, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                                    if (settings.showEnglishTerms) {
                                        Text(sc.titleEn, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily), color = CyanAccent)
                                    }
                                }
                                Icon(
                                    if (isOpen) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                    contentDescription = if (isOpen) "بستن" else "بازکردن",
                                    tint = CyanAccent
                                )
                            }
                            Text(sc.symptomFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                            AnimatedVisibility(visible = isOpen) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                                    Text("علل احتمالی", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                                    sc.possibleCausesFa.forEach {
                                        Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                    Text("منطق تحلیل مهندسی", style = MaterialTheme.typography.titleSmall, color = ElectricBlue)
                                    Text(sc.diagnosticReasoningFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                                    Text("مفاهیم بازرسی پیشنهادی", style = MaterialTheme.typography.titleSmall, color = StatusSuccess)
                                    sc.inspectionConceptsFa.forEach {
                                        Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                    Text("ملاحظات ایمنی", style = MaterialTheme.typography.titleSmall, color = StatusDanger)
                                    sc.safetyPrecautionsFa.forEach {
                                        Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        sc.relevantComponents.firstOrNull()?.let { compId ->
                                            Button(
                                                onClick = { onOpen3DComponent(compId) },
                                                modifier = Modifier.weight(1f),
                                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                                            ) {
                                                Icon(Icons.Outlined.ViewInAr, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("نمای سه‌بعدی", style = MaterialTheme.typography.labelMedium)
                                            }
                                        }
                                        sc.relatedLessonIds.firstOrNull()?.let { lid ->
                                            Button(
                                                onClick = { onOpenLesson(lid) },
                                                modifier = Modifier.weight(1f),
                                                colors = ButtonDefaults.buttonColors(containerColor = extra.cardElevated)
                                            ) {
                                                Icon(Icons.Outlined.School, contentDescription = null, modifier = Modifier.size(16.dp), tint = CyanAccent)
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("درس مرتبط", style = MaterialTheme.typography.labelMedium, color = CyanAccent)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    if (showDiagBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.img_banner_troubleshooting_1797627797580,
            titleFa = "عیب‌یابی و تشخیص آموزشی",
            subtitleEn = "Vibration & Thermal Diagnostics",
            contentDescription = "عیب‌یابی ارتعاشات و حرارتی یاتاقان توربین گازی",
            onDismiss = { showDiagBannerZoom = false }
        )
    }
}
