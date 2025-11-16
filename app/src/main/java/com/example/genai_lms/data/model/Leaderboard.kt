package com.example.genai_lms.data.model

data class LeaderboardEntry(
    val userId: String,
    val displayName: String,
    val totalPoints: Int,
    val currentStreak: Int,
    val rank: Int,
    val domain: String? = null
)

data class Leaderboard(
    val type: LeaderboardType,
    val entries: List<LeaderboardEntry>,
    val userRank: Int,
    val lastUpdated: Long = System.currentTimeMillis()
)

enum class LeaderboardType {
    OVERALL,
    DOMAIN_SPECIFIC,
    WEEKLY,
    MONTHLY,
    STREAK
}

