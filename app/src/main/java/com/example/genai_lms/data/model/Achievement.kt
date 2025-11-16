package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey
    val id: String,
    val userId: String,
    val type: AchievementType,
    val title: String,
    val description: String,
    val iconRes: String? = null,
    val unlockedAt: Long = System.currentTimeMillis(),
    val pointsAwarded: Int = 0
)

enum class AchievementType {
    LEARNING_MILESTONE, // Complete 10 modules
    CONSISTENCY, // 30-day streak
    EXCELLENCE, // 90%+ test score
    COLLABORATION, // Help 10 peers
    SPEED, // Complete module early
    DOMAIN_MASTERY // Finish entire roadmap
}

