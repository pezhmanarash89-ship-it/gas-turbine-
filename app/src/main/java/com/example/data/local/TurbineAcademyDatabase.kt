package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LessonProgressEntity::class,
        QuizAttemptEntity::class,
        RecentActivityEntity::class,
        BookmarkEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TurbineAcademyDatabase : RoomDatabase() {
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun quizAttemptDao(): QuizAttemptDao
    abstract fun recentActivityDao(): RecentActivityDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        @Volatile
        private var INSTANCE: TurbineAcademyDatabase? = null

        fun getInstance(context: Context): TurbineAcademyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    TurbineAcademyDatabase::class.java,
                    "gas_turbine_academy.db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build()
                    .also { INSTANCE = it }
            }
        }
    }
}
