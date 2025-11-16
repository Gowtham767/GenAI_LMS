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
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            preferencesManager.currentUserId.collect { userId ->
                if (userId != null) {
                    val user = userRepository.getUserById(userId)
                    _currentUser.value = user
                } else {
                    _currentUser.value = null
                }
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = userRepository.registerUser(name, email, password)
            if (result.isSuccess) {
                val user = result.getOrNull()!!
                preferencesManager.setCurrentUserId(user.id)
                _currentUser.value = user
                _uiState.value = AuthUiState.Success(user)
            } else {
                val error = result.exceptionOrNull()
                _uiState.value = AuthUiState.Error(error?.message ?: "Registration failed")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = userRepository.loginUser(email, password)
            if (result.isSuccess) {
                val user = result.getOrNull()!!
                preferencesManager.setCurrentUserId(user.id)
                _currentUser.value = user
                _uiState.value = AuthUiState.Success(user)
            } else {
                val error = result.exceptionOrNull()
                _uiState.value = AuthUiState.Error(error?.message ?: "Login failed")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            preferencesManager.clearCurrentUserId()
            _currentUser.value = null
            _uiState.value = AuthUiState.Idle
        }
    }
}

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: User) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

