package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.PsychometricResult

@Dao
interface PsychometricResultDao {
    @Query("SELECT * FROM psychometric_results WHERE userId = :userId")
    suspend fun getResultByUserId(userId: String): PsychometricResult?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: PsychometricResult)

    @Update
    suspend fun updateResult(result: PsychometricResult)

    @Query("DELETE FROM psychometric_results WHERE userId = :userId")
    suspend fun deleteResult(userId: String)
}

