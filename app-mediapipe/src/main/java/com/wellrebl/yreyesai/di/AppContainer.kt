package com.wellrebl.yreyesai.di

import android.content.Context
import com.wellrebl.yreyesai.application.datasource.ExerciseDataSource
import com.wellrebl.yreyesai.application.datasource.WorkoutDataSource
import com.wellrebl.yreyesai.application.registry.ExerciseRegistry
import com.wellrebl.yreyesai.application.registry.InMemoryExerciseRegistry
import com.wellrebl.yreyesai.application.registry.InMemoryWorkoutRegistry
import com.wellrebl.yreyesai.application.registry.WorkoutRegistry
import com.wellrebl.yreyesai.application.usecase.InitializeAppOrchestrator
import com.wellrebl.yreyesai.data_json.datasource.JsonAssetDataSource
import kotlinx.serialization.json.Json

/**
 * Manual Dependency Injection container managing singleton instances at the Application level.
 * Located strictly at the Composition Root (:app-mediapipe) to bind infrastructure to application ports.
 */
class AppContainer(private val context: Context) {

    /**
     * Shared high-performance JSON engine configured for data-driven domain parsing.
     */
    private val jsonConfiguration: Json by lazy {
        Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }
    }

    /**
     * Concrete infrastructure data source handling low-level file stream lookups over assets.
     * Injects the custom 'eye_gym_manifest.json' file name explicitly.
     */
    private val jsonAssetDataSource: JsonAssetDataSource by lazy {
        JsonAssetDataSource(
            assetManager = context.assets,
            json = jsonConfiguration,
            manifestFileName = "eye_gym_manifest.json"
        )
    }

    /**
     * Abstract read-only application port exposing workout configuration lookups.
     */
    val workoutDataSource: WorkoutDataSource get() = jsonAssetDataSource

    /**
     * Abstract read-only application port exposing atomized exercise configuration lookups.
     */
    val exerciseDataSource: ExerciseDataSource get() = jsonAssetDataSource

    /**
     * Thread-safe in-memory cache registry acting as the single source of truth for workouts.
     */
    val workoutRegistry: WorkoutRegistry by lazy {
        InMemoryWorkoutRegistry()
    }

    /**
     * Thread-safe in-memory cache registry acting as the single source of truth for isolated exercises.
     */
    val exerciseRegistry: ExerciseRegistry by lazy {
        InMemoryExerciseRegistry()
    }

    /**
     * System service responsible for executing cold-start parsing and cache compilation.
     */
    val initializeAppOrchestrator: InitializeAppOrchestrator by lazy {
        InitializeAppOrchestrator(
            workoutDataSource = workoutDataSource,
            exerciseDataSource = exerciseDataSource,
            workoutRegistry = workoutRegistry,
            exerciseRegistry = exerciseRegistry
        )
    }
}
