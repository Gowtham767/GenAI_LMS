package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.Roadmap

@Dao
interface RoadmapDao {
    @Query("SELECT * FROM roadmaps WHERE userId = :userId")
    suspend fun getRoadmapByUserId(userId: String): Roadmap?

    @Query("SELECT * FROM roadmaps WHERE userId = :userId AND domainId = :domainId")
    suspend fun getRoadmap(userId: String, domainId: String): Roadmap?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoadmap(roadmap: Roadmap)

    @Update
    suspend fun updateRoadmap(roadmap: Roadmap)

    @Query("DELETE FROM roadmaps WHERE userId = :userId")
    suspend fun deleteRoadmapByUserId(userId: String)
}

