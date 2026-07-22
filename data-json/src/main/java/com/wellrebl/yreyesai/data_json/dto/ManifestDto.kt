package com.wellrebl.yreyesai.data_json.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Root data transfer object representing the entire compiled database manifest asset.
 * Enforces strict decoupling between external JSON structures and immutable domain models.
 */
@Serializable
data class ManifestDto(
    @SerialName("exercises")
    val exercises: List<ExerciseDto>,
    @SerialName("workouts")
    val workouts: List<WorkoutDto>
)

/**
 * Data transfer object representing a standalone exercise node configuration.
 */
@Serializable
data class ExerciseDto(
    @SerialName("id")
    val id: String,
    @SerialName("pattern")
    val pattern: PatternDto,
    @SerialName("target")
    val target: TargetDto
)

/**
 * Data transfer object representing a workout assembly mapping blueprint.
 */
@Serializable
data class WorkoutDto(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("duration_minutes") val durationMinutes: Int,
    @SerialName("difficulty") val difficulty: String,
    @SerialName("show_on_home") val showOnHome: Boolean,
    @SerialName("exerciseIds") val exerciseIds: List<String>
)