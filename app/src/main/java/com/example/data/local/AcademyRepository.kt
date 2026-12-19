package com.example.data.local

import com.example.data.content.AuxiliaryAndTroubleshootingContent
import com.example.data.content.Components3DContent
import com.example.data.content.LessonsContent
import com.example.data.content.QuizQuestionsContent
import com.example.data.content.TurbineModelsContent
import com.example.domain.model.AuxiliarySystem
import com.example.domain.model.ContentPackage
import com.example.domain.model.Lesson
import com.example.domain.model.PhenomenonTopic
import com.example.domain.model.QuizQuestion
import com.example.domain.model.TroubleshootingScenario
import com.example.domain.model.TurbineComponent3D
import com.example.domain.model.TurbineComponentId
import com.example.domain.model.TurbineModelSpec
import kotlinx.coroutines.flow.Flow

/**
 * Clean monetization-ready entitlement abstraction.
 * Ready for future Cafe Bazaar in-app billing integration without fake payments.
 */
interface EntitlementProvider {
    fun isPackageUnlocked(packageId: String): Boolean
}

class OfflineBaseEntitlementProvider : EntitlementProvider {
    override fun isPackageUnlocked(packageId: String): Boolean = packageId == "pkg_core"
}

class AcademyRepository(
    private val db: TurbineAcademyDatabase,
    val entitlementProvider: EntitlementProvider = OfflineBaseEntitlementProvider()
) {
    val lessons: List<Lesson> = LessonsContent.all
    val turbineModels: List<TurbineModelSpec> = TurbineModelsContent.models
    val contentPackages: List<ContentPackage> = TurbineModelsContent.contentPackages
    val components3D: List<TurbineComponent3D> = Components3DContent.all
    val auxiliarySystems: List<AuxiliarySystem> = AuxiliaryAndTroubleshootingContent.auxiliarySystems
    val troubleshootingScenarios: List<TroubleshootingScenario> = AuxiliaryAndTroubleshootingContent.scenarios
    val diagnosticTree = AuxiliaryAndTroubleshootingContent.diagnosticTree
    val quizQuestions: List<QuizQuestion> = QuizQuestionsContent.all

    val lessonProgressFlow: Flow<List<LessonProgressEntity>> = db.lessonProgressDao().observeAll()
    val quizAttemptsFlow: Flow<List<QuizAttemptEntity>> = db.quizAttemptDao().observeAll()
    val recentActivitiesFlow: Flow<List<RecentActivityEntity>> = db.recentActivityDao().observeRecent()
    val bookmarksFlow: Flow<List<BookmarkEntity>> = db.bookmarkDao().observeAll()

    fun getComponentById(id: TurbineComponentId): TurbineComponent3D = Components3DContent.byId(id)
    fun getLessonById(id: String): Lesson? = LessonsContent.byId(id)
    fun getTurbineById(id: String): TurbineModelSpec? = turbineModels.find { it.id == id }
    fun getScenarioById(id: String): TroubleshootingScenario? = troubleshootingScenarios.find { it.id == id }

    suspend fun markLessonViewed(lesson: Lesson, scrollFraction: Float = 0.25f) {
        db.lessonProgressDao().upsert(
            LessonProgressEntity(
                lessonId = lesson.id,
                isCompleted = false,
                scrollFraction = scrollFraction,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        recordRecent("LESSON", lesson.id, lesson.titleFa, lesson.titleEn)
    }

    suspend fun setLessonCompleted(lesson: Lesson, completed: Boolean) {
        db.lessonProgressDao().upsert(
            LessonProgressEntity(
                lessonId = lesson.id,
                isCompleted = completed,
                scrollFraction = if (completed) 1f else 0.3f,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        recordRecent("LESSON", lesson.id, lesson.titleFa, lesson.titleEn)
    }

    suspend fun markPhenomenonViewed(topic: PhenomenonTopic, scrollFraction: Float = 0.25f) {
        db.lessonProgressDao().upsert(
            LessonProgressEntity(
                lessonId = topic.id.storageId,
                isCompleted = false,
                scrollFraction = scrollFraction,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        recordRecent("PHENOMENON", topic.id.storageId, topic.titleFa, topic.titleEn)
    }

    suspend fun setPhenomenonCompleted(topic: PhenomenonTopic, completed: Boolean) {
        db.lessonProgressDao().upsert(
            LessonProgressEntity(
                lessonId = topic.id.storageId,
                isCompleted = completed,
                scrollFraction = if (completed) 1f else 0.3f,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        recordRecent("PHENOMENON", topic.id.storageId, topic.titleFa, topic.titleEn)
    }

    suspend fun recordRecent(itemType: String, itemId: String, titleFa: String, subtitleEn: String) {
        db.recentActivityDao().upsert(
            RecentActivityEntity(
                activityKey = "${itemType}_$itemId",
                itemType = itemType,
                itemId = itemId,
                titleFa = titleFa,
                subtitleEn = subtitleEn,
                timestampMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleBookmark(
        itemType: String,
        itemId: String,
        titleFa: String,
        subtitleEn: String,
        currentlyBookmarked: Boolean
    ) {
        val key = "${itemType}_$itemId"
        if (currentlyBookmarked) {
            db.bookmarkDao().deleteByKey(key)
        } else {
            db.bookmarkDao().upsert(
                BookmarkEntity(
                    itemKey = key,
                    itemType = itemType,
                    itemId = itemId,
                    titleFa = titleFa,
                    subtitleEn = subtitleEn
                )
            )
        }
    }

    suspend fun saveQuizAttempt(
        titleFa: String,
        categoryName: String,
        difficultyName: String,
        totalQuestions: Int,
        correctAnswers: Int,
        wrongQuestionIds: List<String>
    ) {
        val score = if (totalQuestions > 0) (correctAnswers * 100) / totalQuestions else 0
        db.quizAttemptDao().insert(
            QuizAttemptEntity(
                titleFa = titleFa,
                categoryName = categoryName,
                difficultyName = difficultyName,
                totalQuestions = totalQuestions,
                correctAnswers = correctAnswers,
                scorePercent = score,
                wrongQuestionIdsCsv = wrongQuestionIds.joinToString(",")
            )
        )
    }

    suspend fun resetAllUserProgress() {
        db.lessonProgressDao().clearAll()
        db.quizAttemptDao().clearAll()
        db.recentActivityDao().clearAll()
        db.bookmarkDao().clearAll()
    }
}
