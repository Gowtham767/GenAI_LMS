package com.example.genai_lms.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "domains")
data class Domain(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val careerPath: String,
    val salaryRange: String,
    val demandLevel: String, // High, Medium, Low
    val growthRate: String,
    val iconRes: String? = null
)

