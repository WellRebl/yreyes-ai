package com.wellrebl.yreyesai.domain.model

/**
 * Domain entity representing a standalone eye exercise configuration within a dynamic workout pipeline.
 *
 * This structural container encapsulates the specific biomechanical gaze requirements targeted by the
 * real-time AI tracking systems alongside the explicit progress boundaries mandated for completion.
 *
 * @property id Strict unique identifier used for analytical tracking, state diffing, and resource lookups.
 * @property pattern The distinct physiological eye movement pattern validated by the background ML frameworks.
 * @property target The programmatic execution criteria defining when this specific exercise is considered completed.
 */
data class Exercise(
    val id: String,
    val pattern: EyeMovementPattern,
    val target: ExecutionTarget
) {
    init {
        require(id.isNotBlank()) { "Exercise identifier reference code cannot be blank or empty." }
    }
}
