package com.wellrebl.yreyesai.application.session

import com.wellrebl.yreyesai.domain.metrics.EyeMetrics
import kotlinx.coroutines.flow.StateFlow

/**
 * State-retaining facade orchestrating the real-time execution lifecycle of an active eye gym session.
 *
 * Serves as the centralized command entry point for UI ViewModels to mutate session states,
 * handle external interruptions, and stream immutable structural updates.
 */
interface WorkoutSessionManager {

    /**
     * Exposes the read-only, real-time reactive state flow of the active eye gymnastics session.
     */
    val sessionState: StateFlow<WorkoutSessionState>

    /**
     * Initializes and prepares the state-machine for a specific pre-loaded workout.
     * Moves the engine from [WorkoutSessionState.Idle] to execution preparation.
     *
     * @param workoutId The unique identifier of the pre-compiled workout aggregate.
     * @return A [Result] confirming successful configuration binding.
     */
    suspend fun startSession(workoutId: String): Result<Unit>

    /**
     * Suspends the active exercise execution loop, pausing all timers and yielding frame tracking.
     * Transitions the engine into [WorkoutSessionState.Paused].
     */
    fun pauseSession()

    /**
     * Restores the execution loop from the exact point of interruption cached inside the snapshot.
     */
    fun resumeSession()

    /**
     * Restarts the currently active exercise from its absolute beginning (re-triggering calibration/demo).
     */
    fun restartCurrentExercise()

    /**
     * Forces the state-machine to abandon the current exercise and advance immediately to the next step.
     */
    fun skipCurrentExercise()

    /**
     * Injects real-time normalized eye metrics captured by background ML camera frameworks.
     *
     * @param metrics The frame-isolated physiological gaze and openness coordinates.
     */
    fun submitFrameMetrics(metrics: EyeMetrics)

    /**
     * Forcefully terminates the active session, destroying timers, releasing memory, and resetting to Idle.
     */
    fun terminateSession()
}
