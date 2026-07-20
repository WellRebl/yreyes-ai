package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.compose.ui.geometry.Offset

/**
 * Sealed UI State architecture governing the entire layout lifecycle.
 * Isolates multi-step calculation heavy payloads away from the recomposition tree.
 */
sealed interface TrainingUiState {
    object Idle : TrainingUiState

    data class Active(
        val currentStepIndex: Int,
        val totalSteps: Int,
        val phase: TrainingPhase,
        val stepTitle: String,
        val stepInstruction: String,
        val durationSeconds: Int,
        val secondsLeft: Int,
        val calibrationProgress: Float,
        val executionProgress: Float,
        val activeCue: ExerciseCue, // Strongly typed state instead of raw unsafe string mapping
        val hasFace: Boolean,
        val qualityPercent: Int,
        val feedbackText: String,
        val isPaused: Boolean
    ) : TrainingUiState

    data class Finished(
        val totalQualityPercent: Int,
        val totalSamplesCount: Int,
        val stepReports: List<StepReportUiModel>,
        val samples: List<GazeSampleUiModel>
    ) : TrainingUiState
}

enum class TrainingPhase {
    CALIBRATION,
    DEMO,
    EXECUTION
}

data class StepReportUiModel(
    val stepTitle: String,
    val accuracyPercent: Int,
    val smoothnessPercent: Int,
    val trackingPercent: Int,
    val scorePercent: Int
)

data class GazeSampleUiModel(
    val stepIndex: Int,
    val target: Offset,
    val gaze: Offset
)
