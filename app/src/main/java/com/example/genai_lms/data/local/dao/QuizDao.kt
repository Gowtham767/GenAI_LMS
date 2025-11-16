package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.Quiz
import com.example.genai_lms.data.model.QuizType

@Dao
interface QuizDao {
    @Query("SELECT * FROM quizzes WHERE userId = :userId AND type = :type ORDER BY createdAt DESC LIMIT 1")
    suspend fun getLatestQuiz(userId: String, type: QuizType): Quiz?

    @Query("SELECT * FROM quizzes WHERE id = :quizId")
    suspend fun getQuizById(quizId: String): Quiz?

    @Query("SELECT * FROM quizzes WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getUserQuizzes(userId: String): List<Quiz>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuiz(quiz: Quiz)

    @Update
    suspend fun updateQuiz(quiz: Quiz)

    @Query("DELETE FROM quizzes WHERE id = :quizId")
    suspend fun deleteQuiz(quizId: String)
}

