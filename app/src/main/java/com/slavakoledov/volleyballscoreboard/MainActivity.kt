package com.slavakoledov.volleyballscoreboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.slavakoledov.volleyballscoreboard.ui.ScoreboardRoute
import com.slavakoledov.volleyballscoreboard.ui.theme.VolleyballScoreboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VolleyballScoreboardTheme {
                ScoreboardRoute()
            }
        }
    }
}

