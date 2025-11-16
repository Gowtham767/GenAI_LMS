package com.example.genai_lms.ui.screen

import android.Manifest
import android.app.Activity
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.genai_lms.data.model.AICompanionMessage
import com.example.genai_lms.ui.viewmodel.AICompanionViewModel
import com.example.genai_lms.util.Screen
import com.example.genai_lms.util.VoiceAssistant
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun AICompanionScreen(
    navController: NavController,
    viewModel: AICompanionViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var userInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val context = LocalContext.current
    val activity = context as? Activity
    
    // Permission for voice input
    val recordAudioPermissionState = rememberPermissionState(Manifest.permission.RECORD_AUDIO)
    
    // Voice Assistant
    val voiceAssistant = remember {
        VoiceAssistant(context).apply {
            initializeTTS { success ->
                if (success) {
                    // TTS initialized
                }
            }
            onSpeechResult = { text ->
                userInput = text
                viewModel.sendUserMessage(text)
            }
            onSpeechError = { errorCode, message ->
                // Handle error
            }
        }
    }
    
    var isListening by remember { mutableStateOf(false) }
    var isSpeaking by remember { mutableStateOf(false) }
    var voiceEnabled by remember { mutableStateOf(true) }
    
    LaunchedEffect(Unit) {
        voiceAssistant.onTTSStart = { isSpeaking = true }
        voiceAssistant.onTTSDone = { isSpeaking = false }
        voiceAssistant.onListeningStateChanged = { listening ->
            isListening = listening
        }
    }
    
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
            
            // Auto-speak AI responses if voice is enabled
            val lastMessage = messages.lastOrNull()
            if (voiceEnabled && lastMessage != null && !lastMessage.isFromUser && !isLoading) {
                voiceAssistant.speak(lastMessage.message)
            }
        }
    }

    LaunchedEffect(Unit) {
        if (messages.isEmpty()) {
            val welcomeMessage = "Hello! 👋 I'm your AI learning guide. " +
                "I'm here to help you navigate your learning journey, understand concepts, " +
                "and provide personalized guidance. How can I assist you today?"
            viewModel.sendMessage(welcomeMessage)
            if (voiceEnabled) {
                voiceAssistant.speak(welcomeMessage)
            }
        }
    }
    
    DisposableEffect(Unit) {
        onDispose {
            voiceAssistant.shutdown()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                "AI Learning Guide",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Your personalized learning companion",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // Voice toggle
                    IconButton(onClick = { 
                        voiceEnabled = !voiceEnabled
                        if (!voiceEnabled) {
                            voiceAssistant.stopSpeaking()
                        }
                    }) {
                        Icon(
                            if (voiceEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                            contentDescription = if (voiceEnabled) "Disable voice" else "Enable voice",
                            tint = if (voiceEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { 
                        navController.navigate(Screen.Roadmap.route) 
                    }) {
                        Icon(Icons.Default.List, contentDescription = "View Roadmap")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            // Voice input FAB
            if (recordAudioPermissionState.status.isGranted && activity != null) {
                FloatingActionButton(
                    onClick = {
                        if (isListening) {
                            voiceAssistant.stopListening()
                        } else {
                            voiceAssistant.startListening(activity)
                        }
                    },
                    containerColor = if (isListening)
                        MaterialTheme.colorScheme.error
                    else
                        MaterialTheme.colorScheme.secondary,
                    shape = CircleShape
                ) {
                    Icon(
                        Icons.Default.Mic,
                        contentDescription = if (isListening) "Stop listening" else "Start voice input",
                        tint = MaterialTheme.colorScheme.onSecondary
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Quick action buttons
            if (messages.size <= 1) {
                QuickActionButtons(
                    onGetTips = { viewModel.getQuickLearningTips() },
                    onCurrentModule = { viewModel.getCurrentModuleGuidance() },
                    onProgress = { 
                        viewModel.sendUserMessage("How am I doing? Show me my progress")
                    },
                    onMotivation = { viewModel.getMotivationalMessage() }
                )
            }

            // Messages list
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    MessageBubble(message = message)
                }
                
                if (isLoading) {
                    item {
                        TypingIndicator()
                    }
                }
            }

            Divider()

            // Input field with quick suggestions
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column {
                    // Quick suggestion chips
                    if (userInput.isBlank()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            QuickSuggestionChip(
                                text = "Study tips",
                                onClick = { viewModel.getQuickLearningTips() }
                            )
                            QuickSuggestionChip(
                                text = "Current module",
                                onClick = { viewModel.getCurrentModuleGuidance() }
                            )
                            QuickSuggestionChip(
                                text = "My progress",
                                onClick = { 
                                    viewModel.sendUserMessage("Show me my progress")
                                }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Voice input button (if permission granted)
                        if (recordAudioPermissionState.status.isGranted && activity != null) {
                            IconButton(
                                onClick = {
                                    if (isListening) {
                                        voiceAssistant.stopListening()
                                    } else {
                                        voiceAssistant.startListening(activity)
                                    }
                                }
                            ) {
                                Icon(
                                    Icons.Default.Mic,
                                    contentDescription = if (isListening) "Stop listening" else "Start voice input",
                                    tint = if (isListening)
                                        MaterialTheme.colorScheme.error
                                    else
                                        MaterialTheme.colorScheme.primary
                                )
                            }
                        } else if (activity != null) {
                            IconButton(
                                onClick = { recordAudioPermissionState.launchPermissionRequest() }
                            ) {
                                Icon(
                                    Icons.Default.Mic,
                                    contentDescription = "Enable voice input",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        
                        OutlinedTextField(
                            value = userInput,
                            onValueChange = { userInput = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { 
                                Text("Ask me anything or tap mic to speak...")
                            },
                            singleLine = true,
                            enabled = !isLoading && !isListening,
                            shape = RoundedCornerShape(24.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surface,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surface
                            ),
                            trailingIcon = {
                                if (userInput.isNotBlank()) {
                                    IconButton(onClick = { userInput = "" }) {
                                        Icon(
                                            Icons.Default.Clear,
                                            contentDescription = "Clear",
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        )
                        
                        FloatingActionButton(
                            onClick = {
                                if (userInput.isNotBlank() && !isLoading) {
                                    viewModel.sendUserMessage(userInput)
                                    userInput = ""
                                }
                            },
                            modifier = Modifier.size(56.dp),
                            containerColor = if (userInput.isNotBlank() && !isLoading)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.surfaceVariant,
                            shape = CircleShape
                        ) {
                            Icon(
                                Icons.Default.Send,
                                contentDescription = "Send",
                                tint = if (userInput.isNotBlank() && !isLoading)
                                    MaterialTheme.colorScheme.onPrimary
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuickActionButtons(
    onGetTips: () -> Unit,
    onCurrentModule: () -> Unit,
    onProgress: () -> Unit,
    onMotivation: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                "Quick Actions",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickActionButton(
                    icon = Icons.Default.Star,
                    text = "Study Tips",
                    onClick = onGetTips,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickActionButton(
                    icon = Icons.Default.PlayArrow,
                    text = "Current Module",
                    onClick = onCurrentModule,
                    modifier = Modifier.weight(1f)
                )
                QuickActionButton(
                    icon = Icons.Default.Star,
                    text = "Progress",
                    onClick = onProgress,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickActionButton(
                    icon = Icons.Default.Favorite,
                    text = "Motivation",
                    onClick = onMotivation,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun QuickActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = text,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun QuickSuggestionChip(
    text: String,
    onClick: () -> Unit
) {
    FilterChip(
        selected = false,
        onClick = onClick,
        label = { Text(text, style = MaterialTheme.typography.labelSmall) },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    )
}

@Composable
fun MessageBubble(message: AICompanionMessage) {
    val isUser = message.isFromUser
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier.widthIn(max = 300.dp),
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (isUser) 20.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 20.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = if (isUser)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.surfaceVariant
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = message.message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isUser)
                        MaterialTheme.colorScheme.onPrimary
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = SimpleDateFormat("hh:mm a", Locale.getDefault())
                        .format(Date(message.timestamp)),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isUser)
                        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.align(if (isUser) Alignment.End else Alignment.Start)
                )
            }
        }
    }
}

@Composable
fun TypingIndicator() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        Card(
            modifier = Modifier.widthIn(max = 100.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
                Text(
                    "Thinking...",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
