package com.example.genai_lms.data.repository

import com.example.genai_lms.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PsychometricTestRepository {
    
    fun getQuestions(): List<PsychometricQuestion> {
        return listOf(
            // Cognitive & Problem Solving (Questions 1-5)
            PsychometricQuestion(
                id = 1,
                question = "When faced with a complex problem, how do you prefer to approach it?",
                audioText = "When faced with a complex problem, how do you prefer to approach it?",
                category = QuestionCategory.COGNITIVE,
                options = listOf(
                    "Break it down into smaller parts and solve step by step",
                    "Try different approaches until something works",
                    "Research and learn from similar problems",
                    "Collaborate with others to find solutions"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "da_001" to 2, "dm_001" to 1, "cw_001" to 1, "ae_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 2,
                question = "What type of challenges do you enjoy most?",
                audioText = "What type of challenges do you enjoy most?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Logical puzzles and mathematical problems",
                    "Creative projects and artistic expression",
                    "Understanding human behavior and communication",
                    "Building and creating tangible things"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "ae_001" to 3, "cw_001" to 2, "dm_001" to 2, "da_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 3,
                question = "How do you prefer to learn new information?",
                audioText = "How do you prefer to learn new information?",
                category = QuestionCategory.LEARNING_STYLE,
                options = listOf(
                    "By reading and studying written materials",
                    "By listening to explanations and discussions",
                    "By doing hands-on practice",
                    "By watching demonstrations and videos"
                ),
                domainWeights = mapOf(
                    "prog_001" to 2, "da_001" to 2, "dm_001" to 1, "cw_001" to 1, "ae_001" to 3
                )
            ),
            PsychometricQuestion(
                id = 4,
                question = "What motivates you most in your work?",
                audioText = "What motivates you most in your work?",
                category = QuestionCategory.PERSONALITY,
                options = listOf(
                    "Solving technical problems and creating solutions",
                    "Expressing creativity and artistic vision",
                    "Helping others and making an impact",
                    "Achieving measurable results and success"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "ae_001" to 3, "dm_001" to 2, "cw_001" to 2, "da_001" to 2
                )
            ),
            PsychometricQuestion(
                id = 5,
                question = "How comfortable are you with numbers and data?",
                audioText = "How comfortable are you with numbers and data?",
                category = QuestionCategory.SKILL_ASSESSMENT,
                options = listOf(
                    "Very comfortable, I enjoy working with data",
                    "Somewhat comfortable, I can handle basic calculations",
                    "Neutral, depends on the context",
                    "Not very comfortable, I prefer words over numbers"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "prog_001" to 2, "dm_001" to 1, "cw_001" to 0, "ae_001" to 0
                )
            ),
            
            // Programming & Technical (Questions 6-10)
            PsychometricQuestion(
                id = 6,
                question = "When you see a website or app, what's your first thought?",
                audioText = "When you see a website or app, what's your first thought?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "I wonder how it was built and what technologies were used",
                    "I notice the design and user experience",
                    "I think about how it could be improved",
                    "I focus on the content and message"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "dm_001" to 2, "cw_001" to 1, "da_001" to 1, "ae_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 7,
                question = "How do you feel about learning programming languages?",
                audioText = "How do you feel about learning programming languages?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Excited, I want to learn multiple languages",
                    "Interested, I'd like to try it",
                    "Curious but cautious",
                    "Not really interested"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "da_001" to 1, "dm_001" to 0, "cw_001" to 0, "ae_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 8,
                question = "What type of projects interest you?",
                audioText = "What type of projects interest you?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Building software applications and websites",
                    "Creating music, podcasts, or audio content",
                    "Writing articles, stories, or marketing content",
                    "Analyzing data and creating reports"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "ae_001" to 3, "cw_001" to 3, "da_001" to 3, "dm_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 9,
                question = "How do you handle errors or bugs?",
                audioText = "How do you handle errors or bugs?",
                category = QuestionCategory.COGNITIVE,
                options = listOf(
                    "I systematically debug and find the root cause",
                    "I try different solutions until it works",
                    "I ask for help or look up solutions",
                    "I get frustrated and need a break"
                ),
                domainWeights = mapOf(
                    "prog_001" to 3, "da_001" to 2, "dm_001" to 1, "cw_001" to 1, "ae_001" to 2
                )
            ),
            PsychometricQuestion(
                id = 10,
                question = "What's your preferred work environment?",
                audioText = "What's your preferred work environment?",
                category = QuestionCategory.PERSONALITY,
                options = listOf(
                    "Quiet space where I can focus deeply",
                    "Creative space with music and inspiration",
                    "Collaborative space with team discussions",
                    "Flexible space that adapts to my needs"
                ),
                domainWeights = mapOf(
                    "prog_001" to 2, "ae_001" to 2, "cw_001" to 2, "dm_001" to 3, "da_001" to 2
                )
            ),
            
            // Digital Marketing & Content (Questions 11-15)
            PsychometricQuestion(
                id = 11,
                question = "How do you feel about social media and online marketing?",
                audioText = "How do you feel about social media and online marketing?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Very interested, I understand its power",
                    "Somewhat interested, I'd like to learn more",
                    "Neutral, it's just a tool",
                    "Not very interested"
                ),
                domainWeights = mapOf(
                    "dm_001" to 3, "cw_001" to 2, "prog_001" to 0, "da_001" to 0, "ae_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 12,
                question = "What's your relationship with writing?",
                audioText = "What's your relationship with writing?",
                category = QuestionCategory.SKILL_ASSESSMENT,
                options = listOf(
                    "I love writing and do it regularly",
                    "I enjoy writing when I have something to say",
                    "I can write but it's not my favorite",
                    "I struggle with writing"
                ),
                domainWeights = mapOf(
                    "cw_001" to 3, "dm_001" to 2, "prog_001" to 0, "da_001" to 0, "ae_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 13,
                question = "How do you approach creating content?",
                audioText = "How do you approach creating content?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "I plan carefully and structure everything",
                    "I start writing and let ideas flow",
                    "I research extensively before writing",
                    "I prefer visual or audio content over text"
                ),
                domainWeights = mapOf(
                    "cw_001" to 3, "dm_001" to 2, "ae_001" to 2, "prog_001" to 0, "da_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 14,
                question = "What interests you more: creating content or analyzing its performance?",
                audioText = "What interests you more: creating content or analyzing its performance?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Creating content",
                    "Analyzing performance",
                    "Both equally",
                    "Neither particularly"
                ),
                domainWeights = mapOf(
                    "cw_001" to 3, "da_001" to 3, "dm_001" to 2, "prog_001" to 1, "ae_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 15,
                question = "How do you feel about persuading and influencing others?",
                audioText = "How do you feel about persuading and influencing others?",
                category = QuestionCategory.PERSONALITY,
                options = listOf(
                    "I enjoy it and I'm good at it",
                    "I can do it when needed",
                    "I prefer not to",
                    "It makes me uncomfortable"
                ),
                domainWeights = mapOf(
                    "dm_001" to 3, "cw_001" to 2, "prog_001" to 0, "da_001" to 0, "ae_001" to 1
                )
            ),
            
            // Data Analysis (Questions 16-20)
            PsychometricQuestion(
                id = 16,
                question = "How do you feel about spreadsheets and data organization?",
                audioText = "How do you feel about spreadsheets and data organization?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "I love organizing data and finding patterns",
                    "I find it useful and interesting",
                    "It's okay, I can work with it",
                    "I find it tedious"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "prog_001" to 1, "dm_001" to 1, "cw_001" to 0, "ae_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 17,
                question = "What do you do when you see a chart or graph?",
                audioText = "What do you do when you see a chart or graph?",
                category = QuestionCategory.COGNITIVE,
                options = listOf(
                    "I analyze the data and look for insights",
                    "I understand what it shows",
                    "I glance at it briefly",
                    "I skip over it"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "dm_001" to 2, "prog_001" to 1, "cw_001" to 1, "ae_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 18,
                question = "How important is accuracy and precision to you?",
                audioText = "How important is accuracy and precision to you?",
                category = QuestionCategory.PERSONALITY,
                options = listOf(
                    "Extremely important, I'm very detail-oriented",
                    "Very important",
                    "Moderately important",
                    "Not a top priority"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "prog_001" to 2, "dm_001" to 1, "cw_001" to 1, "ae_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 19,
                question = "What's your approach to making decisions?",
                audioText = "What's your approach to making decisions?",
                category = QuestionCategory.COGNITIVE,
                options = listOf(
                    "I gather data and analyze before deciding",
                    "I trust my intuition and experience",
                    "I consider multiple perspectives",
                    "I make quick decisions and adapt"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "prog_001" to 2, "dm_001" to 2, "cw_001" to 1, "ae_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 20,
                question = "How do you feel about statistics and probability?",
                audioText = "How do you feel about statistics and probability?",
                category = QuestionCategory.SKILL_ASSESSMENT,
                options = listOf(
                    "I find them fascinating and useful",
                    "I understand them and can use them",
                    "I find them confusing",
                    "I avoid them when possible"
                ),
                domainWeights = mapOf(
                    "da_001" to 3, "prog_001" to 1, "dm_001" to 1, "cw_001" to 0, "ae_001" to 0
                )
            ),
            
            // Audio Engineering & Creative (Questions 21- 25)
            PsychometricQuestion(
                id = 21,
                question = "How important is sound and music in your life?",
                audioText = "How important is sound and music in your life?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Extremely important, I'm passionate about it",
                    "Very important, I enjoy it regularly",
                    "Moderately important",
                    "Not particularly important"
                ),
                domainWeights = mapOf(
                    "ae_001" to 3, "cw_001" to 1, "dm_001" to 1, "prog_001" to 0, "da_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 22,
                question = "What's your experience with audio editing or music production?",
                audioText = "What's your experience with audio editing or music production?",
                category = QuestionCategory.SKILL_ASSESSMENT,
                options = listOf(
                    "I have experience and enjoy it",
                    "I've tried it and found it interesting",
                    "I'm curious but haven't tried",
                    "I haven't tried and not particularly interested"
                ),
                domainWeights = mapOf(
                    "ae_001" to 3, "prog_001" to 0, "dm_001" to 0, "cw_001" to 0, "da_001" to 0
                )
            ),
            PsychometricQuestion(
                id = 23,
                question = "How do you prefer to consume information?",
                audioText = "How do you prefer to consume information?",
                category = QuestionCategory.LEARNING_STYLE,
                options = listOf(
                    "Through audio like podcasts and audiobooks",
                    "Through reading articles and books",
                    "Through videos and visual content",
                    "Through hands-on practice"
                ),
                domainWeights = mapOf(
                    "ae_001" to 3, "cw_001" to 2, "dm_001" to 1, "prog_001" to 1, "da_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 24,
                question = "What type of creative work appeals to you?",
                audioText = "What type of creative work appeals to you?",
                category = QuestionCategory.INTEREST,
                options = listOf(
                    "Audio production and sound design",
                    "Writing and storytelling",
                    "Visual design and graphics",
                    "Technical creation and building"
                ),
                domainWeights = mapOf(
                    "ae_001" to 3, "cw_001" to 3, "prog_001" to 2, "dm_001" to 2, "da_001" to 1
                )
            ),
            PsychometricQuestion(
                id = 25,
                question = "How do you handle feedback on your creative work?",
                audioText = "How do you handle feedback on your creative work?",
                category = QuestionCategory.PERSONALITY,
                options = listOf(
                    "I welcome it and use it to improve",
                    "I consider it carefully",
                    "I find it helpful but sometimes difficult",
                    "I prefer to work independently"
                ),
                domainWeights = mapOf(
                    "ae_001" to 2, "cw_001" to 2, "dm_001" to 2, "prog_001" to 2, "da_001" to 2
                )
            )
        )
    }
    
    fun calculateDomainScores(answers: List<PsychometricAnswer>, questions: List<PsychometricQuestion>): Map<String, Int> {
        val domainScores = mutableMapOf<String, Int>()
        
        answers.forEach { answer ->
            val question = questions.find { it.id == answer.questionId } ?: return@forEach
            val selectedOption = question.options.getOrNull(answer.selectedOptionIndex) ?: return@forEach
            
            question.domainWeights.forEach { (domainId, weight) ->
                domainScores[domainId] = domainScores.getOrDefault(domainId, 0) + weight
            }
        }
        
        return domainScores
    }
    
    fun recommendDomain(scores: Map<String, Int>): String {
        return scores.maxByOrNull { it.value }?.key ?: "prog_001"
    }
}

