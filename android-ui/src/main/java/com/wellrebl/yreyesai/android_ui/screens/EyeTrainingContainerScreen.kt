package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp
import com.wellrebl.yreyesai.android_ui.viewmodels.EyeTrainingViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingPhase
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState

/**
 * Main Controller screen. Orchestrates structural sub-screens transitions
 * and manages layout protection effects during active user workflow cycles.
 */
@Composable
fun EyeTrainingContainerScreen(
    complexId: String,
    viewModel: EyeTrainingViewModel,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(complexId) {
        viewModel.startComplex(complexId)
    }

    val state by viewModel.uiState.collectAsState()

    Crossfade(targetState = state, label = "TrainingScreenTransitions") { currentState ->
        when (currentState) {
            is TrainingUiState.Idle -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is TrainingUiState.Active -> {
                when (currentState.phase) {
                    TrainingPhase.CALIBRATION -> {
                        AutoCalibrationSubScreen(
                            state = currentState,
                            onBack = onFinish
                        )
                    }
                    TrainingPhase.DEMO -> {
                        ExerciseDemoSubScreen(
                            state = currentState,
                            onSkipDemo = { viewModel.skipRelaxStep() } // Redirects control pipeline track to skip layout step
                        )
                    }
                    TrainingPhase.EXECUTION -> {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Text(
                                text = "Active Workout Step: ${currentState.activeCue.screenText}",
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .blur(16.dp)
                            )
                        }
                    }
                }
            }
            is TrainingUiState.Finished -> {
                WorkoutSummarySubScreen(
                    state = currentState,
                    onRepeat = { viewModel.startComplex(complexId) }
                )
            }
        }
    }
}
