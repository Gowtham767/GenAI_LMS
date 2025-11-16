package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.genai_lms.data.local.Converters

@Entity(tableName = "quizzes")
@TypeConverters(Converters::class)
data class Quiz(
    @PrimaryKey
    val id: String,
    val userId: String,
    val type: QuizType, // Daily, Module, Semester
    val questions: List<Question>,
    val timeLimit: Int = 15, // minutes
    val createdAt: Long = System.currentTimeMillis(),
    val startedAt: Long? = null,
    val completedAt: Long? = null,
    val score: Int? = null,
    val totalPoints: Int = 0
)

enum class QuizType {
    DAILY,
    MODULE,
    SEMESTER
}

data class Question(
    val id: String,
    val text: String,
    val audioText: String, // For TTS
    val type: QuestionType,
    val options: List<String>? = null, // For MCQ
    val correctAnswer: String,
    val explanation: String,
    val points: Int = 10
)

enum class QuestionType {
    MCQ,
    TRUE_FALSE,
    SHORT_ANSWER
}

