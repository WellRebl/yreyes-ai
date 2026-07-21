package com.wellrebl.yreyesai.domain.metrics

/**
 * Immutable value object representing normalized telemetry data extracted from a single facial tracking frame.
 *
 * This aggregate structural payload completely decouples the pure domain execution space from raw engine-specific
 * coordinate grids or individual mesh point arrays delivered by background ML frameworks.
 *
 * @property gazeX Normalized horizontal gaze point vector offset scaled from -1.0 (extreme left) to 1.0 (extreme right).
 * @property gazeY Normalized vertical gaze point vector offset scaled from -1.0 (extreme bottom) to 1.0 (extreme top).
 * @property leftEyeOpenness Spatial opening coefficient for the left eye, scaled from 0.0 (completely shut) to 1.0 (fully expressive).
 * @property rightEyeOpenness Spatial opening coefficient for the right eye, scaled from 0.0 (completely shut) to 1.0 (fully expressive).
 */
data class EyeMetrics(
    val gazeX: Float,
    val gazeY: Float,
    val leftEyeOpenness: Float,
    val rightEyeOpenness: Float
) {
    init {
        require(gazeX in -1.0f..1.0f) {
            "Horizontal gaze vector out of bounds [-1.0, 1.0]: $gazeX"
        }
        require(gazeY in -1.0f..1.0f) {
            "Vertical gaze vector out of bounds [-1.0, 1.0]: $gazeY"
        }
        require(leftEyeOpenness in 0.0f..1.0f) {
            "Left eye openness index out of bounds [0.0, 1.0]: $leftEyeOpenness"
        }
        require(rightEyeOpenness in 0.0f..1.0f) {
            "Right eye openness index out of bounds [0.0, 1.0]: $rightEyeOpenness"
        }
    }
}
