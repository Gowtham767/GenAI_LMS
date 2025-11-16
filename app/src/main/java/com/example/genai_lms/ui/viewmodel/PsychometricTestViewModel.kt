package com.example.genai_lms.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.genai_lms.data.model.*
import com.example.genai_lms.data.repository.PsychometricRepository
import com.example.genai_lms.data.repository.PsychometricTestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class PsychometricTestViewModel @Inject constructor(
    private val psychometricRepository: PsychometricRepository,
    private val testRepository: PsychometricTestRepository
) : ViewModel() {

    private val _questions = MutableStateFlow<List<PsychometricQuestion>>(emptyList())
    val questions: StateFlow<List<PsychometricQuestion>> = _questions.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _answers = MutableStateFlow<MutableList<PsychometricAnswer>>(mutableListOf())
    val answers: StateFlow<List<PsychometricAnswer>> = _answers.asStateFlow()

    private val _testState = MutableStateFlow<TestState>(TestState.Loading)
    val testState: StateFlow<TestState> = _testState.asStateFlow()

    private val _recommendedDomain = MutableStateFlow<String?>(null)
    val recommendedDomain: StateFlow<String?> = _recommendedDomain.asStateFlow()

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        _questions.value = testRepository.getQuestions()
        _testState.value = TestState.InProgress
    }

    fun answerQuestion(optionIndex: Int) {
        val currentIndex = _currentQuestionIndex.value
        val question = _questions.value.getOrNull(currentIndex) ?: return

        val answer = PsychometricAnswer(
            questionId = question.id,
            selectedOptionIndex = optionIndex
        )

        val updatedAnswers = _answers.value.toMutableList()
        if (updatedAnswers.size > currentIndex) {
            updatedAnswers[currentIndex] = answer
        } else {
            updatedAnswers.add(answer)
        }
        _answers.value = updatedAnswers

        if (currentIndex < _questions.value.size - 1) {
            _currentQuestionIndex.value = currentIndex + 1
        } else {
            completeTest()
        }
    }

    fun goToPreviousQuestion() {
        if (_currentQuestionIndex.value > 0) {
            _currentQuestionIndex.value = _currentQuestionIndex.value - 1
        }
    }

    fun goToQuestion(index: Int) {
        if (index in 0 until _questions.value.size) {
            _currentQuestionIndex.value = index
        }
    }

    private fun completeTest() {
        viewModelScope.launch {
            _testState.value = TestState.Calculating
            
            val domainScores = testRepository.calculateDomainScores(_answers.value, _questions.value)
            val recommendedDomainId = testRepository.recommendDomain(domainScores)
            
            _recommendedDomain.value = recommendedDomainId
            
            // Calculate learning pace and style
            val learningPace = calculateLearningPace()
            val learningStyle = calculateLearningStyle()
            
            // Save result
            val userId = UUID.randomUUID().toString() // Generate temporary user ID
            val result = PsychometricResult(
                userId = userId,
                cognitiveScore = calculateCognitiveScore(),
                interestScores = domainScores,
                learningPace = learningPace,
                learningStyle = learningStyle,
                recommendedDomains = domainScores.toList()
                    .sortedByDescending { it.second }
                    .take(3)
                    .map { it.first }
            )
            
            psychometricRepository.saveResult(result)
            _testState.value = TestState.Completed(result)
        }
    }

    private fun calculateLearningPace(): String {
        // Simple calculation based on how quickly they answered
        val avgTime = _answers.value.map { System.currentTimeMillis() - it.timestamp }
            .average()
        
        return when {
            avgTime < 5000 -> "Fast"
            avgTime < 15000 -> "Medium"
            else -> "Slow"
        }
    }

    private fun calculateLearningStyle(): String {
        val audioPrefs = _answers.value.count { it.selectedOptionIndex == 1 } // Assuming option 1 is audio-related
        val visualPrefs = _answers.value.count { it.selectedOptionIndex == 3 } // Assuming option 3 is visual
        
        return when {
            audioPrefs > visualPrefs -> "Auditory"
            visualPrefs > audioPrefs -> "Visual"
            else -> "Kinesthetic"
        }
    }

    private fun calculateCognitiveScore(): Int {
        // Calculate based on cognitive questions
        val cognitiveQuestions = _questions.value.filter { it.category == QuestionCategory.COGNITIVE }
        var score = 0
        
        cognitiveQuestions.forEach { question ->
            val answer = _answers.value.find { it.questionId == question.id }
            answer?.let {
                // Higher index options might indicate better cognitive ability
                score += (it.selectedOptionIndex + 1) * 10
            }
        }
        
        return score.coerceIn(0, 100)
    }
}

sealed class TestState {
    object Loading : TestState()
    object InProgress : TestState()
    object Calculating : TestState()
    data class Completed(val result: PsychometricResult) : TestState()
}

