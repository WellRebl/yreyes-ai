package com.wellrebl.yreyesai.application.registry

import com.wellrebl.yreyesai.domain.model.Workout
import java.util.concurrent.ConcurrentHashMap

/**
 * Production-ready thread-safe in-memory cache tracking pre-compiled workouts.
 * Utilizes atomic concurrent primitives to eliminate layout-jank during UI render lookups.
 */
class InMemoryWorkoutRegistry : WorkoutRegistry {

    // Thread-safe map safeguarding aggregates across disparate coroutine dispatchers
    private val cachedWorkouts = ConcurrentHashMap<String, Workout>()

    override fun updateRegistry(workouts: Map<String, Workout>) {
        cachedWorkouts.clear()
        cachedWorkouts.putAll(workouts)
    }

    override fun getWorkoutById(id: String): Workout? {
        return cachedWorkouts[id]
    }

    override fun getAllWorkouts(): List<Workout> {
        return cachedWorkouts.values.toList()
    }
}
