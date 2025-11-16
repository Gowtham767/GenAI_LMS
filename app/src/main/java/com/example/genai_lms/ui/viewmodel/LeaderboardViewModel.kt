package com.example.genai_lms.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.genai_lms.data.model.Leaderboard
import com.example.genai_lms.data.model.LeaderboardEntry
import com.example.genai_lms.data.model.LeaderboardType
import com.example.genai_lms.data.repository.UserRepository
import com.example.genai_lms.util.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _leaderboard = MutableStateFlow<Leaderboard?>(null)
    val leaderboard: StateFlow<Leaderboard?> = _leaderboard.asStateFlow()

    private val _selectedType = MutableStateFlow<LeaderboardType>(LeaderboardType.OVERALL)
    val selectedType: StateFlow<LeaderboardType> = _selectedType.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadLeaderboard()
    }

    fun loadLeaderboard() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val userId = preferencesManager.currentUserId.first() ?: "default_user"
                val currentUser = userRepository.getUserById(userId)

                // Generate mock leaderboard data
                // In production, this would come from a backend API
                val entries = generateMockLeaderboardEntries(currentUser?.id ?: "default_user")
                
                val userRank = entries.indexOfFirst { it.userId == (currentUser?.id ?: "default_user") } + 1
                
                _leaderboard.value = Leaderboard(
                    type = _selectedType.value,
                    entries = entries,
                    userRank = if (userRank > 0) userRank else entries.size + 1
                )
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun selectLeaderboardType(type: LeaderboardType) {
        _selectedType.value = type
        loadLeaderboard()
    }

    private fun generateMockLeaderboardEntries(currentUserId: String): List<LeaderboardEntry> {
        // Generate sample leaderboard data
        // In production, this would come from a backend
        return listOf(
            LeaderboardEntry("user1", "Alex", 2500, 45, 1),
            LeaderboardEntry("user2", "Sam", 2300, 38, 2),
            LeaderboardEntry("user3", "Jordan", 2100, 35, 3),
            LeaderboardEntry("user4", "Taylor", 1950, 30, 4),
            LeaderboardEntry("user5", "Casey", 1800, 28, 5),
            LeaderboardEntry(currentUserId, "You", 1500, 25, 6),
            LeaderboardEntry("user7", "Morgan", 1400, 22, 7),
            LeaderboardEntry("user8", "Riley", 1300, 20, 8),
            LeaderboardEntry("user9", "Avery", 1200, 18, 9),
            LeaderboardEntry("user10", "Quinn", 1100, 15, 10)
        )
    }
}

