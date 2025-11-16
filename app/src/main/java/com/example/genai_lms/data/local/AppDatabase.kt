package com.example.genai_lms.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.genai_lms.data.local.dao.*
import com.example.genai_lms.data.model.*

@Database(
    entities = [
        User::class,
        Domain::class,
        PsychometricResult::class,
        Roadmap::class,
        LearningContent::class,
        Quiz::class,
        Achievement::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun domainDao(): DomainDao
    abstract fun psychometricResultDao(): PsychometricResultDao
    abstract fun roadmapDao(): RoadmapDao
    abstract fun learningContentDao(): LearningContentDao
    abstract fun quizDao(): QuizDao
    abstract fun achievementDao(): AchievementDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "accessible_learning_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

