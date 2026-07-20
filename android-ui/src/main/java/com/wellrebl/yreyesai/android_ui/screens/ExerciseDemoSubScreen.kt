package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.PrimaryButton
import com.wellrebl.yreyesai.android_ui.components.SoftCard
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState

/**
 * Educational sub-screen showcasing exercise execution technique guidelines.
 */
@Composable
fun ExerciseDemoSubScreen(
    state: TrainingUiState.Active,
    onSkipDemo: () -> Unit,
    modifier: Modifier = Modifier
) {
    SoftCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Как выполнять",
                color = Color(0xFF1C1B1F),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = state.stepTitle,
                color = Color(0xFF007AFF),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            // Temporary video placeholder simulating upcoming custom vector skeletal assistant animation layer
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color(0xFFE7E6ED), RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = Color(0xFF007AFF))
                    Text(
                        text = "Демонстрация техники...\nПовторяйте движения за маркером",
                        color = Color(0xFF767680),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Text(
                text = state.stepInstruction,
                color = Color(0xFF767680),
                fontSize = 15.sp,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center
            )

            PrimaryButton(
                text = "Пропустить демо",
                onClick = onSkipDemo,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Exercise Demo Preview")
@Composable
fun ExerciseDemoSubScreenPreview() {
    val mockDemoState = TrainingUiState.Active(
        currentStepIndex = 1,
        totalSteps = 4,
        phase = com.wellrebl.yreyesai.android_ui.viewmodels.TrainingPhase.DEMO,
        stepTitle = "Горизонтальные свайпы",
        stepInstruction = "Плавно переводите взгляд от левой границы к правой. Держите голову неподвижно.",
        durationSeconds = 5,
        secondsLeft = 5,
        calibrationProgress = 1f,
        executionProgress = 0f,
        activeCue = com.wellrebl.yreyesai.android_ui.viewmodels.ExerciseCue.REST,
        hasFace = true,
        qualityPercent = 100,
        feedbackText = "Watch assistant loop instructions carefully",
        isPaused = false
    )

    ExerciseDemoSubScreen(
        state = mockDemoState,
        onSkipDemo = {}
    )
}
