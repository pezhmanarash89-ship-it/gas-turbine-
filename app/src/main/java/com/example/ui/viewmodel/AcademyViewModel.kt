package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.TurbinePhenomenaContent
import com.example.data.local.AcademyRepository
import com.example.data.local.BookmarkEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.RecentActivityEntity
import com.example.data.local.TurbineAcademyDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.domain.model.AppSettings
import com.example.domain.model.LearningLevel
import com.example.domain.model.PhenomenonTopicId
import com.example.domain.model.QuizCategory
import com.example.domain.model.QuizDifficulty
import com.example.domain.model.QuizQuestion
import com.example.domain.model.SimulatorInputs
import com.example.domain.model.SimulatorOutputs
import com.example.domain.model.TurbineComponentId
import com.example.simulator.TurbineSimulatorEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ActiveQuizState(
    val titleFa: String = "آزمون جامع",
    val categoryName: String = "ALL",
    val difficultyName: String = "ALL",
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val revealedIndices: Set<Int> = emptySet(),
    val isFinished: Boolean = false
)

data class SimTrendPoint(
    val exhaustTempC: Float,
    val pressureRatio: Float,
    val oilTempC: Float
)

class AcademyViewModel(application: Application) : AndroidViewModel(application) {
    private val db = TurbineAcademyDatabase.getInstance(application)
    val repository = AcademyRepository(db)
    private val prefsRepo = UserPreferencesRepository(application)

    val settings: StateFlow<AppSettings> = prefsRepo.settingsFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        AppSettings()
    )

    val lessonProgressMap: StateFlow<Map<String, LessonProgressEntity>> =
        repository.lessonProgressFlow
            .map { list -> list.associateBy { it.lessonId } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val quizAttempts: StateFlow<List<QuizAttemptEntity>> =
        repository.quizAttemptsFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentActivities: StateFlow<List<RecentActivityEntity>> =
        repository.recentActivitiesFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarks: StateFlow<List<BookmarkEntity>> =
        repository.bookmarksFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Simulator state + rolling trend buffer
    private val _simInputs = MutableStateFlow(SimulatorInputs())
    val simInputs: StateFlow<SimulatorInputs> = _simInputs.asStateFlow()

    private val _simOutputs = MutableStateFlow(TurbineSimulatorEngine.compute(SimulatorInputs()))
    val simOutputs: StateFlow<SimulatorOutputs> = _simOutputs.asStateFlow()

    private val initialOut = _simOutputs.value
    private val _simHistory = MutableStateFlow(
        List(12) { SimTrendPoint(initialOut.exhaustTempC, initialOut.pressureRatio, initialOut.lubeOilTempC) }
    )
    val simHistory: StateFlow<List<SimTrendPoint>> = _simHistory.asStateFlow()

    // Active quiz session state
    private val _activeQuiz = MutableStateFlow<ActiveQuizState?>(null)
    val activeQuiz: StateFlow<ActiveQuizState?> = _activeQuiz.asStateFlow()

    // Selected 3D component (allows cross-navigation from Lessons/Troubleshooting)
    private val _focus3DComponent = MutableStateFlow<TurbineComponentId?>(null)
    val focus3DComponent: StateFlow<TurbineComponentId?> = _focus3DComponent.asStateFlow()

    fun setFocus3DComponent(id: TurbineComponentId?) {
        _focus3DComponent.value = id
    }

    fun updateSimInputs(transform: (SimulatorInputs) -> SimulatorInputs) {
        val next = transform(_simInputs.value)
        _simInputs.value = next
        val out = TurbineSimulatorEngine.compute(next)
        _simOutputs.value = out
        _simHistory.update { hist ->
            (hist + SimTrendPoint(out.exhaustTempC, out.pressureRatio, out.lubeOilTempC)).takeLast(24)
        }
    }

    fun resetSimulator() {
        updateSimInputs { SimulatorInputs() }
    }

    // Lesson progress & bookmarks
    fun markLessonViewed(lessonId: String) {
        val lesson = repository.getLessonById(lessonId) ?: return
        viewModelScope.launch {
            val existing = lessonProgressMap.value[lessonId]
            if (existing?.isCompleted == true) {
                repository.recordRecent("LESSON", lesson.id, lesson.titleFa, lesson.titleEn)
            } else {
                repository.markLessonViewed(lesson, existing?.scrollFraction ?: 0.25f)
            }
        }
    }

    fun toggleLessonCompleted(lessonId: String) {
        val lesson = repository.getLessonById(lessonId) ?: return
        val currentlyCompleted = lessonProgressMap.value[lessonId]?.isCompleted == true
        viewModelScope.launch {
            repository.setLessonCompleted(lesson, !currentlyCompleted)
        }
    }

    fun markPhenomenonViewed(topicId: PhenomenonTopicId) {
        val topic = TurbinePhenomenaContent.byId(topicId)
        viewModelScope.launch {
            val existing = lessonProgressMap.value[topic.id.storageId]
            if (existing?.isCompleted == true) {
                repository.recordRecent("PHENOMENON", topic.id.storageId, topic.titleFa, topic.titleEn)
            } else {
                repository.markPhenomenonViewed(topic, existing?.scrollFraction ?: 0.25f)
            }
        }
    }

    fun togglePhenomenonCompleted(topicId: PhenomenonTopicId) {
        val topic = TurbinePhenomenaContent.byId(topicId)
        val currentlyCompleted = lessonProgressMap.value[topic.id.storageId]?.isCompleted == true
        viewModelScope.launch {
            repository.setPhenomenonCompleted(topic, !currentlyCompleted)
        }
    }

    fun toggleBookmark(itemType: String, itemId: String, titleFa: String, subtitleEn: String) {
        val key = "${itemType}_$itemId"
        val isBookmarked = bookmarks.value.any { it.itemKey == key }
        viewModelScope.launch {
            repository.toggleBookmark(itemType, itemId, titleFa, subtitleEn, isBookmarked)
        }
    }

    fun recordRecent(itemType: String, itemId: String, titleFa: String, subtitleEn: String) {
        viewModelScope.launch {
            repository.recordRecent(itemType, itemId, titleFa, subtitleEn)
        }
    }

    // Quiz engine
    fun startQuiz(
        category: QuizCategory? = null,
        difficulty: QuizDifficulty? = null,
        maxCount: Int = 10,
        customTitle: String? = null
    ) {
        val filtered = repository.quizQuestions.filter { q ->
            (category == null || q.category == category) &&
                (difficulty == null || q.difficulty == difficulty)
        }.shuffled()
        val chosen = if (filtered.isEmpty()) repository.quizQuestions.shuffled().take(maxCount)
        else filtered.take(maxCount.coerceAtMost(filtered.size))

        val title = customTitle ?: when {
            category != null && difficulty != null -> "${category.titleFa} • ${difficulty.titleFa}"
            category != null -> category.titleFa
            difficulty != null -> "آزمون سطح ${difficulty.titleFa}"
            else -> "آزمون جامع توربین گازی"
        }
        _activeQuiz.value = ActiveQuizState(
            titleFa = title,
            categoryName = category?.titleFa ?: "همه مباحث",
            difficultyName = difficulty?.titleFa ?: "ترکیبی",
            questions = chosen
        )
    }

    fun startWrongReviewQuiz(wrongQuestionIds: List<String>) {
        val subset = repository.quizQuestions.filter { it.id in wrongQuestionIds }
        if (subset.isEmpty()) return
        _activeQuiz.value = ActiveQuizState(
            titleFa = "مرور سوالات اشتباه",
            categoryName = "مرور هوشمند",
            difficultyName = "ترکیبی",
            questions = subset
        )
    }

    fun selectQuizOption(optionIndex: Int) {
        val quiz = _activeQuiz.value ?: return
        if (quiz.currentIndex in quiz.revealedIndices) return
        _activeQuiz.value = quiz.copy(
            selectedAnswers = quiz.selectedAnswers + (quiz.currentIndex to optionIndex),
            revealedIndices = quiz.revealedIndices + quiz.currentIndex
        )
    }

    fun nextQuizQuestion() {
        val quiz = _activeQuiz.value ?: return
        if (quiz.currentIndex < quiz.questions.lastIndex) {
            _activeQuiz.value = quiz.copy(currentIndex = quiz.currentIndex + 1)
        } else {
            finishQuiz()
        }
    }

    fun prevQuizQuestion() {
        val quiz = _activeQuiz.value ?: return
        if (quiz.currentIndex > 0) {
            _activeQuiz.value = quiz.copy(currentIndex = quiz.currentIndex - 1)
        }
    }

    private fun finishQuiz() {
        val quiz = _activeQuiz.value ?: return
        var correct = 0
        val wrongIds = mutableListOf<String>()
        quiz.questions.forEachIndexed { idx, q ->
            val picked = quiz.selectedAnswers[idx]
            if (picked == q.correctIndex) correct++ else wrongIds.add(q.id)
        }
        _activeQuiz.value = quiz.copy(isFinished = true)
        viewModelScope.launch {
            repository.saveQuizAttempt(
                titleFa = quiz.titleFa,
                categoryName = quiz.categoryName,
                difficultyName = quiz.difficultyName,
                totalQuestions = quiz.questions.size,
                correctAnswers = correct,
                wrongQuestionIds = wrongIds
            )
        }
    }

    fun closeActiveQuiz() {
        _activeQuiz.value = null
    }

    // Settings
    fun setDarkTheme(enabled: Boolean) = viewModelScope.launch { prefsRepo.setDarkTheme(enabled) }
    fun setShowEnglishTerms(enabled: Boolean) = viewModelScope.launch { prefsRepo.setShowEnglishTerms(enabled) }
    fun setFontScale(scale: Float) = viewModelScope.launch { prefsRepo.setFontScale(scale) }
    fun setDefaultAnimationSpeed(speed: Float) = viewModelScope.launch { prefsRepo.setDefaultAnimationSpeed(speed) }
    fun setPreferredLevel(level: LearningLevel) = viewModelScope.launch { prefsRepo.setPreferredLevel(level) }
    fun resetAllProgress() = viewModelScope.launch { repository.resetAllUserProgress() }
}
