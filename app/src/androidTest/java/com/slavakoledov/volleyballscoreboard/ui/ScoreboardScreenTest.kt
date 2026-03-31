package com.slavakoledov.volleyballscoreboard.ui

import android.content.pm.ActivityInfo
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slavakoledov.volleyballscoreboard.ui.theme.VolleyballScoreboardTheme
import org.junit.Rule
import org.junit.Test

class ScoreboardScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun tappingScoreChangesDisplayedValue() {
        setScoreboardContent(
            initialState = ScoreboardUiState(),
            width = 640,
            height = 360,
        )

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE)
            .assertTextEquals("0")
            .performClick()

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE)
            .assertTextEquals("1")
    }

    @Test
    fun resetClearsOnlyCurrentScore() {
        setScoreboardContent(
            initialState = ScoreboardUiState(
                homeScore = 7,
                guestScore = 4,
                homeSets = 1,
                guestSets = 2,
            ),
            width = 640,
            height = 360,
        )

        composeRule.onNodeWithTag(ScoreboardTestTags.RESET_BUTTON).performClick()

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE).assertTextEquals("0")
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SCORE).assertTextEquals("0")
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SETS).assertTextEquals("1")
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SETS).assertTextEquals("2")
    }

    @Test
    fun decrementToggleShowsAndHidesDecrementButtons() {
        setScoreboardContent(
            initialState = ScoreboardUiState(),
            width = 640,
            height = 360,
        )

        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(0)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(0)

        composeRule.onNodeWithTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON).performClick()

        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(1)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(1)

        composeRule.onNodeWithTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON).performClick()

        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(0)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(0)
    }

    @Test
    fun narrowLandscapeLayoutKeepsCoreElementsVisibleForLargeValues() {
        setScoreboardContent(
            initialState = ScoreboardUiState(
                homeScore = 25,
                guestScore = 99,
                homeSets = 3,
                guestSets = 2,
                decrementModeEnabled = true,
            ),
            width = 568,
            height = 320,
        )

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE)
            .assertTextEquals("25")
            .assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SCORE)
            .assertTextEquals("99")
            .assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SETS).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SETS).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.RESET_BUTTON).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SCORE_DECREMENT).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertIsDisplayed()
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SETS_DECREMENT).assertIsDisplayed()
    }

    private fun setScoreboardContent(
        initialState: ScoreboardUiState,
        width: Int,
        height: Int,
    ) {
        composeRule.activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        composeRule.waitForIdle()

        composeRule.setContent {
            VolleyballScoreboardTheme {
                var uiState by remember { mutableStateOf(initialState) }

                Box(
                    modifier = Modifier.requiredSize(width.dp, height.dp),
                ) {
                    ScoreboardScreen(
                        uiState = uiState,
                        onHomeScoreIncrement = {
                            uiState = uiState.copy(homeScore = uiState.homeScore + 1)
                        },
                        onGuestScoreIncrement = {
                            uiState = uiState.copy(guestScore = uiState.guestScore + 1)
                        },
                        onHomeScoreDecrement = {
                            uiState = uiState.copy(
                                homeScore = (uiState.homeScore - 1).coerceAtLeast(0),
                            )
                        },
                        onGuestScoreDecrement = {
                            uiState = uiState.copy(
                                guestScore = (uiState.guestScore - 1).coerceAtLeast(0),
                            )
                        },
                        onHomeSetsIncrement = {
                            uiState = uiState.copy(homeSets = uiState.homeSets + 1)
                        },
                        onGuestSetsIncrement = {
                            uiState = uiState.copy(guestSets = uiState.guestSets + 1)
                        },
                        onHomeSetsDecrement = {
                            uiState = uiState.copy(
                                homeSets = (uiState.homeSets - 1).coerceAtLeast(0),
                            )
                        },
                        onGuestSetsDecrement = {
                            uiState = uiState.copy(
                                guestSets = (uiState.guestSets - 1).coerceAtLeast(0),
                            )
                        },
                        onResetScores = {
                            uiState = uiState.copy(homeScore = 0, guestScore = 0)
                        },
                        onToggleDecrementMode = {
                            uiState = uiState.copy(
                                decrementModeEnabled = !uiState.decrementModeEnabled,
                            )
                        },
                    )
                }
            }
        }
    }
}
