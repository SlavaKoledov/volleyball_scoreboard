package com.slavakoledov.volleyballscoreboard.ui

import android.view.SoundEffectConstants
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.slavakoledov.volleyballscoreboard.ui.theme.VolleyballScoreboardTheme

object ScoreboardTestTags {
    const val HOME_SCORE = "home-score"
    const val GUEST_SCORE = "guest-score"
    const val HOME_SETS = "home-sets"
    const val GUEST_SETS = "guest-sets"
    const val RESET_BUTTON = "reset-button"
    const val TOGGLE_DECREMENT_BUTTON = "toggle-decrement-button"
    const val HOME_SCORE_DECREMENT = "home-score-decrement"
    const val GUEST_SCORE_DECREMENT = "guest-score-decrement"
    const val HOME_SETS_DECREMENT = "home-sets-decrement"
    const val GUEST_SETS_DECREMENT = "guest-sets-decrement"
}

private object ScoreboardPalette {
    val Background = Color(0xFF383838)
    val ScoreCard = Color(0xFF696969)
    val LightButton = Color(0xFFD3D3D3)
    val WhiteButton = Color(0xFFFBFBFB)
    val ScoreYellow = Color(0xFFFBFC0A)
    val TextBlack = Color(0xFF111111)
    val WhiteText = Color(0xFFFBFBFB)
}

@Composable
fun ScoreboardRoute(
    viewModel: ScoreboardViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ScoreboardScreen(
        uiState = uiState,
        onHomeScoreIncrement = viewModel::incrementHomeScore,
        onGuestScoreIncrement = viewModel::incrementGuestScore,
        onHomeScoreDecrement = viewModel::decrementHomeScore,
        onGuestScoreDecrement = viewModel::decrementGuestScore,
        onHomeSetsIncrement = viewModel::incrementHomeSets,
        onGuestSetsIncrement = viewModel::incrementGuestSets,
        onHomeSetsDecrement = viewModel::decrementHomeSets,
        onGuestSetsDecrement = viewModel::decrementGuestSets,
        onResetScores = viewModel::resetScores,
        onToggleDecrementMode = viewModel::toggleDecrementMode,
    )
}

@Composable
fun ScoreboardScreen(
    uiState: ScoreboardUiState,
    onHomeScoreIncrement: () -> Unit,
    onGuestScoreIncrement: () -> Unit,
    onHomeScoreDecrement: () -> Unit,
    onGuestScoreDecrement: () -> Unit,
    onHomeSetsIncrement: () -> Unit,
    onGuestSetsIncrement: () -> Unit,
    onHomeSetsDecrement: () -> Unit,
    onGuestSetsDecrement: () -> Unit,
    onResetScores: () -> Unit,
    onToggleDecrementMode: () -> Unit,
) {
    val view = LocalView.current
    val interactionSource = remember { MutableInteractionSource() }
    val clickAndRun: (() -> Unit) -> Unit = { action ->
        view.playSoundEffect(SoundEffectConstants.CLICK)
        action()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ScoreboardPalette.Background,
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            val isLandscape = maxWidth > maxHeight
            val cardGapWeight = if (isLandscape) 0.54f else 0.18f
            val cardAspectRatio = if (isLandscape) 0.88f else 0.74f
            val cardScoreSize = if (isLandscape) 136.sp else 110.sp
            val setValueWidth = if (isLandscape) 66.dp else 58.dp
            val setValueHeight = if (isLandscape) 76.dp else 68.dp
            val bottomButtonHeight = if (isLandscape) 60.dp else 54.dp

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(if (isLandscape) 22.dp else 16.dp),
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ScoreCard(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(cardAspectRatio),
                            score = uiState.homeScore,
                            scoreFontSize = cardScoreSize,
                            showDecrement = uiState.decrementModeEnabled,
                            decrementTag = ScoreboardTestTags.HOME_SCORE_DECREMENT,
                            onIncrement = { clickAndRun(onHomeScoreIncrement) },
                            onDecrement = { clickAndRun(onHomeScoreDecrement) },
                            scoreTag = ScoreboardTestTags.HOME_SCORE,
                            interactionSource = interactionSource,
                        )

                        Spacer(modifier = Modifier.weight(cardGapWeight))

                        ScoreCard(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(cardAspectRatio),
                            score = uiState.guestScore,
                            scoreFontSize = cardScoreSize,
                            showDecrement = uiState.decrementModeEnabled,
                            decrementTag = ScoreboardTestTags.GUEST_SCORE_DECREMENT,
                            onIncrement = { clickAndRun(onGuestScoreIncrement) },
                            onDecrement = { clickAndRun(onGuestScoreDecrement) },
                            scoreTag = ScoreboardTestTags.GUEST_SCORE,
                            interactionSource = interactionSource,
                        )
                    }

                    SetsPanel(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = if (isLandscape) 4.dp else 0.dp),
                        homeSets = uiState.homeSets,
                        guestSets = uiState.guestSets,
                        setValueWidth = setValueWidth,
                        setValueHeight = setValueHeight,
                        showDecrement = uiState.decrementModeEnabled,
                        onHomeSetsIncrement = { clickAndRun(onHomeSetsIncrement) },
                        onGuestSetsIncrement = { clickAndRun(onGuestSetsIncrement) },
                        onHomeSetsDecrement = { clickAndRun(onHomeSetsDecrement) },
                        onGuestSetsDecrement = { clickAndRun(onGuestSetsDecrement) },
                        interactionSource = interactionSource,
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ActionButton(
                        modifier = Modifier
                            .widthIn(min = 80.dp)
                            .height(bottomButtonHeight)
                            .testTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON),
                        text = "-1",
                        containerColor = ScoreboardPalette.LightButton,
                        onClick = { clickAndRun(onToggleDecrementMode) },
                    )

                    Spacer(modifier = Modifier.size(14.dp))

                    ActionButton(
                        modifier = Modifier
                            .widthIn(min = if (isLandscape) 156.dp else 142.dp)
                            .height(bottomButtonHeight)
                            .testTag(ScoreboardTestTags.RESET_BUTTON),
                        text = "Сбросить",
                        containerColor = ScoreboardPalette.WhiteButton,
                        onClick = { clickAndRun(onResetScores) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreCard(
    modifier: Modifier,
    score: Int,
    scoreFontSize: androidx.compose.ui.unit.TextUnit,
    showDecrement: Boolean,
    decrementTag: String,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    scoreTag: String,
    interactionSource: MutableInteractionSource,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(28.dp))
            .background(ScoreboardPalette.ScoreCard)
            .padding(14.dp),
    ) {
        Text(
            text = score.toString(),
            modifier = Modifier
                .align(Alignment.Center)
                .testTag(scoreTag)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onIncrement,
                ),
            fontSize = scoreFontSize,
            lineHeight = scoreFontSize,
            fontWeight = FontWeight.Light,
            color = ScoreboardPalette.ScoreYellow,
            textAlign = TextAlign.Center,
        )

        if (showDecrement) {
            ActionButton(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .size(width = 112.dp, height = 112.dp)
                    .testTag(decrementTag),
                text = "-1",
                textSize = 32.sp,
                containerColor = ScoreboardPalette.LightButton,
                cornerRadius = 18.dp,
                onClick = onDecrement,
            )
        }
    }
}

@Composable
private fun SetsPanel(
    modifier: Modifier,
    homeSets: Int,
    guestSets: Int,
    setValueWidth: androidx.compose.ui.unit.Dp,
    setValueHeight: androidx.compose.ui.unit.Dp,
    showDecrement: Boolean,
    onHomeSetsIncrement: () -> Unit,
    onGuestSetsIncrement: () -> Unit,
    onHomeSetsDecrement: () -> Unit,
    onGuestSetsDecrement: () -> Unit,
    interactionSource: MutableInteractionSource,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.Top,
    ) {
        SetCounter(
            value = homeSets,
            valueTag = ScoreboardTestTags.HOME_SETS,
            decrementTag = ScoreboardTestTags.HOME_SETS_DECREMENT,
            showDecrement = showDecrement,
            setValueWidth = setValueWidth,
            setValueHeight = setValueHeight,
            onIncrement = onHomeSetsIncrement,
            onDecrement = onHomeSetsDecrement,
            interactionSource = interactionSource,
        )

        SetCounter(
            value = guestSets,
            valueTag = ScoreboardTestTags.GUEST_SETS,
            decrementTag = ScoreboardTestTags.GUEST_SETS_DECREMENT,
            showDecrement = showDecrement,
            setValueWidth = setValueWidth,
            setValueHeight = setValueHeight,
            onIncrement = onGuestSetsIncrement,
            onDecrement = onGuestSetsDecrement,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun SetCounter(
    value: Int,
    valueTag: String,
    decrementTag: String,
    showDecrement: Boolean,
    setValueWidth: androidx.compose.ui.unit.Dp,
    setValueHeight: androidx.compose.ui.unit.Dp,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    interactionSource: MutableInteractionSource,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = setValueWidth, height = setValueHeight)
                .clip(RoundedCornerShape(18.dp))
                .background(ScoreboardPalette.ScoreCard),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = value.toString(),
                modifier = Modifier
                    .testTag(valueTag)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onIncrement,
                    ),
                fontSize = 34.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.SemiBold,
                color = ScoreboardPalette.WhiteText,
                textAlign = TextAlign.Center,
            )
        }

        if (showDecrement) {
            ActionButton(
                modifier = Modifier
                    .size(width = setValueWidth, height = 58.dp)
                    .testTag(decrementTag),
                text = "-1",
                textSize = 26.sp,
                containerColor = ScoreboardPalette.LightButton,
                cornerRadius = 14.dp,
                onClick = onDecrement,
            )
        } else {
            Spacer(modifier = Modifier.height(58.dp))
        }
    }
}

@Composable
private fun ActionButton(
    modifier: Modifier,
    text: String,
    containerColor: Color,
    onClick: () -> Unit,
    textSize: androidx.compose.ui.unit.TextUnit = 22.sp,
    cornerRadius: androidx.compose.ui.unit.Dp = 16.dp,
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(cornerRadius),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = ScoreboardPalette.TextBlack,
        ),
        contentPadding = ButtonDefaults.ContentPadding,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = textSize,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
            ),
        )
    }
}

@Preview(
    widthDp = 1280,
    heightDp = 720,
    showBackground = true,
    backgroundColor = 0xFF383838,
)
@Composable
private fun ScoreboardScreenPreview() {
    VolleyballScoreboardTheme {
        ScoreboardScreen(
            uiState = ScoreboardUiState(
                homeScore = 2,
                guestScore = 2,
                homeSets = 0,
                guestSets = 0,
                decrementModeEnabled = true,
            ),
            onHomeScoreIncrement = {},
            onGuestScoreIncrement = {},
            onHomeScoreDecrement = {},
            onGuestScoreDecrement = {},
            onHomeSetsIncrement = {},
            onGuestSetsIncrement = {},
            onHomeSetsDecrement = {},
            onGuestSetsDecrement = {},
            onResetScores = {},
            onToggleDecrementMode = {},
        )
    }
}

