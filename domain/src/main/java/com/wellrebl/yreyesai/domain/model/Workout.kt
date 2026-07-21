package com.wellrebl.yreyesai.domain.model

/**
 * Aggregate Root representing a complete gymnastics workout complex composed of sequential exercises.
 *
 * This configuration model remains entirely stateless and decoupled from local UI presentation details,
 * utilizing resource string keys to delegate localization handling to outer system adapters.
 *
 * @property id Unique domain identifier matching dynamic configuration files or database schemas.
 * @property nameKey Localization token key resolved by presentation layers for string rendering.
 * @property exercises Strictly ordered sequential pipeline of eye exercises required to complete the complex.
 */
data class Workout(
    val id: String,
    val nameKey: String,
    val exercises: List<Exercise>
) {
    init {
        require(id.isNotBlank()) { "Workout identifier reference code cannot be blank or empty." }
        require(nameKey.isNotBlank()) { "Workout localization resource string key cannot be blank or empty." }
        require(exercises.isNotEmpty()) { "Workout complex invariant violation: exercise pipeline cannot be empty." }
    }
}
