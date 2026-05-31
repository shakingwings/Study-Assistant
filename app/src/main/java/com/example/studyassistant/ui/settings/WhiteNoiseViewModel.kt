package com.example.studyassistant.ui.settings

import androidx.lifecycle.ViewModel
import com.example.studyassistant.service.WhiteNoisePlayer
import com.example.studyassistant.service.WhiteNoiseType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class WhiteNoiseUiState(
    val selectedType: WhiteNoiseType? = null,
    val isPlaying: Boolean = false,
    val volume: Float = 0.5f,
    val autoPlay: Boolean = false
)

@HiltViewModel
class WhiteNoiseViewModel @Inject constructor(
    private val player: WhiteNoisePlayer
) : ViewModel() {

    private val _uiState = MutableStateFlow(WhiteNoiseUiState())
    val uiState: StateFlow<WhiteNoiseUiState> = _uiState.asStateFlow()

    fun play(type: WhiteNoiseType) {
        try { player.play(type) } catch (_: Exception) { }
        _uiState.update { it.copy(selectedType = type, isPlaying = true) }
    }

    fun togglePlayPause() {
        if (_uiState.value.isPlaying) {
            try { player.pause() } catch (_: Exception) { }
            _uiState.update { it.copy(isPlaying = false) }
        } else {
            try { player.resume() } catch (_: Exception) { }
            _uiState.update { it.copy(isPlaying = true) }
        }
    }

    fun stop() {
        try { player.stop() } catch (_: Exception) { }
        _uiState.update { it.copy(isPlaying = false, selectedType = null) }
    }

    fun setVolume(volume: Float) {
        try { player.setVolume(volume) } catch (_: Exception) { }
        _uiState.update { it.copy(volume = volume) }
    }

    fun setAutoPlay(autoPlay: Boolean) {
        _uiState.update { it.copy(autoPlay = autoPlay) }
    }

    override fun onCleared() {
        super.onCleared()
        player.stop()
    }
}
