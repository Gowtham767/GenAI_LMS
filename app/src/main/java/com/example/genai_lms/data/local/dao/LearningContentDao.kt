package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.LearningContent

@Dao
interface LearningContentDao {
    @Query("SELECT * FROM learning_content WHERE moduleId = :moduleId ORDER BY `order`")
    suspend fun getContentByModule(moduleId: String): List<LearningContent>

    @Query("SELECT * FROM learning_content WHERE id = :contentId")
    suspend fun getContentById(contentId: String): LearningContent?

    @Query("SELECT * FROM learning_content WHERE bookmarked = 1")
    suspend fun getBookmarkedContent(): List<LearningContent>

    @Query("SELECT * FROM learning_content WHERE bookmarked = 1 AND moduleId = :moduleId")
    suspend fun getBookmarkedContentByModule(moduleId: String): List<LearningContent>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContent(content: LearningContent)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContents(contents: List<LearningContent>)

    @Update
    suspend fun updateContent(content: LearningContent)

    @Query("UPDATE learning_content SET completed = :completed WHERE id = :contentId")
    suspend fun updateCompletion(contentId: String, completed: Boolean)

    @Query("UPDATE learning_content SET bookmarked = :bookmarked WHERE id = :contentId")
    suspend fun updateBookmark(contentId: String, bookmarked: Boolean)
}

