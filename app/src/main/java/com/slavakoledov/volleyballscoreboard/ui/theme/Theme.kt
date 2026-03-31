package com.slavakoledov.volleyballscoreboard.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ScoreboardColorScheme = darkColorScheme(
    background = Color(0xFF383838),
    surface = Color(0xFF383838),
    primary = Color(0xFFFBFC0A),
    onPrimary = Color(0xFF111111),
    secondary = Color(0xFFD3D3D3),
    onSecondary = Color(0xFF111111),
)

@Composable
fun VolleyballScoreboardTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = ScoreboardColorScheme,
        typography = Typography(),
        content = content,
    )
}

