package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val id: String,
    val name: String,
    val email: String,
    val passwordHash: String,
    val selectedDomain: String? = null,
    val psychometricTestCompleted: Boolean = false,
    val onboardingCompleted: Boolean = false,
    val currentStreak: Int = 0,
    val totalPoints: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis()
)

