package com.example.genai_lms.data.model

data class PsychometricQuestion(
    val id: Int,
    val question: String,
    val audioText: String, // For TTS
    val category: QuestionCategory,
    val options: List<String>,
    val domainWeights: Map<String, Int> // Domain ID -> Weight (how much this answer contributes)
)

enum class QuestionCategory {
    COGNITIVE,
    INTEREST,
    LEARNING_STYLE,
    PERSONALITY,
    SKILL_ASSESSMENT
}

data class PsychometricAnswer(
    val questionId: Int,
    val selectedOptionIndex: Int,
    val timestamp: Long = System.currentTimeMillis()
)

