package com.wellrebl.yreyesai.domain.model

/**
 * Supported coordinate axes for directional gaze vector verification.
 */
enum class Axis { HORIZONTAL, VERTICAL }

/**
 * Angular orbital directions for continuous tracking verification routines.
 */
enum class RotationDirection { CLOCKWISE, COUNTER_CLOCKWISE }

/**
 * Geometric bounding quadrants utilized during complex diagonal traversal analysis.
 */
enum class DiagonalPoint { TOP_LEFT, BOTTOM_RIGHT, TOP_RIGHT, BOTTOM_LEFT }

/**
 * Strict static coordinate sectors mapping discrete target focus regions.
 */
enum class GazeZone { CENTER, LEFT, RIGHT, UP, DOWN, DISTANT }

/**
 * Specifies the physiological eye movement archetype and its mathematical constraints for AI validation.
 */
sealed interface EyeMovementPattern {

    data class Hold(val zone: GazeZone, val amplitudeThreshold: Float) : EyeMovementPattern {
        init {
            require(amplitudeThreshold in 0.0f..1.0f) { "Amplitude threshold must fall inside [0.0, 1.0], but was: $amplitudeThreshold" }
        }
    }

    data class Circular(val direction: RotationDirection, val radiusThreshold: Float) : EyeMovementPattern {
        init {
            require(radiusThreshold in 0.0f..1.0f) { "Radius threshold must fall inside [0.0, 1.0], but was: $radiusThreshold" }
        }
    }

    data class Diagonal(
        val startPoint: DiagonalPoint,
        val endPoint: DiagonalPoint,
        val smoothnessThreshold: Float
    ) : EyeMovementPattern {
        init {
            require(startPoint != endPoint) { "Diagonal pathway boundaries cannot share identical coordinates." }
            require(smoothnessThreshold in 0.0f..1.0f) { "Smoothness threshold must fall inside [0.0, 1.0], but was: $smoothnessThreshold" }
        }
    }

    data class Blink(val requiredOpennessDelta: Float) : EyeMovementPattern {
        init {
            require(requiredOpennessDelta in 0.0f..1.0f) { "Openness delta threshold must fall inside [0.0, 1.0], but was: $requiredOpennessDelta" }
        }
    }

    /**
     * Требует последовательного перевода и удержания взгляда по заданной цепочке зон.
     */
    data class DynamicHoldSequence(
        val zones: List<GazeZone>,
        val switchIntervalSeconds: Int,
        val amplitudeThreshold: Float
    ) : EyeMovementPattern {
        init {
            require(zones.isNotEmpty()) { "The zone sequence cannot be empty." }
            require(switchIntervalSeconds > 0) { "Switch interval must be greater than zero." }
            require(amplitudeThreshold in 0.0f..1.0f) { "Amplitude threshold must fall inside [0.0, 1.0], but was: $amplitudeThreshold" }
        }
    }

    data object NoTracking : EyeMovementPattern
}
