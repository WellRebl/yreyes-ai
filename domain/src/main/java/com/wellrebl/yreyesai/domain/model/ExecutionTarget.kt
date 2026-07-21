package com.wellrebl.yreyesai.domain.model

/**
 * Defines the completion criteria for a specific eye exercise during a workout session.
 *
 * This sealed interface enables data-driven polymorphism, allowing exercises to be bound
 * either by time duration constraints or explicit operational repetition counts parsed from configurations.
 */
sealed interface ExecutionTarget {

    /**
     * Represents a time-restricted exercise objective requiring state maintenance or continuous tracking.
     *
     * @property seconds The strict required execution window duration measured in seconds.
     */
    data class TimeBound(val seconds: Int) : ExecutionTarget {
        init {
            require(seconds > 0) { "Execution time duration must be strictly positive, but was: $seconds" }
        }
    }

    /**
     * Represents a repetition-restricted exercise objective requiring a specific count of valid cycles.
     *
     * @property count The target number of successfully completed movement cycles or discrete tracking events.
     */
    data class RepetitionBound(val count: Int) : ExecutionTarget {
        init {
            require(count > 0) { "Execution repetition count must be strictly positive, but was: $count" }
        }
    }
}
