package com.wellrebl.yreyesai.domain.model

/**
 * Aggregate Root representing a complete gymnastics workout complex composed of sequential exercises.
 *
 * This configuration model remains entirely stateless and contains text data,
 * duration, difficulty, and visibility flags parsed directly from the system manifest.
 *
 * @property id Unique domain identifier matching dynamic configuration files or database schemas.
 * @property title The clear display name of the workout complex (e.g., "Тонус").
 * @property description Detailed summary of the workout benefits and targets.
 * @property durationMinutes Estimated completion time for the entire complex in minutes.
 * @property difficulty Training intensity classification (e.g., "Легкий", "Средний", "Интенсивный").
 * @property showOnHome Flag controlling whether this workout is promoted on the Main/Home layout.
 * @property exercises Strictly ordered sequential pipeline of eye exercises required to complete the complex.
 */
data class Workout(
    val id: String,
    val title: String,
    val description: String,
    val durationMinutes: Int,
    val difficulty: String,
    val showOnHome: Boolean,
    val exercises: List<Exercise>
) {
    init {
        require(id.isNotBlank()) { "Workout identifier reference code cannot be blank or empty." }
        require(title.isNotBlank()) { "Workout title cannot be blank or empty." }
        require(description.isNotBlank()) { "Workout description cannot be blank or empty." }
        require(durationMinutes > 0) { "Workout duration must be greater than zero minutes." }
        require(difficulty.isNotBlank()) { "Workout difficulty specification cannot be blank or empty." }
        require(exercises.isNotEmpty()) { "Workout complex invariant violation: exercise pipeline cannot be empty." }
    }
}
