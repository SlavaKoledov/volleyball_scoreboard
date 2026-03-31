package com.slavakoledov.volleyballscoreboard.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.slavakoledov.volleyballscoreboard.ui.theme.VolleyballScoreboardTheme
import kotlin.math.min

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

private data class ScoreboardLayoutMetrics(
    val isLandscape: Boolean,
    val outerHorizontalPadding: Dp,
    val outerVerticalPadding: Dp,
    val sectionSpacing: Dp,
    val topRowSpacing: Dp,
    val portraitTopSpacing: Dp,
    val centerColumnWidth: Dp,
    val setsTopPadding: Dp,
    val setCounterSpacing: Dp,
    val setValueHeight: Dp,
    val setButtonHeight: Dp,
    val bottomRowWidthFraction: Float,
    val bottomButtonHeight: Dp,
    val bottomButtonSpacing: Dp,
    val bottomButtonTextSize: TextUnit,
)

@Composable
fun ScoreboardRoute(
    viewModel: ScoreboardViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val soundPlayer = rememberScoreSoundPlayer()

    ScoreboardScreen(
        uiState = uiState,
        onHomeScoreIncrement = { if (viewModel.incrementHomeScore()) soundPlayer.play() },
        onGuestScoreIncrement = { if (viewModel.incrementGuestScore()) soundPlayer.play() },
        onHomeScoreDecrement = { if (viewModel.decrementHomeScore()) soundPlayer.play() },
        onGuestScoreDecrement = { if (viewModel.decrementGuestScore()) soundPlayer.play() },
        onHomeSetsIncrement = { if (viewModel.incrementHomeSets()) soundPlayer.play() },
        onGuestSetsIncrement = { if (viewModel.incrementGuestSets()) soundPlayer.play() },
        onHomeSetsDecrement = { if (viewModel.decrementHomeSets()) soundPlayer.play() },
        onGuestSetsDecrement = { if (viewModel.decrementGuestSets()) soundPlayer.play() },
        onResetScores = { viewModel.resetScores() },
        onToggleDecrementMode = { viewModel.toggleDecrementMode() },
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
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ScoreboardPalette.Background,
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
        ) {
            val metrics = remember(maxWidth, maxHeight) {
                calculateScoreboardLayoutMetrics(
                    maxWidth = maxWidth,
                    maxHeight = maxHeight,
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = metrics.outerHorizontalPadding,
                        vertical = metrics.outerVerticalPadding,
                    ),
                verticalArrangement = Arrangement.spacedBy(metrics.sectionSpacing),
            ) {
                if (metrics.isLandscape) {
                    LandscapeScoreboardTop(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        uiState = uiState,
                        metrics = metrics,
                        onHomeScoreIncrement = onHomeScoreIncrement,
                        onGuestScoreIncrement = onGuestScoreIncrement,
                        onHomeScoreDecrement = onHomeScoreDecrement,
                        onGuestScoreDecrement = onGuestScoreDecrement,
                        onHomeSetsIncrement = onHomeSetsIncrement,
                        onGuestSetsIncrement = onGuestSetsIncrement,
                        onHomeSetsDecrement = onHomeSetsDecrement,
                        onGuestSetsDecrement = onGuestSetsDecrement,
                    )
                } else {
                    PortraitScoreboardTop(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        uiState = uiState,
                        metrics = metrics,
                        onHomeScoreIncrement = onHomeScoreIncrement,
                        onGuestScoreIncrement = onGuestScoreIncrement,
                        onHomeScoreDecrement = onHomeScoreDecrement,
                        onGuestScoreDecrement = onGuestScoreDecrement,
                        onHomeSetsIncrement = onHomeSetsIncrement,
                        onGuestSetsIncrement = onGuestSetsIncrement,
                        onHomeSetsDecrement = onHomeSetsDecrement,
                        onGuestSetsDecrement = onGuestSetsDecrement,
                    )
                }

                BottomActionRow(
                    modifier = Modifier
                        .fillMaxWidth(metrics.bottomRowWidthFraction)
                        .align(Alignment.CenterHorizontally),
                    metrics = metrics,
                    onResetScores = onResetScores,
                    onToggleDecrementMode = onToggleDecrementMode,
                )
            }
        }
    }
}

@Composable
private fun LandscapeScoreboardTop(
    modifier: Modifier,
    uiState: ScoreboardUiState,
    metrics: ScoreboardLayoutMetrics,
    onHomeScoreIncrement: () -> Unit,
    onGuestScoreIncrement: () -> Unit,
    onHomeScoreDecrement: () -> Unit,
    onGuestScoreDecrement: () -> Unit,
    onHomeSetsIncrement: () -> Unit,
    onGuestSetsIncrement: () -> Unit,
    onHomeSetsDecrement: () -> Unit,
    onGuestSetsDecrement: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(metrics.topRowSpacing),
        verticalAlignment = Alignment.Top,
    ) {
        ScoreCard(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            score = uiState.homeScore,
            showDecrement = uiState.decrementModeEnabled,
            decrementTag = ScoreboardTestTags.HOME_SCORE_DECREMENT,
            onIncrement = onHomeScoreIncrement,
            onDecrement = onHomeScoreDecrement,
            scoreTag = ScoreboardTestTags.HOME_SCORE,
            interactionSource = interactionSource,
        )

        SetsPanel(
            modifier = Modifier
                .width(metrics.centerColumnWidth)
                .padding(top = metrics.setsTopPadding),
            homeSets = uiState.homeSets,
            guestSets = uiState.guestSets,
            showDecrement = uiState.decrementModeEnabled,
            metrics = metrics,
            onHomeSetsIncrement = onHomeSetsIncrement,
            onGuestSetsIncrement = onGuestSetsIncrement,
            onHomeSetsDecrement = onHomeSetsDecrement,
            onGuestSetsDecrement = onGuestSetsDecrement,
            interactionSource = interactionSource,
        )

        ScoreCard(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            score = uiState.guestScore,
            showDecrement = uiState.decrementModeEnabled,
            decrementTag = ScoreboardTestTags.GUEST_SCORE_DECREMENT,
            onIncrement = onGuestScoreIncrement,
            onDecrement = onGuestScoreDecrement,
            scoreTag = ScoreboardTestTags.GUEST_SCORE,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun PortraitScoreboardTop(
    modifier: Modifier,
    uiState: ScoreboardUiState,
    metrics: ScoreboardLayoutMetrics,
    onHomeScoreIncrement: () -> Unit,
    onGuestScoreIncrement: () -> Unit,
    onHomeScoreDecrement: () -> Unit,
    onGuestScoreDecrement: () -> Unit,
    onHomeSetsIncrement: () -> Unit,
    onGuestSetsIncrement: () -> Unit,
    onHomeSetsDecrement: () -> Unit,
    onGuestSetsDecrement: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(metrics.portraitTopSpacing),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SetsPanel(
            modifier = Modifier
                .width(metrics.centerColumnWidth)
                .padding(top = metrics.setsTopPadding),
            homeSets = uiState.homeSets,
            guestSets = uiState.guestSets,
            showDecrement = uiState.decrementModeEnabled,
            metrics = metrics,
            onHomeSetsIncrement = onHomeSetsIncrement,
            onGuestSetsIncrement = onGuestSetsIncrement,
            onHomeSetsDecrement = onHomeSetsDecrement,
            onGuestSetsDecrement = onGuestSetsDecrement,
            interactionSource = interactionSource,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(metrics.topRowSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ScoreCard(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                score = uiState.homeScore,
                showDecrement = uiState.decrementModeEnabled,
                decrementTag = ScoreboardTestTags.HOME_SCORE_DECREMENT,
                onIncrement = onHomeScoreIncrement,
                onDecrement = onHomeScoreDecrement,
                scoreTag = ScoreboardTestTags.HOME_SCORE,
                interactionSource = interactionSource,
            )

            ScoreCard(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                score = uiState.guestScore,
                showDecrement = uiState.decrementModeEnabled,
                decrementTag = ScoreboardTestTags.GUEST_SCORE_DECREMENT,
                onIncrement = onGuestScoreIncrement,
                onDecrement = onGuestScoreDecrement,
                scoreTag = ScoreboardTestTags.GUEST_SCORE,
                interactionSource = interactionSource,
            )
        }
    }
}

@Composable
private fun BottomActionRow(
    modifier: Modifier,
    metrics: ScoreboardLayoutMetrics,
    onResetScores: () -> Unit,
    onToggleDecrementMode: () -> Unit,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(metrics.bottomButtonSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ActionButton(
            modifier = Modifier
                .weight(0.95f)
                .height(metrics.bottomButtonHeight)
                .testTag(ScoreboardTestTags.TOGGLE_DECREMENT_BUTTON),
            text = "-1",
            textSize = metrics.bottomButtonTextSize,
            containerColor = ScoreboardPalette.LightButton,
            onClick = onToggleDecrementMode,
        )

        ActionButton(
            modifier = Modifier
                .weight(1.65f)
                .height(metrics.bottomButtonHeight)
                .testTag(ScoreboardTestTags.RESET_BUTTON),
            text = "Сбросить",
            textSize = metrics.bottomButtonTextSize,
            containerColor = ScoreboardPalette.WhiteButton,
            onClick = onResetScores,
        )
    }
}

@Composable
private fun ScoreCard(
    modifier: Modifier,
    score: Int,
    showDecrement: Boolean,
    decrementTag: String,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    scoreTag: String,
    interactionSource: MutableInteractionSource,
) {
    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(26.dp))
            .background(ScoreboardPalette.ScoreCard),
    ) {
        val width = maxWidth.value
        val height = maxHeight.value
        val innerPadding = min(width, height).coerceIn(10f, 18f).dp * 0.72f
        val buttonWidth = (width * 0.34f).coerceIn(62f, 94f).dp
        val buttonHeight = (height * 0.22f).coerceIn(48f, 76f).dp
        val scoreFontSize = calculateScoreFontSize(
            score = score,
            width = width,
            height = height,
            showDecrement = showDecrement,
        )
        val scoreLift = if (showDecrement) buttonHeight * 0.18f else 0.dp

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = scoreLift),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = score.toString(),
                    modifier = Modifier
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
                    maxLines = 1,
                    softWrap = false,
                )
            }

            if (showDecrement) {
                ActionButton(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .width(buttonWidth)
                        .height(buttonHeight)
                        .testTag(decrementTag),
                    text = "-1",
                    textSize = min(buttonWidth.value * 0.28f, buttonHeight.value * 0.40f)
                        .coerceIn(18f, 28f)
                        .sp,
                    containerColor = ScoreboardPalette.LightButton,
                    cornerRadius = 16.dp,
                    onClick = onDecrement,
                )
            }
        }
    }
}

@Composable
private fun SetsPanel(
    modifier: Modifier,
    homeSets: Int,
    guestSets: Int,
    showDecrement: Boolean,
    metrics: ScoreboardLayoutMetrics,
    onHomeSetsIncrement: () -> Unit,
    onGuestSetsIncrement: () -> Unit,
    onHomeSetsDecrement: () -> Unit,
    onGuestSetsDecrement: () -> Unit,
    interactionSource: MutableInteractionSource,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(metrics.setCounterSpacing),
        verticalAlignment = Alignment.Top,
    ) {
        SetCounter(
            modifier = Modifier.weight(1f),
            value = homeSets,
            valueTag = ScoreboardTestTags.HOME_SETS,
            decrementTag = ScoreboardTestTags.HOME_SETS_DECREMENT,
            showDecrement = showDecrement,
            valueHeight = metrics.setValueHeight,
            buttonHeight = metrics.setButtonHeight,
            onIncrement = onHomeSetsIncrement,
            onDecrement = onHomeSetsDecrement,
            interactionSource = interactionSource,
        )

        SetCounter(
            modifier = Modifier.weight(1f),
            value = guestSets,
            valueTag = ScoreboardTestTags.GUEST_SETS,
            decrementTag = ScoreboardTestTags.GUEST_SETS_DECREMENT,
            showDecrement = showDecrement,
            valueHeight = metrics.setValueHeight,
            buttonHeight = metrics.setButtonHeight,
            onIncrement = onGuestSetsIncrement,
            onDecrement = onGuestSetsDecrement,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun SetCounter(
    modifier: Modifier,
    value: Int,
    valueTag: String,
    decrementTag: String,
    showDecrement: Boolean,
    valueHeight: Dp,
    buttonHeight: Dp,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    interactionSource: MutableInteractionSource,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(valueHeight)
                .clip(RoundedCornerShape(18.dp))
                .background(ScoreboardPalette.ScoreCard),
            contentAlignment = Alignment.Center,
        ) {
            val fontSize = calculateSetFontSize(
                value = value,
                width = maxWidth.value,
                height = maxHeight.value,
            )

            Text(
                text = value.toString(),
                modifier = Modifier
                    .testTag(valueTag)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onIncrement,
                    ),
                fontSize = fontSize,
                lineHeight = fontSize,
                fontWeight = FontWeight.SemiBold,
                color = ScoreboardPalette.WhiteText,
                textAlign = TextAlign.Center,
                maxLines = 1,
                softWrap = false,
            )
        }

        if (showDecrement) {
            ActionButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(buttonHeight)
                    .testTag(decrementTag),
                text = "-1",
                textSize = min(buttonHeight.value * 0.42f, 24f).sp,
                containerColor = ScoreboardPalette.LightButton,
                cornerRadius = 14.dp,
                onClick = onDecrement,
            )
        } else {
            Spacer(modifier = Modifier.height(buttonHeight))
        }
    }
}

@Composable
private fun ActionButton(
    modifier: Modifier,
    text: String,
    containerColor: Color,
    onClick: () -> Unit,
    textSize: TextUnit = 22.sp,
    cornerRadius: Dp = 16.dp,
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(cornerRadius),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = ScoreboardPalette.TextBlack,
        ),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = textSize,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
            ),
            maxLines = 1,
            softWrap = false,
        )
    }
}

private fun calculateScoreboardLayoutMetrics(
    maxWidth: Dp,
    maxHeight: Dp,
): ScoreboardLayoutMetrics {
    val width = maxWidth.value
    val height = maxHeight.value
    val isLandscape = width >= height
    val shortSide = min(width, height)

    val outerHorizontalPadding = (width * if (isLandscape) 0.022f else 0.045f)
        .coerceIn(10f, 22f)
        .dp
    val outerVerticalPadding = (height * if (isLandscape) 0.03f else 0.04f)
        .coerceIn(10f, 18f)
        .dp
    val sectionSpacing = (shortSide * 0.03f).coerceIn(10f, 18f).dp
    val topRowSpacing = (width * if (isLandscape) 0.017f else 0.03f)
        .coerceIn(8f, 16f)
        .dp
    val portraitTopSpacing = (height * 0.025f).coerceIn(10f, 18f).dp
    val centerColumnWidth = if (isLandscape) {
        (width * 0.18f).coerceIn(102f, 136f).dp
    } else {
        (width * 0.36f).coerceIn(112f, 160f).dp
    }
    val setCounterSpacing = (centerColumnWidth.value * 0.08f).coerceIn(6f, 10f).dp
    val setValueHeight = (height * if (isLandscape) 0.185f else 0.11f)
        .coerceIn(52f, 78f)
        .dp
    val setButtonHeight = (height * if (isLandscape) 0.12f else 0.08f)
        .coerceIn(40f, 56f)
        .dp
    val setsTopPadding = (height * if (isLandscape) 0.01f else 0.0f)
        .coerceIn(0f, 8f)
        .dp
    val bottomRowWidthFraction = when {
        !isLandscape -> 0.92f
        width < 560f -> 0.58f
        width < 700f -> 0.54f
        else -> 0.48f
    }
    val bottomButtonHeight = (height * if (isLandscape) 0.12f else 0.08f)
        .coerceIn(46f, 60f)
        .dp
    val bottomButtonSpacing = (width * 0.02f).coerceIn(10f, 16f).dp
    val bottomButtonTextSize = (bottomButtonHeight.value * 0.36f)
        .coerceIn(17f, 23f)
        .sp

    return ScoreboardLayoutMetrics(
        isLandscape = isLandscape,
        outerHorizontalPadding = outerHorizontalPadding,
        outerVerticalPadding = outerVerticalPadding,
        sectionSpacing = sectionSpacing,
        topRowSpacing = topRowSpacing,
        portraitTopSpacing = portraitTopSpacing,
        centerColumnWidth = centerColumnWidth,
        setsTopPadding = setsTopPadding,
        setCounterSpacing = setCounterSpacing,
        setValueHeight = setValueHeight,
        setButtonHeight = setButtonHeight,
        bottomRowWidthFraction = bottomRowWidthFraction,
        bottomButtonHeight = bottomButtonHeight,
        bottomButtonSpacing = bottomButtonSpacing,
        bottomButtonTextSize = bottomButtonTextSize,
    )
}

private fun calculateScoreFontSize(
    score: Int,
    width: Float,
    height: Float,
    showDecrement: Boolean,
): TextUnit {
    val digits = score.toString().length
    val widthFactor = when (digits) {
        1 -> 0.82f
        2 -> 0.47f
        3 -> 0.33f
        else -> 0.27f
    }
    val heightFactor = if (showDecrement) 0.46f else 0.62f
    return min(width * widthFactor, height * heightFactor)
        .coerceIn(52f, 156f)
        .sp
}

private fun calculateSetFontSize(
    value: Int,
    width: Float,
    height: Float,
): TextUnit {
    val digits = value.toString().length
    val widthFactor = when (digits) {
        1 -> 0.54f
        2 -> 0.34f
        else -> 0.26f
    }
    return min(width * widthFactor, height * 0.56f)
        .coerceIn(22f, 34f)
        .sp
}

@Preview(
    widthDp = 640,
    heightDp = 360,
    showBackground = true,
    backgroundColor = 0xFF383838,
)
@Composable
private fun ScoreboardScreenLandscapePreview() {
    VolleyballScoreboardTheme {
        ScoreboardScreen(
            uiState = ScoreboardUiState(
                homeScore = 25,
                guestScore = 99,
                homeSets = 2,
                guestSets = 1,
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

@Preview(
    widthDp = 360,
    heightDp = 640,
    showBackground = true,
    backgroundColor = 0xFF383838,
)
@Composable
private fun ScoreboardScreenPortraitPreview() {
    VolleyballScoreboardTheme {
        ScoreboardScreen(
            uiState = ScoreboardUiState(
                homeScore = 12,
                guestScore = 8,
                homeSets = 1,
                guestSets = 0,
                decrementModeEnabled = false,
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
