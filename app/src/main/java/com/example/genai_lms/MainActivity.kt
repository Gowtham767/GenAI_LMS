package com.example.genai_lms

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.genai_lms.ui.screen.*
import com.example.genai_lms.ui.theme.GenAI_LMSTheme
import com.example.genai_lms.util.Screen
import com.example.genai_lms.util.VoiceAssistant
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GenAI_LMSTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(
                        navController = navController,
                        startDestination = Screen.PsychometricTest.route
                    ) {
                        composable(Screen.PsychometricTest.route) {
                            PsychometricTestScreen(navController = navController)
                        }
                        composable(Screen.CareerPathVideo.createRoute("{domainId}")) { backStackEntry ->
                            val domainId = backStackEntry.arguments?.getString("domainId") ?: ""
                            CareerPathVideoScreen(navController = navController, domainId = domainId)
                        }
                        composable(Screen.Roadmap.route) {
                            RoadmapScreen(navController = navController)
                        }
                        composable(Screen.Dashboard.route) {
                            DashboardScreen(navController = navController)
                        }
                        composable(Screen.DailyQuiz.route) {
                            DailyQuizScreen(navController = navController)
                        }
                        composable(Screen.Leaderboard.route) {
                            LeaderboardScreen(navController = navController)
                        }
                        composable(Screen.AICompanion.route) {
                            AICompanionScreen(navController = navController)
                        }
                        composable(Screen.Profile.route) {
                            ProfileScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        // Handle speech recognition result
        if (requestCode == VoiceAssistant.SPEECH_REQUEST_CODE) {
            // The result will be handled by the VoiceAssistant in the composable
            // This is a placeholder for future enhancements
        }
    }
}
