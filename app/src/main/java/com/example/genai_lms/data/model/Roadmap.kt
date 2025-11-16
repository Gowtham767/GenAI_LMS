package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.genai_lms.data.local.Converters

@Entity(tableName = "roadmaps")
@TypeConverters(Converters::class)
data class Roadmap(
    @PrimaryKey
    val id: String,
    val userId: String,
    val domainId: String,
    val semesters: List<Semester>,
    val currentSemester: Int = 1,
    val currentModule: Int = 1,
    val createdAt: Long = System.currentTimeMillis()
)

data class Semester(
    val number: Int,
    val modules: List<Module>,
    val estimatedDuration: String, // e.g., "3 months"
    val careerMilestone: String // e.g., "Junior Developer level"
)

data class Module(
    val id: String,
    val title: String,
    val description: String,
    val topics: List<String>,
    val estimatedTime: String, // e.g., "2 weeks"
    val difficultyLevel: String, // Beginner, Intermediate, Advanced
    val prerequisites: List<String> = emptyList(),
    val completed: Boolean = false,
    val completionDate: Long? = null
)

