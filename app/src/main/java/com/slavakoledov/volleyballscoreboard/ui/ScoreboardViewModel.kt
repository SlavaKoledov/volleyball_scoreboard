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

    fun incrementHomeScore(): Boolean = updateState { copy(homeScore = homeScore + 1) }

    fun incrementGuestScore(): Boolean = updateState { copy(guestScore = guestScore + 1) }

    fun decrementHomeScore(): Boolean = updateState {
        if (homeScore == 0) this else copy(homeScore = homeScore - 1)
    }

    fun decrementGuestScore(): Boolean = updateState {
        if (guestScore == 0) this else copy(guestScore = guestScore - 1)
    }

    fun incrementHomeSets(): Boolean = updateState { copy(homeSets = homeSets + 1) }

    fun incrementGuestSets(): Boolean = updateState { copy(guestSets = guestSets + 1) }

    fun decrementHomeSets(): Boolean = updateState {
        if (homeSets == 0) this else copy(homeSets = homeSets - 1)
    }

    fun decrementGuestSets(): Boolean = updateState {
        if (guestSets == 0) this else copy(guestSets = guestSets - 1)
    }

    fun resetScores(): Boolean = updateState {
        if (homeScore == 0 && guestScore == 0) this else copy(homeScore = 0, guestScore = 0)
    }

    fun toggleDecrementMode(): Boolean = updateState {
        copy(decrementModeEnabled = !decrementModeEnabled)
    }

    private fun updateState(transform: ScoreboardUiState.() -> ScoreboardUiState): Boolean {
        val currentState = _uiState.value
        val updatedState = currentState.transform()
        if (updatedState == currentState) {
            return false
        }
        _uiState.value = updatedState
        savedStateHandle.saveUiState(updatedState)
        return true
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
