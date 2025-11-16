package com.example.genai_lms.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.genai_lms.data.model.User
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
class DashboardViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            preferencesManager.currentUserId.collect { userId ->
                if (userId != null) {
                    val loadedUser = userRepository.getUserById(userId)
                    _user.value = loadedUser
                } else {
                    _user.value = null
                }
            }
        }
    }

    fun refreshUser() {
        viewModelScope.launch {
            val userId = preferencesManager.currentUserId.first()
            if (userId != null) {
                val loadedUser = userRepository.getUserById(userId)
                _user.value = loadedUser
            }
        }
    }
}

