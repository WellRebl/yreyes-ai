package com.wellrebl.yreyesai.application.session

import com.wellrebl.yreyesai.domain.model.Exercise
import com.wellrebl.yreyesai.domain.model.Workout
import com.wellrebl.yreyesai.domain.session.QualityReport

/**
 * Discriminated sealed hierarchy representing the explicit runtime states
 * of the core eye gymnastics execution engine.
 */
sealed interface WorkoutSessionState {

    /**
     * Engine is resting. Ready to accept a specific workout to begin preparation.
     *
     * @property targetWorkout The selected workout aggregate injected for the upcoming session.
     */
    data class Idle(val targetWorkout: Workout?) : WorkoutSessionState

    /**
     * Active workout progression loop driving the multi-phase exercise pipeline.
     *
     * @property currentExercise The domain exercise configuration currently being processed.
     * @property currentStepIndex Zero-based index of the exercise within the workout pipeline.
     * @property totalSteps Total number of exercises configured for this workout.
     * @property phase The exact operational micro-phase the user is currently interacting with.
     */
    data class ActiveExercise(
        val currentExercise: Exercise,
        val currentStepIndex: Int,
        val totalSteps: Int,
        val phase: ExercisePhase
    ) : WorkoutSessionState {
        init {
            require(currentStepIndex in 0..<totalSteps) { "Step index out of structural bounds." }
        }
    }

    /**
     * Suspended runtime state context snapshot. Timers yield and camera frame ingestion pauses.
     *
     * @property snapshot The exact [ActiveExercise] state cached at the moment of suspension.
     */
    data class Paused(val snapshot: ActiveExercise) : WorkoutSessionState

    /**
     * Terminal state indicating successful completion of the entire workout pipeline.
     *
     * @property workoutId Reference code of the finished workout to support immediate replay.
     * @property performanceSummary Analytic mapping containing structural quality markers for each executed exercise.
     */
    data class Completed(
        val workoutId: String,
        val performanceSummary: Map<String, ExerciseAnalytics>
    ) : WorkoutSessionState
}

/**
 * Internal micro-phases encapsulating the strict lifecycle of a single eye exercise.
 */
sealed interface ExercisePhase {

    /**
     * Initial camera alignment phase ensuring the user's eyes are locked in the tracking vector.
     */
    data object Calibration : ExercisePhase

    /**
     * Demonstration phase where an animated avatar/character visualizes the targeted movement path.
     * This phase is dynamic and can be skipped or omitted entirely based on configuration.
     */
    data object Demonstration : ExercisePhase

    /**
     * Concrete user execution loop. Background ML engine actively validates real-time gaze vectors.
     *
     * @property progressValue Current boundary progress metrics (seconds remaining or repetition counts completed).
     * @property latestReport The immediate evaluation verdict calculated by the background tracking subsystems.
     */
    data class Tracking(
        val progressValue: Int,
        val latestReport: QualityReport
    ) : ExercisePhase {
        init {
            require(progressValue >= 0) { "Progress metrics boundaries cannot decay below zero." }
        }
    }
}

/**
 * Immutable value object holding analytical metrics compiled upon exercise completion.
 *
 * @property exerciseId The target exercise code.
 * @property executionAccuracy Structural percentage [0..100] representing overall track precision adherence.
 */
data class ExerciseAnalytics(
    val exerciseId: String,
    val executionAccuracy: Int
) {
    init {
        require(executionAccuracy in 0..100) { "Accuracy percentage must stay bounded between 0 and 100." }
    }
}
