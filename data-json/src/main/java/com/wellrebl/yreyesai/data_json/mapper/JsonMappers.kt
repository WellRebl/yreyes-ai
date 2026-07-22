package com.wellrebl.yreyesai.data_json.mapper

import com.wellrebl.yreyesai.data_json.dto.ExerciseDto
import com.wellrebl.yreyesai.data_json.dto.PatternDto
import com.wellrebl.yreyesai.data_json.dto.TargetDto
import com.wellrebl.yreyesai.data_json.dto.WorkoutDto
import com.wellrebl.yreyesai.domain.model.ExecutionTarget
import com.wellrebl.yreyesai.domain.model.Exercise
import com.wellrebl.yreyesai.domain.model.EyeMovementPattern
import com.wellrebl.yreyesai.domain.model.Workout

/**
 * Transforms a polymorphic pattern data transfer object into its rigid domain entity.
 */
fun PatternDto.toDomain(): EyeMovementPattern {
    return when (this) {
        is PatternDto.HoldDto -> EyeMovementPattern.Hold(
            zone = this.zone,
            amplitudeThreshold = this.amplitudeThreshold
        )
        is PatternDto.CircularDto -> EyeMovementPattern.Circular(
            direction = this.direction,
            radiusThreshold = this.radiusThreshold
        )
        is PatternDto.DiagonalDto -> EyeMovementPattern.Diagonal(
            startPoint = this.startPoint,
            endPoint = this.endPoint,
            smoothnessThreshold = this.smoothnessThreshold
        )
        is PatternDto.BlinkDto -> EyeMovementPattern.Blink(
            requiredOpennessDelta = this.requiredOpennessDelta
        )
        is PatternDto.DynamicHoldSequenceDto -> EyeMovementPattern.DynamicHoldSequence(
            zones = this.zones,
            switchIntervalSeconds = this.switchIntervalSeconds,
            amplitudeThreshold = this.amplitudeThreshold
        )
        PatternDto.NoTrackingDto -> EyeMovementPattern.NoTracking
    }
}

/**
 * Transforms a polymorphic target boundary data transfer object into its rigid domain specification.
 */
fun TargetDto.toDomain(): ExecutionTarget = when (this) {
    is TargetDto.TimeBoundDto -> ExecutionTarget.TimeBound(
        seconds = this.seconds
    )
    is TargetDto.RepetitionBoundDto -> ExecutionTarget.RepetitionBound(
        count = this.count
    )
}

/**
 * Transforms an exercise data transfer object into a validated domain container.
 */
fun ExerciseDto.toDomain(): Exercise = Exercise(
    id = this.id,
    pattern = this.pattern.toDomain(),
    target = this.target.toDomain()
)

/**
 * Compiles a workout data transfer object into a full aggregate root by cross-referencing pre-loaded exercises.
 *
 * @param exercisesMap Pre-compiled pool of resolved domain exercises used for lookup tracking.
 * @throws IllegalArgumentException If the JSON references an exercise ID that is missing from the provided pool.
 */
fun WorkoutDto.toDomain(exercisesMap: Map<String, Exercise>): Workout {
    val compiledExercises = this.exerciseIds.map { exerciseId ->
        requireNotNull(exercisesMap[exerciseId]) {
            "Structural integrity violation: Exercise Reference '$exerciseId' inside Workout '${this.id}' is missing."
        }
    }

    return Workout(
        id = this.id,
        title = this.title,
        description = this.description,
        durationMinutes = this.durationMinutes,
        difficulty = this.difficulty,
        showOnHome = this.showOnHome,
        exercises = compiledExercises
    )
}
