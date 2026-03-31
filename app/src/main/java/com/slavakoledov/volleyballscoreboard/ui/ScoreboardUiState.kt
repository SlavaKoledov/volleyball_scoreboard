package com.slavakoledov.volleyballscoreboard.ui

data class ScoreboardUiState(
    val homeScore: Int = 0,
    val guestScore: Int = 0,
    val homeSets: Int = 0,
    val guestSets: Int = 0,
    val decrementModeEnabled: Boolean = false,
)

