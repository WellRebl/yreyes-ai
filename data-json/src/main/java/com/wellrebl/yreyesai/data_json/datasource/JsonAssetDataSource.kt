package com.wellrebl.yreyesai.data_json.datasource

import android.content.res.AssetManager
import com.wellrebl.yreyesai.application.datasource.ExerciseDataSource
import com.wellrebl.yreyesai.application.datasource.WorkoutDataSource
import com.wellrebl.yreyesai.data_json.dto.ManifestDto
import com.wellrebl.yreyesai.data_json.mapper.toDomain
import com.wellrebl.yreyesai.domain.model.Exercise
import com.wellrebl.yreyesai.domain.model.Workout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.InputStreamReader

/**
 * Android Infrastructure adapter executing file I/O operations over embedded JSON assets.
 * Implements both application ports to drive atomic lookups and batch pre-compilations.
 */
class JsonAssetDataSource(
    private val assetManager: AssetManager,
    private val json: Json,
    private val manifestFileName: String = "eye_gym_manifest.json"
) : ExerciseDataSource, WorkoutDataSource {

    // Lazy structural cache initialized on the first low-level parsing request
    private var cachedManifest: ManifestData? = null

    override suspend fun getExerciseById(id: String): Result<Exercise> = runCatching {
        val manifest = loadAndCompileManifest()
        requireNotNull(manifest.exercisesPool[id]) { "Exercise target reference '$id' not found in JSON." }
    }

    override suspend fun getExercisesByIds(ids: List<String>): Result<List<Exercise>> = runCatching {
        val manifest = loadAndCompileManifest()
        ids.map { id ->
            requireNotNull(manifest.exercisesPool[id]) { "Exercise batch target reference '$id' not found in JSON." }
        }
    }

    override suspend fun getAllExercises(): Result<List<Exercise>> = runCatching {
        val manifest = loadAndCompileManifest()
        manifest.exercisesPool.values.toList()
    }

    override suspend fun getWorkoutById(id: String): Result<Workout> = runCatching {
        val manifest = loadAndCompileManifest()
        requireNotNull(manifest.workoutsPool[id]) { "Workout root target reference '$id' not found in JSON." }
    }

    override suspend fun getAllWorkouts(): Result<List<Workout>> = runCatching {
        val manifest = loadAndCompileManifest()
        manifest.workoutsPool.values.toList()
    }

    /**
     * Performs thread-isolated low-level file stream processing and schema deserialization.
     */
    private suspend fun loadAndCompileManifest(): ManifestData = withContext(Dispatchers.IO) {
        cachedManifest?.let { return@withContext it }

        val inputStream = assetManager.open(manifestFileName)
        val rawJsonString = InputStreamReader(inputStream).use { it.readText() }

        val dto = json.decodeFromString<ManifestDto>(rawJsonString)

        // Step 1: Compile all atomized exercise definitions
        val exercisesMap = dto.exercises.associate { it.id to it.toDomain() }

        // Step 2: Assemble whole complex aggregates using cross-reference map lookups
        val workoutsMap = dto.workouts.associate { it.id to it.toDomain(exercisesMap) }

        ManifestData(exercisesPool = exercisesMap, workoutsPool = workoutsMap).also {
            cachedManifest = it
        }
    }

    /**
     * Internal container holding compiled domain components parsed from the core manifest file.
     */
    private data class ManifestData(
        val exercisesPool: Map<String, Exercise>,
        val workoutsPool: Map<String, Workout>
    )
}
