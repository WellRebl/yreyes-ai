package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.SecondaryButton
import com.wellrebl.yreyesai.android_ui.components.SoftCard
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState

@Composable
fun AutoCalibrationSubScreen(
    state: TrainingUiState.Active,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    SoftCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Смотри в центр",
                color = Color(0xFF1C1B1F), // TextMain placeholder
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Не двигай головой. Сейчас мы быстро настроим твой нейтральный взгляд перед упражнением.",
                color = Color(0xFF767680), // TextMuted placeholder
                fontSize = 15.sp,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center
            )

            // Canvas visualization using animated progress state from ViewModel
            CenterCalibrationDot(progress = state.calibrationProgress)

            LinearProgressIndicator(
                progress = { state.calibrationProgress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp),
                color = Color(0xFF007AFF), // Blue placeholder
                trackColor = Color(0xFFFFCAA7)
            )

            Text(
                text = if (state.hasFace) "Лицо найдено · калибруем" else "Поставь лицо в кадр",
                color = Color(0xFFE16C00),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            SecondaryButton(
                text = "Назад к плану",
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun CenterCalibrationDot(progress: Float) {
    Canvas(modifier = Modifier.size(190.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * 0.23f
        drawCircle(color = Color(0xFF007AFF).copy(alpha = 0.15f), radius = size.minDimension * 0.42f, center = center)
        drawCircle(color = Color(0xFF007AFF).copy(alpha = 0.16f), radius = radius + 30f * progress.coerceIn(0f, 1f), center = center)
        drawCircle(color = Color(0xFF007AFF), radius = radius, center = center)
        drawCircle(color = Color.White, radius = radius * 0.42f, center = center)
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Calibration Layer Preview")
@Composable
fun AutoCalibrationSubScreenPreview() {
    val mockActiveState = com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState.Active(
        currentStepIndex = 0,
        totalSteps = 3,
        phase = com.wellrebl.yreyesai.android_ui.viewmodels.TrainingPhase.CALIBRATION,
        stepTitle = "Тестовое упражнение",
        stepInstruction = "Не двигай головой. Смотри в центр окружности.",
        durationSeconds = 3,
        secondsLeft = 3,
        calibrationProgress = 0.4f, // Simulating 40% calibration progress layout state
        executionProgress = 0f,
        activeCue = com.wellrebl.yreyesai.android_ui.viewmodels.ExerciseCue.LOOK_CENTER,
        hasFace = true,
        qualityPercent = 100,
        feedbackText = "Keep your eyes on the dot",
        isPaused = false
    )

    AutoCalibrationSubScreen(
        state = mockActiveState,
        onBack = {}
    )
}