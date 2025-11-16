package com.example.genai_lms.di

import android.content.Context
import androidx.room.Room
import com.example.genai_lms.data.local.AppDatabase
import com.example.genai_lms.data.local.dao.*
import com.example.genai_lms.data.repository.*
import com.example.genai_lms.util.PreferencesManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "accessible_learning_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao = database.userDao()

    @Provides
    fun provideDomainDao(database: AppDatabase): DomainDao = database.domainDao()

    @Provides
    fun providePsychometricResultDao(database: AppDatabase): PsychometricResultDao = database.psychometricResultDao()

    @Provides
    fun provideRoadmapDao(database: AppDatabase): RoadmapDao = database.roadmapDao()

    @Provides
    fun provideLearningContentDao(database: AppDatabase): LearningContentDao = database.learningContentDao()

    @Provides
    fun provideQuizDao(database: AppDatabase): QuizDao = database.quizDao()

    @Provides
    fun provideAchievementDao(database: AppDatabase): AchievementDao = database.achievementDao()

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager {
        return PreferencesManager(context)
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }

    @Provides
    @Singleton
    fun provideDomainRepository(domainDao: DomainDao): DomainRepository {
        return DomainRepository(domainDao)
    }

    @Provides
    @Singleton
    fun providePsychometricRepository(psychometricResultDao: PsychometricResultDao): PsychometricRepository {
        return PsychometricRepository(psychometricResultDao)
    }

    @Provides
    @Singleton
    fun provideRoadmapRepository(roadmapDao: RoadmapDao): RoadmapRepository {
        return RoadmapRepository(roadmapDao)
    }

    @Provides
    @Singleton
    fun providePsychometricTestRepository(): com.example.genai_lms.data.repository.PsychometricTestRepository {
        return com.example.genai_lms.data.repository.PsychometricTestRepository()
    }
}

