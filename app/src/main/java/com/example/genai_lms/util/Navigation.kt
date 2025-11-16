package com.example.genai_lms.util

sealed class Screen(val route: String) {
    object PsychometricTest : Screen("psychometric_test")
    object CareerPathVideo : Screen("career_path_video/{domainId}") {
        fun createRoute(domainId: String) = "career_path_video/$domainId"
    }
    object Roadmap : Screen("roadmap")
    object Dashboard : Screen("dashboard")
    object Learning : Screen("learning/{moduleId}") {
        fun createRoute(moduleId: String) = "learning/$moduleId"
    }
    object Quiz : Screen("quiz/{quizId}") {
        fun createRoute(quizId: String) = "quiz/$quizId"
    }
    object DailyQuiz : Screen("daily_quiz")
    object Leaderboard : Screen("leaderboard")
    object AICompanion : Screen("ai_companion")
}

