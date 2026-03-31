package com.slavakoledov.volleyballscoreboard.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ScoreboardViewModel(
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _uiState = MutableStateFlow(savedStateHandle.restoreUiState())
    val uiState: StateFlow<ScoreboardUiState> = _uiState.asStateFlow()

    fun incrementHomeScore() = updateState { copy(homeScore = homeScore + 1) }

    fun incrementGuestScore() = updateState { copy(guestScore = guestScore + 1) }

    fun decrementHomeScore() = updateState { copy(homeScore = (homeScore - 1).coerceAtLeast(0)) }

    fun decrementGuestScore() = updateState { copy(guestScore = (guestScore - 1).coerceAtLeast(0)) }

    fun incrementHomeSets() = updateState { copy(homeSets = homeSets + 1) }

    fun incrementGuestSets() = updateState { copy(guestSets = guestSets + 1) }

    fun decrementHomeSets() = updateState { copy(homeSets = (homeSets - 1).coerceAtLeast(0)) }

    fun decrementGuestSets() = updateState { copy(guestSets = (guestSets - 1).coerceAtLeast(0)) }

    fun resetScores() = updateState { copy(homeScore = 0, guestScore = 0) }

    fun toggleDecrementMode() = updateState { copy(decrementModeEnabled = !decrementModeEnabled) }

    private fun updateState(transform: ScoreboardUiState.() -> ScoreboardUiState) {
        val updatedState = _uiState.value.transform()
        _uiState.value = updatedState
        savedStateHandle.saveUiState(updatedState)
    }

    private fun SavedStateHandle.restoreUiState(): ScoreboardUiState = ScoreboardUiState(
        homeScore = get<Int>(KEY_HOME_SCORE) ?: 0,
        guestScore = get<Int>(KEY_GUEST_SCORE) ?: 0,
        homeSets = get<Int>(KEY_HOME_SETS) ?: 0,
        guestSets = get<Int>(KEY_GUEST_SETS) ?: 0,
        decrementModeEnabled = get<Boolean>(KEY_DECREMENT_MODE) ?: false,
    )

    private fun SavedStateHandle.saveUiState(uiState: ScoreboardUiState) {
        set(KEY_HOME_SCORE, uiState.homeScore)
        set(KEY_GUEST_SCORE, uiState.guestScore)
        set(KEY_HOME_SETS, uiState.homeSets)
        set(KEY_GUEST_SETS, uiState.guestSets)
        set(KEY_DECREMENT_MODE, uiState.decrementModeEnabled)
    }

    private companion object {
        const val KEY_HOME_SCORE = "homeScore"
        const val KEY_GUEST_SCORE = "guestScore"
        const val KEY_HOME_SETS = "homeSets"
        const val KEY_GUEST_SETS = "guestSets"
        const val KEY_DECREMENT_MODE = "decrementModeEnabled"
    }
}

