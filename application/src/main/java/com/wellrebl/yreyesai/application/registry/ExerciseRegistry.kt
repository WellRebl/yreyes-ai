package com.wellrebl.yreyesai.application.registry

import com.wellrebl.yreyesai.domain.model.Exercise

/**
 * Thread-safe in-memory cache registry acting as the single source of truth
 * for isolated domain [Exercise] configurations during the application lifetime.
 */
interface ExerciseRegistry {

    /**
     * Replaces the current cached exercises with the provided pre-compiled map.
     * Called strictly during the system initialization phase.
     *
     * @param exercises A map of exercise ID to its completely resolved [Exercise] entity.
     */
    fun updateRegistry(exercises: Map<String, Exercise>)

    /**
     * Retrieves a completely resolved exercise from memory by its identifier.
     *
     * @param id The unique reference code of the targeted exercise.
     * @return The domain [Exercise] entity, or null if the exercise is not registered.
     */
    fun getExerciseById(id: String): Exercise?

    /**
     * Exposes all pre-loaded isolated exercises available in the system.
     *
     * @return A list of all cached domain [Exercise] entities.
     */
    fun getAllExercises(): List<Exercise>
}
