package com.example.genai_lms.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.genai_lms.data.model.Roadmap
import com.example.genai_lms.data.repository.PsychometricRepository
import com.example.genai_lms.data.repository.RoadmapRepository
import com.example.genai_lms.util.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RoadmapViewModel @Inject constructor(
    private val roadmapRepository: RoadmapRepository,
    private val psychometricRepository: PsychometricRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _roadmap = MutableStateFlow<Roadmap?>(null)
    val roadmap: StateFlow<Roadmap?> = _roadmap.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadOrCreateRoadmap()
    }

    private fun loadOrCreateRoadmap() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val userId = preferencesManager.currentUserId.first() ?: "default_user"
                
                // Try to get existing roadmap
                var existingRoadmap = roadmapRepository.getRoadmapByUserId(userId)
                
                if (existingRoadmap == null) {
                    // Get psychometric result to determine domain and pace
                    val result = psychometricRepository.getResultByUserId(userId)
                    val domainId = result?.recommendedDomains?.firstOrNull() ?: "prog_001"
                    val pace = result?.learningPace ?: "Medium"
                    
                    // Create new roadmap
                    existingRoadmap = roadmapRepository.createRoadmap(userId, domainId, pace)
                }
                
                _roadmap.value = existingRoadmap
            } catch (e: Exception) {
                // Handle error - create default roadmap
                val defaultRoadmap = roadmapRepository.createRoadmap("default_user", "prog_001", "Medium")
                _roadmap.value = defaultRoadmap
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshRoadmap() {
        loadOrCreateRoadmap()
    }
}

