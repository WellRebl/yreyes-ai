package com.wellrebl.yreyesai.data_json.dto

import com.wellrebl.yreyesai.domain.model.Axis
import com.wellrebl.yreyesai.domain.model.DiagonalPoint
import com.wellrebl.yreyesai.domain.model.GazeZone
import com.wellrebl.yreyesai.domain.model.RotationDirection
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Polymorphic data transfer object mapping to the domain's EyeMovementPattern.
 * Enforces dynamic JSON integration across backend-driven analytical layouts.
 */
@Serializable
sealed interface PatternDto {

    @Serializable
    @SerialName("Hold")
    data class HoldDto(
        @SerialName("zone") val zone: GazeZone,
        @SerialName("amplitudeThreshold") val amplitudeThreshold: Float
    ) : PatternDto

    @Serializable
    @SerialName("Circular")
    data class CircularDto(
        @SerialName("direction") val direction: RotationDirection,
        @SerialName("radiusThreshold") val radiusThreshold: Float
    ) : PatternDto

    @Serializable
    @SerialName("Diagonal")
    data class DiagonalDto(
        @SerialName("startPoint") val startPoint: DiagonalPoint,
        @SerialName("endPoint") val endPoint: DiagonalPoint,
        @SerialName("smoothnessThreshold") val smoothnessThreshold: Float
    ) : PatternDto

    @Serializable
    @SerialName("Blink")
    data class BlinkDto(
        @SerialName("requiredOpennessDelta") val requiredOpennessDelta: Float
    ) : PatternDto

    @Serializable
    @SerialName("DynamicHoldSequence")
    data class DynamicHoldSequenceDto(
        @SerialName("zones") val zones: List<GazeZone>,
        @SerialName("switchIntervalSeconds") val switchIntervalSeconds: Int,
        @SerialName("amplitudeThreshold") val amplitudeThreshold: Float
    ) : PatternDto

    @Serializable
    @SerialName("NoTracking")
    data object NoTrackingDto : PatternDto
}
