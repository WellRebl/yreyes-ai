package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.IconButton
import com.wellrebl.yreyesai.android_ui.components.SoftCard
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState

/**
 * Focus-isolated execution sub-screen applying deep background blur layers
 * to secure user concentration away from reading layout texts into vocal tracking.
 */
@Composable
fun ExerciseExecutionSubScreen(
    state: TrainingUiState.Active,
    onTogglePause: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        // Blurred Layer: Contains raw eye-straining statistics text and visual markers
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
                .blur(20.dp), // Heavy layout protective blur anchor applied here
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = state.stepTitle,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1C1B1F)
            )

            Box(
                modifier = Modifier
                    .size(160.dp)
                    .background(Color(0xFF007AFF).copy(alpha = 0.1f), RoundedCornerShape(80.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.activeCue.screenText,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF007AFF),
                    textAlign = TextAlign.Center
                )
            }

            LinearProgressIndicator(
                progress = { state.executionProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = Color(0xFF007AFF),
                trackColor = Color(0xFFE7E6ED)
            )

            Text(
                text = "${state.secondsLeft} секунд осталось",
                fontSize = 16.sp,
                color = Color(0xFF767680)
            )
        }

        // Foreground Control Layer: Crystal clear, touch-optimized high contrast interactive track buttons
        SoftCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp, horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Media control action: Play/Pause toggler
                IconButton(
                    icon = if (state.isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                    onClick = onTogglePause,
                    modifier = Modifier.size(56.dp)
                )

                // Media control action: Skip current step
                IconButton(
                    icon = Icons.Rounded.SkipNext,
                    onClick = onSkip,
                    modifier = Modifier.size(56.dp)
                )
            }
        }
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Execution Protection Blur Preview")
@Composable
fun ExerciseExecutionSubScreenPreview() {
    val mockExecutionState = TrainingUiState.Active(
        currentStepIndex = 0,
        totalSteps = 2,
        phase = com.wellrebl.yreyesai.android_ui.viewmodels.TrainingPhase.EXECUTION,
        stepTitle = "Круговые движения",
        stepInstruction = "Вращайте глазами по часовой стрелке вслед за командами суфлера.",
        durationSeconds = 10,
        secondsLeft = 7,
        calibrationProgress = 1f,
        executionProgress = 0.3f,
        activeCue = com.wellrebl.yreyesai.android_ui.viewmodels.ExerciseCue.CLOCKWISE,
        hasFace = true,
        qualityPercent = 95,
        feedbackText = "Keep focusing via automated blur safety cover protection",
        isPaused = false
    )

    ExerciseExecutionSubScreen(
        state = mockExecutionState,
        onTogglePause = {},
        onSkip = {}
    )
}
