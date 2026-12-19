package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LessonProgressEntity
import com.example.domain.model.AppSettings
import com.example.domain.model.Lesson
import com.example.ui.components.AcademyLogoHeader
import com.example.ui.components.IndustrialCard
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors

@Composable
fun HomeScreen(
    settings: AppSettings,
    lessons: List<Lesson>,
    progressMap: Map<String, LessonProgressEntity>,
    completedLessonsCount: Int,
    lastViewedLesson: Lesson?,
    onOpen3DViewer: () -> Unit,
    onOpenTurbines: () -> Unit,
    onOpenCourses: () -> Unit,
    onOpenAuxiliary: () -> Unit,
    onOpenTroubleshooting: () -> Unit,
    onOpenSimulator: () -> Unit,
    onOpenExams: () -> Unit,
    onOpenPhenomena: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val extra = LocalTurbineColors.current
    val overallProgress = if (lessons.isNotEmpty()) completedLessonsCount.toFloat() / lessons.size else 0f
    val resumeLesson = lastViewedLesson ?: lessons.first()
    val resumeProgress = if (progressMap[resumeLesson.id]?.isCompleted == true) 1f
    else (progressMap[resumeLesson.id]?.scrollFraction ?: 0.25f)
    val recommendedLessons = lessons.filter { progressMap[it.id]?.isCompleted != true }.take(4)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        // Header + Welcome + Hero Banner matching Image 2
        item {
            Box(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        AcademyLogoHeader()
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = onOpenSearch,
                                modifier = Modifier.testTag("home_search_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = "جستجو",
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                            IconButton(
                                onClick = onOpenBookmarks,
                                modifier = Modifier.testTag("home_bookmarks_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.BookmarkBorder,
                                    contentDescription = "نشان‌شده‌ها",
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                            IconButton(
                                onClick = onOpenSettings,
                                modifier = Modifier.testTag("home_settings_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Settings,
                                    contentDescription = "تنظیمات",
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "به آکادمی توربین‌های گازی خوش آمدید!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "از شناخت اجزا تا تسلط بر بهره‌برداری و عیب‌یابی",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Dramatic Hero Gas Turbine Banner with smooth edge fade
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(196.dp)
                            .clickable(onClick = onOpenTurbines)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.turbine_hero_banner),
                            contentDescription = "تصویر برش‌خورده توربین گازی صنعتی",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0f to extra.bgDeep.copy(alpha = 0.72f),
                                        0.24f to Color.Transparent,
                                        0.72f to Color.Transparent,
                                        1f to extra.bgDeep
                                    )
                                )
                        )
                        // Subtle bottom-start progress chip inside hero
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            shape = RoundedCornerShape(50),
                            color = Color(0xFF071426).copy(alpha = 0.85f),
                            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = "سطح فعلی: ${settings.preferredLevel.titleFa} • ${(overallProgress * 100).toInt()}٪ پیشرفت",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFFF4F7FB),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // Featured SGT-600 3D Banner matching Image 2
        item {
            IndustrialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .testTag("home_featured_sgt600_card"),
                glowAccent = ElectricBlue,
                onClick = onOpen3DViewer
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(listOf(ElectricBlue, CyanAccent))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.PlayArrow,
                            contentDescription = "شروع آموزش سه‌بعدی",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "آموزش سه‌بعدی توربین SGT-600",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "کاوش تعاملی و انیمیشن جریان هوا",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyanAccent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Image(
                        painter = painterResource(id = R.drawable.turbine_wireframe_thumb),
                        contentDescription = "پیش‌نمایش سه‌بعدی وایرفریم توربین",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(86.dp)
                            .height(54.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 2x3 Module Grid matching Image 2
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeModuleTile(
                        titleFa = "دوره‌ها و آموزش‌ها",
                        subtitleFa = "مسیر یادگیری تخصصی",
                        icon = Icons.Outlined.School,
                        accent = ElectricBlue,
                        onClick = onOpenCourses,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_courses")
                    )
                    HomeModuleTile(
                        titleFa = "آزمون‌ها",
                        subtitleFa = "ارزیابی دانش شما (۳۶ سوال)",
                        icon = Icons.Outlined.AssignmentTurnedIn,
                        accent = CyanAccent,
                        onClick = onOpenExams,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_exams")
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeModuleTile(
                        titleFa = "عیب‌یابی و تشخیص",
                        subtitleFa = "درخت تصمیم و سناریوها",
                        icon = Icons.Outlined.Build,
                        accent = CyanAccent,
                        onClick = onOpenTroubleshooting,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_troubleshooting")
                    )
                    HomeModuleTile(
                        titleFa = "شبیه‌ساز آموزشی",
                        subtitleFa = "چرخه برایتون و روغن",
                        icon = Icons.Outlined.Speed,
                        accent = IndustrialOrange,
                        onClick = onOpenSimulator,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_simulator")
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeModuleTile(
                        titleFa = "آموزش سه‌بعدی",
                        subtitleFa = "کاوش تعاملی ۱۲ جزء",
                        icon = Icons.Outlined.ViewInAr,
                        accent = ElectricBlue,
                        onClick = onOpen3DViewer,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_3d")
                    )
                    HomeModuleTile(
                        titleFa = "سیستم‌های جانبی",
                        subtitleFa = "روغن، سوخت، استارت، کنترل",
                        icon = Icons.Outlined.AccountTree,
                        accent = CyanAccent,
                        onClick = onOpenAuxiliary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_auxiliary")
                    )
                }
            }
        }

        // Featured Gas Turbine Phenomena & Engineering Concepts Card
        item {
            IndustrialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .testTag("home_phenomena_card"),
                glowAccent = CyanAccent,
                onClick = onOpenPhenomena
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(listOf(ElectricBlue, CyanAccent))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AutoGraph,
                            contentDescription = "مفاهیم تخصصی توربین گازی",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "مفاهیم تخصصی توربین گازی",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "آشنایی با پدیده‌های آیرودینامیکی، حرارتی و مکانیکی مؤثر بر عملکرد توربین گازی",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "۵ دسته • ۷ مبحث تعاملی • ۲۸ سؤال آزمون",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanAccent
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "ورود به بخش مفاهیم تخصصی",
                        tint = CyanAccent
                    )
                }
            }
        }

        // Last Viewed Lesson Progress Card matching Image 2 bottom card
        item {
            IndustrialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .testTag("home_resume_lesson_card"),
                onClick = { onOpenLesson(resumeLesson.id) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.turbine_blades_thumb),
                        contentDescription = "پره‌های کمپرسور توربین",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(96.dp)
                            .height(68.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "آخرین درس مشاهده‌شده",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = resumeLesson.titleFa,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "پیشرفت: ${(resumeProgress * 100).toInt()}٪",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFontFamily
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { resumeProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(50)),
                            color = CyanAccent,
                            trackColor = extra.border
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "ادامه درس",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Recommended lessons strip
        if (recommendedLessons.isNotEmpty()) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "دروس پیشنهادی برای شما",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "مشاهده همه",
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanAccent,
                        modifier = Modifier
                            .clickable(onClick = onOpenCourses)
                            .padding(vertical = 8.dp, horizontal = 4.dp)
                    )
                }
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(recommendedLessons, key = { it.id }) { lesson ->
                        IndustrialCard(
                            modifier = Modifier.width(230.dp),
                            onClick = { onOpenLesson(lesson.id) }
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "${lesson.level.titleFa} • ${lesson.durationMinutes} دقیقه",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (lesson.level.name == "BEGINNER") CyanAccent else IndustrialOrange
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = lesson.titleFa,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (settings.showEnglishTerms) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = lesson.titleEn,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFontFamily
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeModuleTile(
    titleFa: String,
    subtitleFa: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IndustrialCard(
        modifier = modifier.height(84.dp),
        borderColor = accent.copy(alpha = 0.28f),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = titleFa,
                    tint = accent,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titleFa,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitleFa,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
