package com.example.genai_lms.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.genai_lms.data.model.AICompanionMessage
import com.example.genai_lms.data.model.Roadmap
import com.example.genai_lms.data.repository.RoadmapRepository
import com.example.genai_lms.data.repository.UserRepository
import com.example.genai_lms.util.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class AICompanionViewModel @Inject constructor(
    private val roadmapRepository: RoadmapRepository,
    private val userRepository: UserRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _messages = MutableStateFlow<List<AICompanionMessage>>(emptyList())
    val messages: StateFlow<List<AICompanionMessage>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _userRoadmap = MutableStateFlow<Roadmap?>(null)
    val userRoadmap: StateFlow<Roadmap?> = _userRoadmap.asStateFlow()

    init {
        loadUserContext()
    }

    private fun loadUserContext() {
        viewModelScope.launch {
            val userId = preferencesManager.currentUserId.first()
            userId?.let {
                _userRoadmap.value = roadmapRepository.getRoadmapByUserId(it)
            }
        }
    }

    fun sendUserMessage(message: String) {
        if (message.isBlank()) return

        val userMessage = AICompanionMessage(
            id = UUID.randomUUID().toString(),
            userId = "current_user",
            message = message,
            isFromUser = true
        )
        
        _messages.value = _messages.value + userMessage
        _isLoading.value = true

        viewModelScope.launch {
            delay(800) // Simulate AI thinking time
            
            val response = generateGuidedLearningResponse(message)
            val aiMessage = AICompanionMessage(
                id = UUID.randomUUID().toString(),
                userId = "current_user",
                message = response,
                isFromUser = false
            )
            
            _messages.value = _messages.value + aiMessage
            _isLoading.value = false
        }
    }

    fun sendMessage(message: String) {
        val aiMessage = AICompanionMessage(
            id = UUID.randomUUID().toString(),
            userId = "current_user",
            message = message,
            isFromUser = false
        )
        _messages.value = _messages.value + aiMessage
    }

    fun getQuickLearningTips() {
        viewModelScope.launch {
            val tips = """
                📚 **Study Tips for Success:**
                
                1. **Pomodoro Technique**: Study for 25 minutes, then take a 5-minute break. Repeat!
                
                2. **Active Recall**: After reading, close your eyes and try to recall what you learned.
                
                3. **Spaced Repetition**: Review material after 1 day, 3 days, and 1 week.
                
                4. **Teach Someone**: Explain concepts out loud as if teaching someone else.
                
                5. **Practice Daily**: Even 15 minutes daily beats 3 hours once a week!
                
                6. **Use Your Senses**: Listen to audio content, use voice notes, and engage multiple senses.
                
                Which technique would you like to try first? 🚀
            """.trimIndent()
            
            sendMessage(tips)
        }
    }

    fun getCurrentModuleGuidance() {
        viewModelScope.launch {
            val roadmap = _userRoadmap.value
            if (roadmap != null && roadmap.semesters.isNotEmpty()) {
                val currentSemester = roadmap.semesters.getOrNull(roadmap.currentSemester - 1)
                val currentModule = currentSemester?.modules?.getOrNull(roadmap.currentModule - 1)
                
                if (currentModule != null) {
                    val guidance = """
                        🎯 **Your Current Learning Focus:**
                        
                        **Semester ${roadmap.currentSemester} - ${currentModule.title}**
                        
                        📖 **What you're learning:**
                        ${currentModule.description}
                        
                        ⏱️ **Time needed:** ${currentModule.estimatedTime}
                        📊 **Difficulty:** ${currentModule.difficultyLevel}
                        
                        📝 **Topics covered:**
                        ${currentModule.topics.joinToString("\n• ", "• ")}
                        
                        💡 **My suggestion:** Take it step by step. Focus on one topic at a time, and don't rush. 
                        Understanding the basics deeply will make everything else easier!
                        
                        Ready to dive in? Let me know if you need help with any specific topic! 🚀
                    """.trimIndent()
                    
                    sendMessage(guidance)
                } else {
                    sendMessage("It looks like you haven't started a module yet! Would you like me to help you get started with your first module? 📚")
                }
            } else {
                sendMessage("I don't see a roadmap for you yet. Have you completed the psychometric test? That's the first step to getting your personalized learning path! 🎯")
            }
        }
    }

    fun getMotivationalMessage() {
        viewModelScope.launch {
            val user = preferencesManager.currentUserId.first()?.let { 
                userRepository.getUserById(it) 
            }
            
            val streak = user?.currentStreak ?: 0
            val points = user?.totalPoints ?: 0
            
            val motivationalMessages = listOf(
                "You're doing absolutely amazing! 🌟 Every step forward counts, no matter how small. Keep going!",
                "Look at that ${streak}-day streak! 🔥 You're building incredible habits. I'm so proud of you!",
                "With ${points} points earned, you're clearly putting in the work! 💪 Keep it up!",
                "Remember: every expert was once a beginner. You're on the right path! 🚀",
                "Learning is a journey, not a destination. Enjoy the process! ✨",
                "You've got this! I believe in you, and you should too! 🌈"
            )
            
            val message = motivationalMessages.random()
            sendMessage(message)
        }
    }

    private fun generateGuidedLearningResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        val roadmap = _userRoadmap.value
        
        return when {
            // Roadmap and learning path guidance
            lowerMessage.contains("roadmap") || lowerMessage.contains("path") || lowerMessage.contains("plan") -> {
                if (roadmap != null) {
                    val semesterCount = roadmap.semesters.size
                    val currentSem = roadmap.currentSemester
                    """
                        📋 **Your Personalized Learning Roadmap:**
                        
                        You have ${semesterCount} semesters in your journey, and you're currently in Semester $currentSem.
                        
                        Each semester is designed to build your skills progressively. Here's what I recommend:
                        
                        ✅ **Focus on your current module** - Don't jump ahead
                        ✅ **Complete each module fully** - Understanding beats speed
                        ✅ **Review regularly** - Spaced repetition works wonders
                        ✅ **Ask questions** - I'm here whenever you're stuck!
                        
                        Would you like me to:
                        • Explain your current module in detail?
                        • Help you plan your study schedule?
                        • Break down a specific topic?
                        
                        Just ask! 😊
                    """.trimIndent()
                } else {
                    "I don't see a roadmap for you yet. Have you completed the psychometric test? That's the first step to getting your personalized learning path! 🎯"
                }
            }
            
            // Current module and progress
            lowerMessage.contains("current") || lowerMessage.contains("now") || lowerMessage.contains("module") -> {
                getCurrentModuleGuidance()
                "Let me check your current progress..."
            }
            
            // Study techniques and tips
            lowerMessage.contains("study") || lowerMessage.contains("learn") || lowerMessage.contains("technique") || 
            lowerMessage.contains("tip") || lowerMessage.contains("how to") -> {
                """
                    🎓 **Guided Learning Strategies:**
                    
                    Here are proven techniques that work great for your learning style:
                    
                    **1. Active Learning** 🧠
                    - Don't just read/listen passively
                    - Ask yourself questions about the material
                    - Try to explain concepts in your own words
                    
                    **2. Chunking** 📦
                    - Break complex topics into smaller pieces
                    - Master one chunk before moving to the next
                    - Your roadmap already does this with modules!
                    
                    **3. Interleaving** 🔄
                    - Mix different topics instead of studying one at a time
                    - This helps you see connections
                    
                    **4. Retrieval Practice** 💭
                    - Test yourself regularly
                    - Use the daily quizzes to reinforce learning
                    - Try recalling without looking at notes
                    
                    **5. Elaboration** 💡
                    - Connect new information to what you already know
                    - Ask "why" and "how" questions
                    - Relate concepts to real-world examples
                    
                    Which technique would you like to explore more? I can give you specific examples! 🚀
                """.trimIndent()
            }
            
            // Help and support
            lowerMessage.contains("help") || lowerMessage.contains("stuck") || lowerMessage.contains("confused") || 
            lowerMessage.contains("don't understand") || lowerMessage.contains("difficult") -> {
                """
                    🤝 **I'm Here to Help!**
                    
                    Don't worry - getting stuck is part of learning! Here's how I can help:
                    
                    📚 **Understanding Concepts**
                    - I can break down complex topics into simpler parts
                    - Explain things in different ways until it clicks
                    - Provide real-world examples
                    
                    🗺️ **Navigation Help**
                    - Guide you through your roadmap
                    - Help you find specific modules or topics
                    - Suggest what to study next
                    
                    💪 **Motivation & Support**
                    - Celebrate your progress
                    - Help you overcome challenges
                    - Keep you accountable
                    
                    🎯 **Study Planning**
                    - Create a study schedule that works for you
                    - Suggest the best times to review
                    - Help you balance learning with breaks
                    
                    **What specific topic or concept are you struggling with?** 
                    Tell me, and let's work through it together! 😊
                """.trimIndent()
            }
            
            // Motivation and encouragement
            lowerMessage.contains("motivat") || lowerMessage.contains("encourag") || lowerMessage.contains("tired") || 
            lowerMessage.contains("hard") || lowerMessage.contains("difficult") || lowerMessage.contains("give up") -> {
                viewModelScope.launch {
                    getMotivationalMessage()
                }
                "Let me give you some encouragement..."
            }
            
            // Career guidance
            lowerMessage.contains("career") || lowerMessage.contains("job") || lowerMessage.contains("future") || 
            lowerMessage.contains("salary") || lowerMessage.contains("opportunity") -> {
                """
                    🎯 **Career Path Guidance:**
                    
                    Great question! Your learning roadmap is designed to prepare you for real-world opportunities.
                    
                    **Here's what you're building towards:**
                    
                    📈 **Skill Development**
                    - Each module teaches practical, industry-relevant skills
                    - You're building a portfolio of knowledge
                    - Employers value continuous learners
                    
                    🎓 **Career Progression**
                    - Start with fundamentals (Semester 1)
                    - Build intermediate skills (Semester 2+)
                    - Specialize in advanced topics
                    - Each milestone brings you closer to your goals
                    
                    💼 **Real-World Application**
                    - The concepts you learn are used in actual jobs
                    - You'll be able to discuss them in interviews
                    - You're building confidence along with knowledge
                    
                    **Want to know more about:**
                    - Specific career paths in your domain?
                    - What skills employers are looking for?
                    - How to showcase your learning?
                    
                    Just ask! I'm here to guide you! 🚀
                """.trimIndent()
            }
            
            // Progress and achievements
            lowerMessage.contains("progress") || lowerMessage.contains("streak") || lowerMessage.contains("points") || 
            lowerMessage.contains("achievement") || lowerMessage.contains("how am i doing") -> {
                viewModelScope.launch {
                    val user = preferencesManager.currentUserId.first()?.let { 
                        userRepository.getUserById(it) 
                    }
                    
                    val streak = user?.currentStreak ?: 0
                    val points = user?.totalPoints ?: 0
                    
                    val progressMessage = """
                        📊 **Your Learning Progress:**
                        
                        🔥 **Current Streak:** $streak ${if (streak == 1) "day" else "days"}
                        ⭐ **Total Points:** $points points
                        
                        ${if (streak >= 7) "🌟 Amazing! You've built a solid learning habit!" else if (streak >= 3) "💪 Great start! Keep the momentum going!" else "🌱 Every journey starts with a single step. You're doing great!"}
                        
                        **Tips to maintain your streak:**
                        • Study for at least 15 minutes daily
                        • Complete a quiz or review a module
                        • Even reading one topic counts!
                        
                        **Want to boost your progress?**
                        • Complete daily quizzes for bonus points
                        • Finish modules to unlock achievements
                        • Stay consistent - that's the key!
                        
                        Keep up the fantastic work! I'm cheering for you! 🎉
                    """.trimIndent()
                    
                    sendMessage(progressMessage)
                }
                "Let me check your progress..."
            }
            
            // Quiz and practice
            lowerMessage.contains("quiz") || lowerMessage.contains("practice") || lowerMessage.contains("test") -> {
                """
                    📝 **Quiz & Practice Guidance:**
                    
                    Quizzes are a powerful learning tool! Here's how to make the most of them:
                    
                    **Before the Quiz:**
                    • Review the module content first
                    • Take notes on key concepts
                    • Don't worry about perfection - learning is the goal
                    
                    **During the Quiz:**
                    • Read each question carefully
                    • Think through your answer before selecting
                    • Use process of elimination if unsure
                    
                    **After the Quiz:**
                    • Review any questions you got wrong
                    • Understand why the correct answer is right
                    • Revisit the related module content
                    
                    **Remember:**
                    • Quizzes are learning tools, not just tests
                    • Making mistakes helps you learn
                    • Daily practice beats cramming
                    
                    Ready to take a quiz? Head to the Daily Quiz section! 
                    I'm here if you need help understanding any concepts! 🚀
                """.trimIndent()
            }
            
            // Greetings
            lowerMessage.contains("hello") || lowerMessage.contains("hi") || lowerMessage.contains("hey") || 
            lowerMessage.contains("start") || lowerMessage.contains("begin") -> {
                """
                    👋 **Hello! I'm Your AI Learning Guide!**
                    
                    I'm here to make your learning journey smooth, enjoyable, and successful!
                    
                    **I can help you with:**
                    📚 Understanding your roadmap and modules
                    🎓 Study techniques and learning strategies
                    💡 Breaking down complex concepts
                    🎯 Planning your study schedule
                    💪 Motivation and encouragement
                    📊 Tracking your progress
                    🚀 Career guidance and advice
                    
                    **Quick Actions:**
                    • Ask "What should I study now?" for current module guidance
                    • Ask "Give me study tips" for learning strategies
                    • Ask "How am I doing?" to check your progress
                    • Ask "Help me with [topic]" for concept explanations
                    
                    What would you like to explore today? I'm excited to help you learn! 🌟
                """.trimIndent()
            }
            
            // Gratitude
            lowerMessage.contains("thank") || lowerMessage.contains("thanks") -> {
                "You're so welcome! 😊 I'm genuinely happy to help you on this journey. Keep up the amazing work - you're doing great things! Remember, I'm always here whenever you need me. Let's keep this momentum going! 🌟"
            }
            
            // Goodbye
            lowerMessage.contains("bye") || lowerMessage.contains("goodbye") || lowerMessage.contains("see you") -> {
                "See you later! 👋 Don't forget - I'm always here when you need me. Keep learning, keep growing, and most importantly, keep being awesome! You've got this! 💪✨"
            }
            
            // Default - contextual help
            else -> {
                """
                    🤔 **That's an interesting question!**
                    
                    I'm here to be your friendly guide through your learning adventure. 
                    
                    **I can help you with:**
                    • Understanding concepts and topics
                    • Navigating your learning roadmap
                    • Study techniques and strategies
                    • Planning your study schedule
                    • Staying motivated
                    • Career guidance
                    
                    **Try asking:**
                    • "What should I study now?"
                    • "Help me understand [topic]"
                    • "Give me study tips"
                    • "How am I doing?"
                    • "What's my current module?"
                    
                    What would you like to explore? Let's figure it out together! 😊
                """.trimIndent()
            }
        }
    }
}
