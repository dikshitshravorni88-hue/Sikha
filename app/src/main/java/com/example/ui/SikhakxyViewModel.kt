package com.example.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class SikhakxyScreen {
    Welcome,
    MessageReveal,
}

data class SikhakxyUiState(
    val currentScreen: SikhakxyScreen = SikhakxyScreen.Welcome,
    val revealSequence: Int = 0,
    val burstTrigger: Int = 0,
    val sparkleCount: Int = 0,
)

class SikhakxyViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SikhakxyUiState())
    val uiState: StateFlow<SikhakxyUiState> = _uiState.asStateFlow()

    fun openSpecialMessage() {
        _uiState.update { state ->
            state.copy(
                currentScreen = SikhakxyScreen.MessageReveal,
                revealSequence = state.revealSequence + 1,
                burstTrigger = state.burstTrigger + 1,
            )
        }
    }

    fun returnToWelcome() {
        _uiState.update { state ->
            state.copy(currentScreen = SikhakxyScreen.Welcome)
        }
    }

    fun replayReveal() {
        _uiState.update { state ->
            state.copy(
                revealSequence = state.revealSequence + 1,
                burstTrigger = state.burstTrigger + 1,
            )
        }
    }

    fun triggerCelebration() {
        _uiState.update { state ->
            state.copy(
                burstTrigger = state.burstTrigger + 1,
                sparkleCount = state.sparkleCount + 1,
            )
        }
    }
}
