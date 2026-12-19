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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.QuizAttemptEntity
import com.example.domain.model.AppSettings
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizCategory
import com.example.domain.model.QuizDifficulty
import com.example.ui.components.FullScreenZoomableImageDialog
import com.example.ui.components.IndustrialCard
import com.example.ui.components.ProgressRing
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SectionHeroBanner
import com.example.ui.components.StageBadgePill
import com.example.ui.components.StageChevronStrip
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess
import com.example.ui.viewmodel.ActiveQuizState

@Composable
fun QuizScreen(
    settings: AppSettings,
    totalQuestionBank: Int,
    attempts: List<QuizAttemptEntity>,
    activeQuiz: ActiveQuizState?,
    onStartQuiz: (QuizCategory?, QuizDifficulty?, Int) -> Unit,
    onStartWrongReview: (List<String>) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPrevQuestion: () -> Unit,
    onCloseQuiz: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current

    if (activeQuiz != null) {
        if (activeQuiz.isFinished) {
            QuizResultView(
                quiz = activeQuiz,
                onReviewWrong = { wrongIds -> onStartWrongReview(wrongIds) },
                onDone = onCloseQuiz
            )
        } else {
            QuizPlayView(
                quiz = activeQuiz,
                onSelectOption = onSelectOption,
                onNext = onNextQuestion,
                onPrev = onPrevQuestion,
                onExit = onCloseQuiz
            )
        }
        return
    }

    var selectedCategory by remember { mutableStateOf<QuizCategory?>(null) }
    var selectedDifficulty by remember { mutableStateOf<QuizDifficulty?>(null) }
    var selectedCount by remember { mutableStateOf(10) }
    var showQuizBannerZoom by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "آزمون‌های فنی و ارزیابی",
            subtitleEn = "Technical Assessment Engine ($totalQuestionBank Qs)",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "quiz_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_exams_1797627799015,
                    contentDescription = "ارزیابی فنی و نقشه هولوگرافیک روتور توربین گازی",
                    badgeTextFa = "ارزیابی دانش فنی",
                    captionFa = "بانک $totalQuestionBank سوال تخصصی با ذخیره آفلاین نتایج",
                    accentColor = StatusSuccess,
                    height = 158.dp,
                    showZoomHint = true,
                    onClick = { showQuizBannerZoom = true }
                )
            }
            item {
                IndustrialCard(glowAccent = ElectricBlue) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.AssignmentTurnedIn, contentDescription = null, tint = CyanAccent)
                            Text("پیکربندی آزمون جدید", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                        }
                        Text("موضوع:", style = MaterialTheme.typography.labelLarge, color = CyanAccent)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedCategory == null,
                                    onClick = { selectedCategory = null },
                                    label = { Text("همه مباحث") }
                                )
                            }
                            items(QuizCategory.entries) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat.titleFa) }
                                )
                            }
                        }

                        Text("سطح دشواری:", style = MaterialTheme.typography.labelLarge, color = IndustrialOrange)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            FilterChip(
                                selected = selectedDifficulty == null,
                                onClick = { selectedDifficulty = null },
                                label = { Text("همه") }
                            )
                            QuizDifficulty.entries.forEach { d ->
                                FilterChip(
                                    selected = selectedDifficulty == d,
                                    onClick = { selectedDifficulty = d },
                                    label = { Text(d.titleFa) }
                                )
                            }
                        }

                        Text("تعداد سوالات:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(5, 10, 20, 36).forEach { count ->
                                FilterChip(
                                    selected = selectedCount == count,
                                    onClick = { selectedCount = count },
                                    label = { Text("$count") }
                                )
                            }
                        }

                        Button(
                            onClick = { onStartQuiz(selectedCategory, selectedDifficulty, selectedCount) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                        ) {
                            Icon(Icons.Outlined.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("شروع آزمون تصادفی")
                        }
                    }
                }
            }

            if (attempts.isNotEmpty()) {
                item {
                    Text("تاریخچه آزمون‌های انجام‌شده", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                }
                items(attempts, key = { it.id }) { att ->
                    val scoreColor = when {
                        att.scorePercent >= 80 -> StatusSuccess
                        att.scorePercent >= 55 -> IndustrialOrange
                        else -> StatusDanger
                    }
                    val wrongIds = att.wrongQuestionIdsCsv.split(",").filter { it.isNotBlank() }
                    IndustrialCard {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(att.titleFa, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                                    Text(
                                        "${att.correctAnswers} صحیح از ${att.totalQuestions} • ${att.difficultyName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                StageBadgePill("${att.scorePercent}%", scoreColor)
                            }
                            if (wrongIds.isNotEmpty()) {
                                OutlinedButton(
                                    onClick = { onStartWrongReview(wrongIds) },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("مرور ${wrongIds.size} پاسخ اشتباه", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            } else {
                item {
                    IndustrialCard {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Outlined.AssignmentTurnedIn, contentDescription = null, tint = extra.textMuted, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("هنوز آزمونی ثبت نشده است", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
                            Text("اولین آزمون خود را از بالا شروع کنید تا نتایج به صورت آفلاین ذخیره شوند.", style = MaterialTheme.typography.bodySmall, color = extra.textMuted)
                        }
                    }
                }
            }
        }
    }
    if (showQuizBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.img_banner_exams_1797627799015,
            titleFa = "آزمون‌های فنی و ارزیابی",
            subtitleEn = "Gas Turbine Technical Assessment",
            contentDescription = "ارزیابی فنی و نقشه هولوگرافیک روتور توربین گازی",
            onDismiss = { showQuizBannerZoom = false }
        )
    }
}

@Composable
private fun QuizPlayView(
    quiz: ActiveQuizState,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onExit: () -> Unit
) {
    val extra = LocalTurbineColors.current
    val q = quiz.questions[quiz.currentIndex]
    val selected = quiz.selectedAnswers[quiz.currentIndex]
    val revealed = quiz.currentIndex in quiz.revealedIndices

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = quiz.titleFa,
            subtitleEn = "سوال ${quiz.currentIndex + 1} از ${quiz.questions.size}",
            onBack = onExit
        )
        LinearProgressIndicator(
            progress = { (quiz.currentIndex + 1).toFloat() / quiz.questions.size },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = CyanAccent,
            trackColor = extra.border
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StageBadgePill(q.category.titleFa, CyanAccent)
                    StageBadgePill(q.difficulty.titleFa, IndustrialOrange)
                    if (q.type == QuestionType.TRUE_FALSE) {
                        StageBadgePill("صحیح / غلط", ElectricBlue)
                    } else if (q.type == QuestionType.STAGE_DIAGRAM) {
                        StageBadgePill("سوال تصویری", StatusSuccess)
                    }
                }
            }

            if (q.diagramHighlightStage != null) {
                item {
                    StageChevronStrip(activeStage = q.diagramHighlightStage)
                }
            }

            item {
                IndustrialCard {
                    Text(
                        text = q.promptFa,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(q.optionsFa.size) { idx ->
                val isPicked = selected == idx
                val isRight = idx == q.correctIndex
                val bgColor = when {
                    revealed && isRight -> StatusSuccess.copy(alpha = 0.2f)
                    revealed && isPicked && !isRight -> StatusDanger.copy(alpha = 0.2f)
                    isPicked -> ElectricBlue.copy(alpha = 0.22f)
                    else -> extra.cardBg
                }
                val borderColor = when {
                    revealed && isRight -> StatusSuccess
                    revealed && isPicked && !isRight -> StatusDanger
                    isPicked -> ElectricBlue
                    else -> extra.border
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !revealed) { onSelectOption(idx) },
                    shape = RoundedCornerShape(14.dp),
                    color = bgColor,
                    border = BorderStroke(1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = q.optionsFa[idx],
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f)
                        )
                        if (revealed && isRight) {
                            Icon(Icons.Outlined.CheckCircle, contentDescription = "پاسخ صحیح", tint = StatusSuccess)
                        } else if (revealed && isPicked && !isRight) {
                            Icon(Icons.Outlined.Close, contentDescription = "پاسخ اشتباه", tint = StatusDanger)
                        }
                    }
                }
            }

            if (revealed) {
                item {
                    val correct = selected == q.correctIndex
                    IndustrialCard(glowAccent = if (correct) StatusSuccess else IndustrialOrange) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (correct) "پاسخ صحیح! عالی بود" else "پاسخ نادرست — توضیح فنی:",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (correct) StatusSuccess else IndustrialOrange
                            )
                            Text(q.explanationFa, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onPrev,
                enabled = quiz.currentIndex > 0,
                modifier = Modifier.weight(0.45f)
            ) {
                Text("قبلی")
            }
            Button(
                onClick = onNext,
                enabled = revealed,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
            ) {
                Text(if (quiz.currentIndex == quiz.questions.lastIndex) "پایان و ثبت نتیجه" else "سوال بعدی")
            }
        }
    }
}

@Composable
private fun QuizResultView(
    quiz: ActiveQuizState,
    onReviewWrong: (List<String>) -> Unit,
    onDone: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var correctCount = 0
    val wrongIds = mutableListOf<String>()
    quiz.questions.forEachIndexed { idx, q ->
        if (quiz.selectedAnswers[idx] == q.correctIndex) correctCount++ else wrongIds.add(q.id)
    }
    val pct = if (quiz.questions.isNotEmpty()) (correctCount * 100) / quiz.questions.size else 0
    val accent = when {
        pct >= 80 -> StatusSuccess
        pct >= 55 -> IndustrialOrange
        else -> StatusDanger
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        IndustrialCard(glowAccent = accent) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("نتیجه آزمون ثبت شد", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                ProgressRing(
                    progress = pct / 100f,
                    size = 116.dp,
                    strokeWidth = 10.dp,
                    activeColor = accent,
                    centerLabel = "$pct%"
                )
                Text(
                    text = "$correctCount پاسخ صحیح از ${quiz.questions.size} سوال",
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily, fontWeight = FontWeight.Bold),
                    color = accent
                )
                Text(
                    text = when {
                        pct >= 80 -> "تسلط بسیار خوبی روی این مبحث دارید!"
                        pct >= 55 -> "عملکرد قابل قبول است؛ مرور پاسخ‌های اشتباه پیشنهاد می‌شود."
                        else -> "پیشنهاد می‌شود دروس مرتبط و مدل سه‌بعدی را مجدداً مرور کنید."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (wrongIds.isNotEmpty()) {
                    Button(
                        onClick = { onReviewWrong(wrongIds) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange)
                    ) {
                        Text("مرور ${wrongIds.size} سوال اشتباه", color = Color(0xFF2B1600))
                    }
                }
                Button(
                    onClick = onDone,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                ) {
                    Text("بازگشت به مرکز آزمون‌ها")
                }
            }
        }
    }
}
