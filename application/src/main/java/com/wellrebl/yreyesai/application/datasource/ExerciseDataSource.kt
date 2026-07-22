package com.wellrebl.yreyesai.application.datasource

import com.wellrebl.yreyesai.domain.model.Exercise

/**
 * Outbound port interface providing read-only access to localized eye exercise configurations.
 *
 * Implemented by infrastructure adapters handling low-level file I/O and JSON deserialization.
 */
interface ExerciseDataSource {

    /**
     * Resolves a single eye exercise configuration by its unique identifier.
     *
     * @param id The strict analytical reference code of the targeted exercise.
     * @return A [Result] encapsulating the domain [Exercise] entity, or a failure if parsing or I/O fails.
     */
    suspend fun getExerciseById(id: String): Result<Exercise>

    /**
     * Resolves a collection of eye exercise configurations for the specified identifiers.
     *
     * @param ids The list of unique exercise reference codes required to build a workout pipeline.
     * @return A [Result] encapsulating the list of resolved [Exercise] entities.
     */
    suspend fun getExercisesByIds(ids: List<String>): Result<List<Exercise>>

    /**
     * Retrieves all standalone eye exercises configured within the system manifest.
     *
     * @return A [Result] encapsulating a list of all discovered domain [Exercise] entities.
     */
    suspend fun getAllExercises(): Result<List<Exercise>>

}
