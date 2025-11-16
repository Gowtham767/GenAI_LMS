package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.genai_lms.data.local.Converters

@Entity(tableName = "psychometric_results")
@TypeConverters(Converters::class)
data class PsychometricResult(
    @PrimaryKey
    val userId: String,
    val cognitiveScore: Int,
    val interestScores: Map<String, Int>, // Domain -> Score
    val learningPace: String, // Slow, Medium, Fast
    val learningStyle: String, // Visual, Auditory, Kinesthetic
    val recommendedDomains: List<String>, // Ordered by recommendation
    val completedAt: Long = System.currentTimeMillis()
)

