package com.wellrebl.yreyesai.application.usecase

import com.wellrebl.yreyesai.application.datasource.ExerciseDataSource
import com.wellrebl.yreyesai.application.datasource.WorkoutDataSource
import com.wellrebl.yreyesai.application.registry.ExerciseRegistry
import com.wellrebl.yreyesai.application.registry.WorkoutRegistry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Stateful system service responsible for coordinating the cold-start data compilation pipeline.
 *
 * Tracks global initialization states and exposes readiness signals to presentation view models.
 */
class InitializeAppOrchestrator(
    private val workoutDataSource: WorkoutDataSource,
    private val exerciseDataSource: ExerciseDataSource,
    private val workoutRegistry: WorkoutRegistry,
    private val exerciseRegistry: ExerciseRegistry
) {

    private val _isInitialized = MutableStateFlow(false)

    /**
     * Reactive read-only stream tracking whether all core layers and assets are fully loaded.
     */
    val isInitialized: StateFlow<Boolean> = _isInitialized.asStateFlow()

    /**
     * Executes the sequential loading and cross-referencing pipeline for both workouts and isolated exercises.
     *
     * @return A [Result] indicating absolute success or a critical initialization domain failure.
     */
    suspend fun initialize(): Result<Unit> = runCatching {
        // 1. Fetch and compile all atomized exercise definitions into memory
        val exercisesList = exerciseDataSource.getAllExercises().getOrThrow()
        val exercisesMap = exercisesList.associateBy { it.id }
        exerciseRegistry.updateRegistry(exercisesMap)

        // 2. Fetch and compile complete workout aggregates into memory
        val workoutsList = workoutDataSource.getAllWorkouts().getOrThrow()
        val workoutsMap = workoutsList.associateBy { it.id }
        workoutRegistry.updateRegistry(workoutsMap)

        // TODO: Future milestones will trigger MediaPipe setup and camera availability flags here

        // All core systems nominal — dispatch initialization success signal
        _isInitialized.value = true
    }
}
