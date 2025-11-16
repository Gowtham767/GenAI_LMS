package com.example.genai_lms.data.repository

import com.example.genai_lms.data.local.dao.PsychometricResultDao
import com.example.genai_lms.data.model.PsychometricResult

class PsychometricRepository(private val psychometricResultDao: PsychometricResultDao) {

    suspend fun saveResult(result: PsychometricResult) {
        psychometricResultDao.insertResult(result)
    }

    suspend fun getResultByUserId(userId: String): PsychometricResult? {
        return psychometricResultDao.getResultByUserId(userId)
    }

    suspend fun generateRecommendations(
        cognitiveScore: Int,
        interestScores: Map<String, Int>,
        learningPace: String,
        learningStyle: String
    ): List<String> {
        // Simple recommendation algorithm
        // In production, this would use ML models
        val sortedDomains = interestScores.toList()
            .sortedByDescending { it.second }
            .map { it.first }
            .take(3)

        return sortedDomains.ifEmpty {
            listOf("prog_001", "dm_001", "da_001") // Default recommendations
        }
    }
}

