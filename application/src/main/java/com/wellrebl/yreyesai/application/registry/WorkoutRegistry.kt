package com.wellrebl.yreyesai.application.registry

import com.wellrebl.yreyesai.domain.model.Workout

/**
 * Thread-safe in-memory cache registry acting as the single source of truth
 * for fully assembled domain [Workout] configurations during the application lifetime.
 */
interface WorkoutRegistry {

    /**
     * Replaces the current cached workouts with the provided pre-compiled map.
     * Called strictly during the system initialization phase.
     *
     * @param workouts A map of workout ID to its completely resolved [Workout] aggregate.
     */
    fun updateRegistry(workouts: Map<String, Workout>)

    /**
     * Retrieves a completely resolved workout aggregate from memory by its identifier.
     *
     * @param id The unique reference code of the targeted workout.
     * @return The domain [Workout] entity, or null if the workout is not registered.
     */
    fun getWorkoutById(id: String): Workout?

    /**
     * Exposes all pre-loaded workouts available in the system.
     *
     * @return A list of all cached domain [Workout] aggregates.
     */
    fun getAllWorkouts(): List<Workout>
}
