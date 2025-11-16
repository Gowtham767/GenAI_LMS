package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.genai_lms.data.local.Converters

@Entity(tableName = "learning_content")
@TypeConverters(Converters::class)
data class LearningContent(
    @PrimaryKey
    val id: String,
    val moduleId: String,
    val title: String,
    val description: String,
    val audioUrl: String? = null,
    val audioDuration: Long = 0, // in seconds
    val transcript: String,
    val keyTakeaways: List<String>,
    val order: Int,
    val completed: Boolean = false,
    val bookmarked: Boolean = false,
    val lastPosition: Long = 0 // playback position in milliseconds
)

