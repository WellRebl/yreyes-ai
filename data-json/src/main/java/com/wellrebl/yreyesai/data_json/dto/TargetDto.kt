package com.wellrebl.yreyesai.data_json.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Polymorphic data transfer object mapping to the domain's ExecutionTarget boundary.
 * Uses the default "type" property as the JSON class discriminator.
 */
@Serializable
sealed interface TargetDto {

    @Serializable
    @SerialName("TimeBound")
    data class TimeBoundDto(
        @SerialName("seconds") val seconds: Int
    ) : TargetDto

    @Serializable
    @SerialName("RepetitionBound")
    data class RepetitionBoundDto(
        @SerialName("count") val count: Int
    ) : TargetDto
}
