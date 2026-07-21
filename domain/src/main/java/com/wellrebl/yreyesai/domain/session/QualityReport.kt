package com.wellrebl.yreyesai.domain.session

/**
 * Sealed contract representing the real-time AI computer vision evaluation verdict for a single tracking frame.
 *
 * This diagnostic payload serves as the primary evaluation pipeline token emitted by domain analysis
 * engines, instructing outer application state machines and UI layouts on immediate movement progress
 * boundaries or user posture deviations.
 */
sealed interface QualityReport {

    /**
     * Confirms that the user's eye telemetry completely satisfies the active movement pattern constraints.
     *
     * This verdict increments active timers or progress counters within the current tracking loop.
     */
    data object SuccessProgress : QualityReport

    /**
     * Indicates that the tracking pipeline is operational, but the user is currently preparing
     * or holding their gaze near boundary limits before an active transaction window registers.
     */
    data object Holding : QualityReport

    /**
     * Signals a critical mechanical trajectory violation where the user's gaze path deviates from the
     * ideal geometric formula defined by the active movement configuration.
     *
     * @property messageKey Translation resource key used by presentation layers to render behavioral correction hints.
     */
    data class TrajectoryError(val messageKey: String) : QualityReport {
        init {
            require(messageKey.isNotBlank()) { "Trajectory validation failure localization resource key cannot be blank." }
        }
    }

    /**
     * Signals a physical validation failure where one or both eyes are fully closed during an
     * exercise that explicitly demands active visual tracking.
     */
    data object EyesClosedError : QualityReport
}
