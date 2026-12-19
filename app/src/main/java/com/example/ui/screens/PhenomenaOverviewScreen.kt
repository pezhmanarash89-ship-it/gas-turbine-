package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.AcUnit
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.TurbinePhenomenaContent
import com.example.data.local.BookmarkEntity
import com.example.data.local.LessonProgressEntity
import com.example.domain.model.AppSettings
import com.example.domain.model.PhenomenonCategoryId
import com.example.domain.model.PhenomenonTopic
import com.example.domain.model.PhenomenonTopicId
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
fun PhenomenaOverviewScreen(
    settings: AppSettings,
    progressMap: Map<String, LessonProgressEntity>,
    bookmarks: List<BookmarkEntity>,
    onOpenTopic: (PhenomenonTopicId) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var showHeroZoom by remember { mutableStateOf(false) }

    val topics = TurbinePhenomenaContent.allTopics
    val completedCount = topics.count { progressMap[it.id.storageId]?.isCompleted == true }
    val progress = if (topics.isNotEmpty()) completedCount.toFloat() / topics.size else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "مفاهیم تخصصی توربین گازی",
            subtitleEn = "Gas Turbine Phenomena & Engineering Concepts",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "phenomena_hero") {
                SectionHeroBanner(
                    imageRes = R.drawable.turbine_anatomy_cutaway,
                    contentDescription = "ساختار و اجزای توربین گازی",
                    accentColor = CyanAccent,
                    height = null,
                    aspectRatio = 16f / 9f,
                    contentScale = ContentScale.Fit,
                    showZoomHint = true,
                    onClick = { showHeroZoom = true }
                )
            }

            item(key = "phenomena_progress") {
                IndustrialCard(glowAccent = ElectricBlue) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("پیشرفت مطالعه مفاهیم تخصصی", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                            Text(
                                "$completedCount / ${topics.size} مبحث",
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold),
                                color = CyanAccent
                            )
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                            color = CyanAccent,
                            trackColor = extra.border
                        )
                        Text(
                            "شامل ۵ دسته‌بندی تخصصی، ۷ درس کامل، نمودارهای تعاملی و ۲۸ سؤال آزمون آفلاین با مرجعیت آموزشی Siemens SGT-600.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item(key = "phenomena_disclaimer") {
                SafetyDisclaimerBanner(
                    textFa = "توضیحات این بخش کاملاً آموزشی است و بین اصول عمومی توربین گازی و نکات وابسته به پیکربندی SGT-600 تفکیک قائل می‌شود. هیچ حد حفاظتی یا عدد OEM تاییدنشده‌ای فرض نشده است.",
                    accentColor = IndustrialOrange
                )
            }

            PhenomenonCategoryId.entries.forEach { category ->
                val catTopics = TurbinePhenomenaContent.topicsForCategory(category)
                val catColor = categoryAccent(category)
                val catIcon = categoryIcon(category)

                item(key = "cat_${category.name}") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(catColor.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(catIcon, contentDescription = category.titleFa, tint = catColor, modifier = Modifier.size(22.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "دسته ${category.orderIndex}: ${category.titleFa}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            if (settings.showEnglishTerms) {
                                Text(
                                    text = category.titleEn,
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                    color = catColor
                                )
                            }
                            Text(
                                text = category.subtitleFa,
                                style = MaterialTheme.typography.labelSmall,
                                color = extra.textMuted
                            )
                        }
                    }
                }

                items(catTopics, key = { it.id.storageId }) { topic ->
                    val isDone = progressMap[topic.id.storageId]?.isCompleted == true
                    val isSaved = bookmarks.any { it.itemKey == "PHENOMENON_${topic.id.storageId}" }
                    PhenomenonTopicCard(
                        topic = topic,
                        accent = catColor,
                        isCompleted = isDone,
                        isBookmarked = isSaved,
                        showEnglish = settings.showEnglishTerms,
                        onClick = { onOpenTopic(topic.id) }
                    )
                }
            }
        }
    }

    if (showHeroZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.turbine_anatomy_cutaway,
            titleFa = "مفاهیم تخصصی توربین گازی",
            subtitleEn = "Gas Turbine Anatomy & Engineering Concepts",
            contentDescription = "ساختار و اجزای توربین گازی",
            onDismiss = { showHeroZoom = false }
        )
    }
}

@Composable
private fun PhenomenonTopicCard(
    topic: PhenomenonTopic,
    accent: Color,
    isCompleted: Boolean,
    isBookmarked: Boolean,
    showEnglish: Boolean,
    onClick: () -> Unit
) {
    IndustrialCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("phenomenon_card_${topic.id.storageId}"),
        borderColor = if (isCompleted) StatusSuccess.copy(alpha = 0.5f) else accent.copy(alpha = 0.35f),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isCompleted) StatusSuccess.copy(alpha = 0.18f) else accent.copy(alpha = 0.15f),
                border = BorderStroke(1.dp, (if (isCompleted) StatusSuccess else accent).copy(alpha = 0.45f)),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isCompleted) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = "تکمیل‌شده", tint = StatusSuccess)
                    } else {
                        Text(
                            "${topic.id.orderIndex}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = accent
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = topic.titleFa,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (isBookmarked) {
                        Icon(
                            Icons.Filled.Bookmark,
                            contentDescription = "نشان‌شده",
                            tint = IndustrialOrange,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                if (showEnglish) {
                    Text(
                        text = topic.titleEn,
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = accent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = topic.shortSummaryFa,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    StageBadgePill("${topic.durationMinutes} دقیقه", CyanAccent)
                    StageBadgePill("${topic.quizQuestions.size} سؤال آزمون", IndustrialOrange)
                }
            }

            Spacer(modifier = Modifier.width(2.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "بازکردن ${topic.titleFa}",
                tint = accent
            )
        }
    }
}

private fun categoryAccent(category: PhenomenonCategoryId): Color = when (category) {
    PhenomenonCategoryId.COMPRESSOR_INSTABILITIES -> StatusDanger
    PhenomenonCategoryId.COMPRESSOR_PERFORMANCE -> ElectricBlue
    PhenomenonCategoryId.THERMAL_CONDENSATION -> CyanAccent
    PhenomenonCategoryId.SHUTDOWN_COOLING -> IndustrialOrange
    PhenomenonCategoryId.ROTOR_MECHANICS -> StatusSuccess
}

private fun categoryIcon(category: PhenomenonCategoryId): ImageVector = when (category) {
    PhenomenonCategoryId.COMPRESSOR_INSTABILITIES -> Icons.Outlined.Air
    PhenomenonCategoryId.COMPRESSOR_PERFORMANCE -> Icons.Outlined.AutoGraph
    PhenomenonCategoryId.THERMAL_CONDENSATION -> Icons.Outlined.WaterDrop
    PhenomenonCategoryId.SHUTDOWN_COOLING -> Icons.Outlined.AcUnit
    PhenomenonCategoryId.ROTOR_MECHANICS -> Icons.Outlined.Sync
}
