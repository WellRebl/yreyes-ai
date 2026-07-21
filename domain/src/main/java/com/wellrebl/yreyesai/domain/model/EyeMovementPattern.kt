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
 *
 * This contract drives dynamic JSON ingestion, enabling polymorphic configuration mapping
 * across analytical eye-tracking frameworks without strict hardware layout knowledge.
 */
sealed interface EyeMovementPattern {

    /**
     * Mandates continuous gaze maintenance within an explicitly declared geometric coordinate segment.
     *
     * @property zone The targeted discrete focus quadrant.
     * @property amplitudeThreshold Target boundary sensitivity index scaled from 0.0f to 1.0f.
     */
    data class Hold(val zone: GazeZone, val amplitudeThreshold: Float) : EyeMovementPattern {
        init {
            require(amplitudeThreshold in 0.0f..1.0f) {
                "Amplitude threshold must fall inside [0.0, 1.0], but was: $amplitudeThreshold"
            }
        }
    }

    /**
     * Validates continuous structural orbital tracking paths using sequentially verified sector checkpoints.
     *
     * @property direction Target mechanical rotatory pathway vector.
     * @property radiusThreshold Minimum required circular radius intensity boundary scaled from 0.0f to 1.0f.
     */
    data class Circular(val direction: RotationDirection, val radiusThreshold: Float) : EyeMovementPattern {
        init {
            require(radiusThreshold in 0.0f..1.0f) {
                "Radius threshold must fall inside [0.0, 1.0], but was: $radiusThreshold"
            }
        }
    }

    /**
     * Enforces linear trajectory verification between polar opposite corner boundaries.
     *
     * @property startPoint Geometric initialization focal sector.
     * @property endPoint Geometric termination target sector.
     * @property smoothnessThreshold Linear path error tolerance checking vector variance index from 0.0f to 1.0f.
     */
    data class Diagonal(
        val startPoint: DiagonalPoint,
        val endPoint: DiagonalPoint,
        val smoothnessThreshold: Float
    ) : EyeMovementPattern {
        init {
            require(startPoint != endPoint) { "Diagonal pathway boundaries cannot share identical coordinates." }
            require(smoothnessThreshold in 0.0f..1.0f) {
                "Smoothness threshold must fall inside [0.0, 1.0], but was: $smoothnessThreshold"
            }
        }
    }

    /**
     * Tracks discrete eyelid velocity and distance alteration dynamics.
     *
     * @property requiredOpennessDelta Minimum required EAR differential confirming validation from 0.0f to 1.0f.
     */
    data class Blink(val requiredOpennessDelta: Float) : EyeMovementPattern {
        init {
            require(requiredOpennessDelta in 0.0f..1.0f) {
                "Openness delta threshold must fall inside [0.0, 1.0], but was: $requiredOpennessDelta"
            }
        }
    }

    /**
     * Suspends machine learning video analysis pipelines during recreational intermissions.
     */
    data object NoTracking : EyeMovementPattern
}
