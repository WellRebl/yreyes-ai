package com.wellrebl.yreyesai.application.registry

import com.wellrebl.yreyesai.domain.model.Exercise
import java.util.concurrent.ConcurrentHashMap

/**
 * Production-ready thread-safe in-memory cache tracking pre-compiled isolated exercises.
 * Eliminates layout-jank during independent exercise selection lookups.
 */
class InMemoryExerciseRegistry : ExerciseRegistry {

    private val cachedExercises = ConcurrentHashMap<String, Exercise>()

    override fun updateRegistry(exercises: Map<String, Exercise>) {
        cachedExercises.clear()
        cachedExercises.putAll(exercises)
    }

    override fun getExerciseById(id: String): Exercise? {
        return cachedExercises[id]
    }

    override fun getAllExercises(): List<Exercise> {
        return cachedExercises.values.toList()
    }
}
