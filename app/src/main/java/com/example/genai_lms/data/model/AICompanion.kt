package com.example.genai_lms.data.model

data class AICompanionMessage(
    val id: String,
    val userId: String,
    val message: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    val context: String? = null // Learning context, quiz help, etc.
)

data class VoiceSettings(
    val userId: String,
    val voiceId: String? = null, // Cloned voice ID
    val voiceName: String = "Default",
    val speechRate: Float = 1.0f,
    val pitch: Float = 1.0f,
    val language: String = "en",
    val isCloned: Boolean = false
)

