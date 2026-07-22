package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.lifecycle.ViewModel
import com.wellrebl.yreyesai.application.registry.ExerciseRegistry
import com.wellrebl.yreyesai.domain.model.Exercise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Isolated presentation context driving the dedicated independent exercises catalog.
 */
class ExercisesViewModel(
    private val exerciseRegistry: ExerciseRegistry
) : ViewModel() {

    /**
     * Dynamic reactive read-only stream tracking all independently configurable domain eye exercises.
     * Uses a custom getter to ensure data is fetched from the registry strictly upon UI request.
     */
    val exercisesState: StateFlow<List<Exercise>>
        get() = MutableStateFlow(exerciseRegistry.getAllExercises()).asStateFlow()
}
