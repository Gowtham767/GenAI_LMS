package com.example.genai_lms.ui.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.genai_lms.ui.theme.GenAI_LMSTheme
import com.example.genai_lms.util.Screen
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.ui.PlayerView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CareerPathVideoScreen(
    navController: NavController,
    domainId: String
) {
    val context = LocalContext.current
    val domain = remember { 
        when (domainId) {
            "prog_001" -> "Programming & Software Development"
            "dm_001" -> "Digital Marketing"
            "da_001" -> "Data Analysis"
            "cw_001" -> "Content Writing & Copywriting"
            "ae_001" -> "Audio Engineering & Production"
            else -> "Your Recommended Domain"
        }
    }

    var player: ExoPlayer? by remember { mutableStateOf(null) }

    DisposableEffect(Unit) {
        // Initialize ExoPlayer
        val exoPlayer = ExoPlayer.Builder(context).build()
        player = exoPlayer

        // For now, we'll use a placeholder video URL
        // In production, generate or fetch actual career path video
        val videoUri = Uri.parse("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4")
        val mediaItem = MediaItem.fromUri(videoUri)
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true

        onDispose {
            exoPlayer.release()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Career Path: $domain",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Video Player placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                player?.let { exoPlayer ->
                    AndroidView(
                        factory = { context ->
                            PlayerView(context).apply {
                                this.player = exoPlayer
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } ?: run {
                    CircularProgressIndicator()
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Career Path Information
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Your Career Journey in $domain",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = getCareerPathDescription(domainId),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Continue Button
            Button(
                onClick = { navController.navigate(Screen.Roadmap.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    "View Your Learning Roadmap",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun getCareerPathDescription(domainId: String): String {
    return when (domainId) {
        "prog_001" -> """
            Your career path in Programming & Software Development:
            
            Entry Level (0-2 years):
            - Junior Developer: $50,000 - $70,000
            - Focus on learning fundamentals and building projects
            
            Mid Level (2-5 years):
            - Software Developer: $70,000 - $100,000
            - Specialize in a technology stack
            - Lead small projects
            
            Senior Level (5+ years):
            - Senior Developer: $100,000 - $130,000
            - Technical Lead: $130,000 - $150,000
            - Architect: $150,000+
            
            Growth: 22% (2020-2030) - Much faster than average
        """.trimIndent()
        "dm_001" -> """
            Your career path in Digital Marketing:
            
            Entry Level:
            - Marketing Assistant: $40,000 - $55,000
            - Social Media Coordinator
            
            Mid Level:
            - Digital Marketing Specialist: $55,000 - $75,000
            - SEO Specialist
            
            Senior Level:
            - Marketing Manager: $75,000 - $100,000
            - Marketing Director: $100,000 - $120,000+
            
            Growth: 10% (2020-2030)
        """.trimIndent()
        "da_001" -> """
            Your career path in Data Analysis:
            
            Entry Level:
            - Data Analyst: $55,000 - $70,000
            - Business Analyst
            
            Mid Level:
            - Senior Data Analyst: $70,000 - $90,000
            - Data Engineer
            
            Senior Level:
            - Data Scientist: $90,000 - $130,000
            - Lead Data Analyst: $130,000+
            
            Growth: 25% (2020-2030) - Much faster than average
        """.trimIndent()
        "cw_001" -> """
            Your career path in Content Writing:
            
            Entry Level:
            - Content Writer: $35,000 - $50,000
            - Copywriter
            
            Mid Level:
            - Senior Content Writer: $50,000 - $70,000
            - Content Strategist
            
            Senior Level:
            - Content Manager: $70,000 - $90,000
            - Creative Director: $90,000 - $100,000+
            
            Growth: 9% (2020-2030)
        """.trimIndent()
        "ae_001" -> """
            Your career path in Audio Engineering:
            
            Entry Level:
            - Audio Assistant: $30,000 - $45,000
            - Junior Sound Engineer
            
            Mid Level:
            - Audio Engineer: $45,000 - $65,000
            - Music Producer
            
            Senior Level:
            - Senior Producer: $65,000 - $85,000
            - Studio Owner: $85,000+
            
            Growth: 6% (2020-2030)
        """.trimIndent()
        else -> "Explore your career path in your chosen domain."
    }
}

@Preview(showBackground = true, name = "Career Path Video Screen", showSystemUi = true)
@Composable
fun CareerPathVideoScreenPreview() {
    GenAI_LMSTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Video placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Your Career Journey in Programming",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Entry Level: Junior Developer ($50,000 - $70,000)\nMid Level: Software Developer ($70,000 - $100,000)\nSenior Level: Senior Developer ($100,000+)",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}
