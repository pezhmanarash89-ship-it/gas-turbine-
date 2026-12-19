package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val scrollFraction: Float = 0f,
    val lastViewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleFa: String,
    val categoryName: String,
    val difficultyName: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val scorePercent: Int,
    val wrongQuestionIdsCsv: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "recent_activity")
data class RecentActivityEntity(
    @PrimaryKey val activityKey: String,
    val itemType: String, // LESSON, TURBINE, COMPONENT, AUX, TROUBLESHOOT
    val itemId: String,
    val titleFa: String,
    val subtitleEn: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val itemKey: String,
    val itemType: String,
    val itemId: String,
    val titleFa: String,
    val subtitleEn: String,
    val createdAt: Long = System.currentTimeMillis()
)
