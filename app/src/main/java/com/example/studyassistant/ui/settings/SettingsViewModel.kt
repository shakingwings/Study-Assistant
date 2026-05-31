package com.example.studyassistant.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val darkMode: Boolean = false,
    val followSystem: Boolean = true,
    val themeId: String = "default_purple"
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    settings?.let {
                        _uiState.update { state ->
                            state.copy(
                                darkMode = it.darkMode,
                                followSystem = it.darkModeFollowSystem,
                                themeId = it.themeId
                            )
                        }
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun updateDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(darkMode = enabled) }
        viewModelScope.launch {
            try { userRepository.updateDarkMode(enabled) } catch (_: Exception) { }
        }
    }

    fun updateFollowSystem(follow: Boolean) {
        _uiState.update { it.copy(followSystem = follow) }
        viewModelScope.launch {
            try { userRepository.updateDarkModeFollowSystem(follow) } catch (_: Exception) { }
        }
    }

    fun updateThemeId(themeId: String) {
        _uiState.update { it.copy(themeId = themeId) }
        viewModelScope.launch {
            try { userRepository.updateThemeId(themeId) } catch (_: Exception) { }
        }
    }
}
