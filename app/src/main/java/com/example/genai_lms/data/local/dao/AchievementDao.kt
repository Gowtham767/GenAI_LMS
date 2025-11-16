package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.Achievement

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements WHERE userId = :userId ORDER BY unlockedAt DESC")
    suspend fun getUserAchievements(userId: String): List<Achievement>

    @Query("SELECT * FROM achievements WHERE userId = :userId AND type = :type")
    suspend fun getAchievementByType(userId: String, type: String): Achievement?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(achievement: Achievement)

    @Query("DELETE FROM achievements WHERE id = :achievementId")
    suspend fun deleteAchievement(achievementId: String)
}

