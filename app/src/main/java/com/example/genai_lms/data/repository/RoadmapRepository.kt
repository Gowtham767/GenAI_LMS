package com.example.genai_lms.data.repository

import com.example.genai_lms.data.local.dao.RoadmapDao
import com.example.genai_lms.data.model.*
import java.util.UUID

class RoadmapRepository(private val roadmapDao: RoadmapDao) {

    suspend fun getRoadmapByUserId(userId: String): Roadmap? {
        return roadmapDao.getRoadmapByUserId(userId)
    }

    suspend fun createRoadmap(userId: String, domainId: String, pace: String): Roadmap {
        val roadmapId = UUID.randomUUID().toString()
        
        // Generate roadmap based on domain and pace
        val semesters = generateRoadmapForDomain(domainId, pace)
        
        val roadmap = Roadmap(
            id = roadmapId,
            userId = userId,
            domainId = domainId,
            semesters = semesters
        )

        roadmapDao.insertRoadmap(roadmap)
        return roadmap
    }

    suspend fun updateRoadmap(roadmap: Roadmap) {
        roadmapDao.updateRoadmap(roadmap)
    }

    private fun generateRoadmapForDomain(domainId: String, pace: String): List<Semester> {
        // This is a simplified roadmap generator
        // In production, this would be more sophisticated
        return when (domainId) {
            "prog_001" -> generateProgrammingRoadmap(pace)
            "dm_001" -> generateDigitalMarketingRoadmap(pace)
            "da_001" -> generateDataAnalysisRoadmap(pace)
            "cw_001" -> generateContentWritingRoadmap(pace)
            "ae_001" -> generateAudioEngineeringRoadmap(pace)
            else -> generateDefaultRoadmap(pace)
        }
    }

    private fun generateProgrammingRoadmap(pace: String): List<Semester> {
        val duration = when (pace) {
            "Fast" -> "2 months"
            "Medium" -> "3 months"
            else -> "4 months"
        }

        return listOf(
            Semester(
                number = 1,
                modules = listOf(
                    Module(
                        id = "prog_mod_1",
                        title = "Introduction to Programming",
                        description = "Learn programming fundamentals and basic concepts",
                        topics = listOf("Variables", "Data Types", "Control Flow", "Functions"),
                        estimatedTime = "2 weeks",
                        difficultyLevel = "Beginner"
                    ),
                    Module(
                        id = "prog_mod_2",
                        title = "Python Basics",
                        description = "Master Python programming language",
                        topics = listOf("Python Syntax", "Data Structures", "File Handling", "Error Handling"),
                        estimatedTime = "3 weeks",
                        difficultyLevel = "Beginner",
                        prerequisites = listOf("prog_mod_1")
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Able to write basic programs"
            ),
            Semester(
                number = 2,
                modules = listOf(
                    Module(
                        id = "prog_mod_3",
                        title = "Web Development Fundamentals",
                        description = "Build web applications using HTML, CSS, and JavaScript",
                        topics = listOf("HTML5", "CSS3", "JavaScript", "DOM Manipulation"),
                        estimatedTime = "4 weeks",
                        difficultyLevel = "Intermediate",
                        prerequisites = listOf("prog_mod_2")
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Junior Developer level - Can build simple web apps"
            )
        )
    }

    private fun generateDigitalMarketingRoadmap(pace: String): List<Semester> {
        val duration = when (pace) {
            "Fast" -> "2 months"
            "Medium" -> "3 months"
            else -> "4 months"
        }

        return listOf(
            Semester(
                number = 1,
                modules = listOf(
                    Module(
                        id = "dm_mod_1",
                        title = "Marketing Fundamentals",
                        description = "Understand core marketing concepts and strategies",
                        topics = listOf("Marketing Principles", "Target Audience", "Branding", "Marketing Channels"),
                        estimatedTime = "2 weeks",
                        difficultyLevel = "Beginner"
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Understand marketing basics"
            )
        )
    }

    private fun generateDataAnalysisRoadmap(pace: String): List<Semester> {
        val duration = when (pace) {
            "Fast" -> "2 months"
            "Medium" -> "3 months"
            else -> "4 months"
        }

        return listOf(
            Semester(
                number = 1,
                modules = listOf(
                    Module(
                        id = "da_mod_1",
                        title = "Excel & Spreadsheet Mastery",
                        description = "Master Excel for data analysis",
                        topics = listOf("Formulas", "Pivot Tables", "Charts", "Data Cleaning"),
                        estimatedTime = "3 weeks",
                        difficultyLevel = "Beginner"
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Proficient in Excel"
            )
        )
    }

    private fun generateContentWritingRoadmap(pace: String): List<Semester> {
        val duration = when (pace) {
            "Fast" -> "2 months"
            "Medium" -> "3 months"
            else -> "4 months"
        }

        return listOf(
            Semester(
                number = 1,
                modules = listOf(
                    Module(
                        id = "cw_mod_1",
                        title = "Writing Fundamentals",
                        description = "Learn the basics of effective writing",
                        topics = listOf("Grammar", "Style", "Structure", "Voice"),
                        estimatedTime = "2 weeks",
                        difficultyLevel = "Beginner"
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Can write clear, engaging content"
            )
        )
    }

    private fun generateAudioEngineeringRoadmap(pace: String): List<Semester> {
        val duration = when (pace) {
            "Fast" -> "2 months"
            "Medium" -> "3 months"
            else -> "4 months"
        }

        return listOf(
            Semester(
                number = 1,
                modules = listOf(
                    Module(
                        id = "ae_mod_1",
                        title = "Sound Design Basics",
                        description = "Introduction to sound and audio production",
                        topics = listOf("Audio Fundamentals", "Recording", "Editing", "Mixing"),
                        estimatedTime = "3 weeks",
                        difficultyLevel = "Beginner"
                    )
                ),
                estimatedDuration = duration,
                careerMilestone = "Can produce basic audio content"
            )
        )
    }

    private fun generateDefaultRoadmap(pace: String): List<Semester> {
        return generateProgrammingRoadmap(pace)
    }
}

