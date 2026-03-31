package com.slavakoledov.volleyballscoreboard.ui

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.slavakoledov.volleyballscoreboard.MainActivity
import org.junit.Rule
import org.junit.Test

class ScoreboardScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun tappingScoreChangesDisplayedValue() {
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE)
            .assertTextEquals("0")
            .performClick()

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE)
            .assertTextEquals("1")
    }

    @Test
    fun resetClearsOnlyCurrentScore() {
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE).performClick()
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SCORE).performClick()
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SETS).performClick()

        composeRule.onNodeWithTag(ScoreboardTestTags.RESET_BUTTON).performClick()

        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SCORE).assertTextEquals("0")
        composeRule.onNodeWithTag(ScoreboardTestTags.GUEST_SCORE).assertTextEquals("0")
        composeRule.onNodeWithTag(ScoreboardTestTags.HOME_SETS).assertTextEquals("1")
    }

    @Test
    fun decrementToggleShowsAndHidesDecrementButtons() {
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(0)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(0)

        composeRule.onNodeWithTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON).performClick()

        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(1)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(1)

        composeRule.onNodeWithTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON).performClick()

        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SCORE_DECREMENT).assertCountEquals(0)
        composeRule.onAllNodesWithTag(ScoreboardTestTags.HOME_SETS_DECREMENT).assertCountEquals(0)
    }
}
