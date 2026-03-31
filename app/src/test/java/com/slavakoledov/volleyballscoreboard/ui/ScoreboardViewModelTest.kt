package com.slavakoledov.volleyballscoreboard.ui

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ScoreboardViewModelTest {

    private lateinit var viewModel: ScoreboardViewModel

    @Before
    fun setUp() {
        viewModel = ScoreboardViewModel(SavedStateHandle())
    }

    @Test
    fun incrementHomeScore_increasesHomeScore() {
        viewModel.incrementHomeScore()

        assertEquals(1, viewModel.uiState.value.homeScore)
    }

    @Test
    fun incrementHomeScore_returnsTrueWhenStateChanges() {
        assertTrue(viewModel.incrementHomeScore())
    }

    @Test
    fun incrementGuestScore_increasesGuestScore() {
        viewModel.incrementGuestScore()

        assertEquals(1, viewModel.uiState.value.guestScore)
    }

    @Test
    fun decrementScore_doesNotGoBelowZero() {
        viewModel.decrementHomeScore()
        viewModel.decrementGuestScore()

        assertEquals(0, viewModel.uiState.value.homeScore)
        assertEquals(0, viewModel.uiState.value.guestScore)
    }

    @Test
    fun decrementHomeScore_returnsFalseWhenStateDoesNotChange() {
        assertFalse(viewModel.decrementHomeScore())
    }

    @Test
    fun incrementHomeSets_increasesHomeSets() {
        viewModel.incrementHomeSets()

        assertEquals(1, viewModel.uiState.value.homeSets)
    }

    @Test
    fun incrementGuestSets_increasesGuestSets() {
        viewModel.incrementGuestSets()

        assertEquals(1, viewModel.uiState.value.guestSets)
    }

    @Test
    fun decrementSets_doesNotGoBelowZero() {
        viewModel.decrementHomeSets()
        viewModel.decrementGuestSets()

        assertEquals(0, viewModel.uiState.value.homeSets)
        assertEquals(0, viewModel.uiState.value.guestSets)
    }

    @Test
    fun resetScores_resetsOnlyPartyScore() {
        viewModel.incrementHomeScore()
        viewModel.incrementGuestScore()
        viewModel.incrementHomeSets()
        viewModel.incrementGuestSets()

        viewModel.resetScores()

        assertEquals(0, viewModel.uiState.value.homeScore)
        assertEquals(0, viewModel.uiState.value.guestScore)
        assertEquals(1, viewModel.uiState.value.homeSets)
        assertEquals(1, viewModel.uiState.value.guestSets)
    }

    @Test
    fun resetScores_returnsFalseWhenPartyScoreIsAlreadyZero() {
        assertFalse(viewModel.resetScores())
    }

    @Test
    fun toggleDecrementMode_switchesVisibilityState() {
        assertFalse(viewModel.uiState.value.decrementModeEnabled)

        viewModel.toggleDecrementMode()
        assertTrue(viewModel.uiState.value.decrementModeEnabled)

        viewModel.toggleDecrementMode()
        assertFalse(viewModel.uiState.value.decrementModeEnabled)
    }
}
