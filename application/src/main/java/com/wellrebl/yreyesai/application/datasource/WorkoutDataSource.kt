package com.wellrebl.yreyesai.application.datasource

import com.wellrebl.yreyesai.domain.model.Workout

/**
 * Outbound port interface providing read-only access to localized workout aggregates.
 *
 * Facilitates the retrieval of complex training pipelines and metadata required for
 * session initialization and dashboard rendering.
 */
interface WorkoutDataSource {

    /**
     * Resolves a complete workout aggregate by its unique identifier.
     *
     * @param id The strict reference code of the targeted workout pipeline.
     * @return A [Result] encapsulating the domain [Workout], or a failure if compilation or I/O fails.
     */
    suspend fun getWorkoutById(id: String): Result<Workout>

    /**
     * Retrieves all available eye gymnastics workouts configured within the system.
     *
     * Primary data provider for landing dashboards, recommendation engines, and grid listings.
     *
     * @return A [Result] encapsulating a list of all discovered domain [Workout] aggregates.
     */
    suspend fun getAllWorkouts(): Result<List<Workout>>
}
