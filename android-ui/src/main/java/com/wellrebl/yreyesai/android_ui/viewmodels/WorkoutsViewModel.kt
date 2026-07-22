package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.lifecycle.ViewModel
import com.wellrebl.yreyesai.application.registry.WorkoutRegistry
import com.wellrebl.yreyesai.domain.model.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Isolated presentation context driving the dedicated workouts catalog screen.
 */
class WorkoutsViewModel(
    private val workoutRegistry: WorkoutRegistry
) : ViewModel() {

    /**
     * Dynamic reactive read-only stream tracking pre-compiled domain workout aggregates.
     * Uses a custom getter to ensure data is fetched from the registry strictly upon UI request.
     */
    val sessionsState: StateFlow<List<Workout>>
        get() = MutableStateFlow(workoutRegistry.getAllWorkouts()).asStateFlow()
}
