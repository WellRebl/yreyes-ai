package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * State-machine manager governing the training steps loop.
 * Simulates exercise progression, timers, and background audio cue triggers.
 */
class EyeTrainingViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<TrainingUiState>(TrainingUiState.Idle)
    val uiState: StateFlow<TrainingUiState> = _uiState

    private val _audioCueEvent = MutableSharedFlow<ExerciseCue>(extraBufferCapacity = 1)
    val audioCueEvent: SharedFlow<ExerciseCue> = _audioCueEvent

    private var timerJob: Job? = null
    private var currentStepIdx = 0
    private var isPaused = false

    // Configuration toggle to bypass or display the virtual assistant guide
    private val isDemoEnabled = true

    // Temporary static mock workflow before database engine integration
    private val mockExercises = listOf(
        Pair("Разминка мышц", "Плавно переводи взгляд вслед за подсказками суфлера."),
        Pair("Мягкое восстановление", "Моргайте без напряжения для увлажнения роговицы.")
    )

    fun startComplex(complexId: String) {
        currentStepIdx = 0
        isPaused = false
        runPhase(TrainingPhase.CALIBRATION)
    }

    private fun runPhase(phase: TrainingPhase) {
        timerJob?.cancel()
        val exercise = mockExercises.getOrNull(currentStepIdx)

        if (exercise == null) {
            _uiState.value = TrainingUiState.Finished(
                totalQualityPercent = 94,
                totalSamplesCount = 350,
                stepReports = mockExercises.map {
                    StepReportUiModel(it.first, 96, 92, 95, 94)
                },
                samples = emptyList()
            )
            return
        }

        when (phase) {
            TrainingPhase.CALIBRATION -> {
                startCalibrationTimer(exercise.first, exercise.second)
            }
            TrainingPhase.DEMO -> {
                if (isDemoEnabled) {
                    startDemoTimer(exercise.first, exercise.second)
                } else {
                    runPhase(TrainingPhase.EXECUTION)
                }
            }
            TrainingPhase.EXECUTION -> {
                startExecutionTimer(exercise.first, exercise.second)
            }
        }
    }

    private fun startCalibrationTimer(title: String, instruction: String) {
        timerJob = viewModelScope.launch {
            _audioCueEvent.emit(ExerciseCue.LOOK_CENTER)
            var progress = 0f
            while (progress < 1f) {
                delay(100)
                progress += 0.05f
                _uiState.value = TrainingUiState.Active(
                    currentStepIndex = currentStepIdx,
                    totalSteps = mockExercises.size,
                    phase = TrainingPhase.CALIBRATION,
                    stepTitle = title,
                    stepInstruction = instruction,
                    durationSeconds = 3,
                    secondsLeft = 3,
                    calibrationProgress = progress,
                    executionProgress = 0f,
                    activeCue = ExerciseCue.LOOK_CENTER,
                    hasFace = true,
                    qualityPercent = 100,
                    feedbackText = "Keep your gaze stable in the center circle",
                    isPaused = false
                )
            }
            runPhase(TrainingPhase.DEMO)
        }
    }

    private fun startDemoTimer(title: String, instruction: String) {
        timerJob = viewModelScope.launch {
            _uiState.value = TrainingUiState.Active(
                currentStepIndex = currentStepIdx,
                totalSteps = mockExercises.size,
                phase = TrainingPhase.DEMO,
                stepTitle = title,
                stepInstruction = "Смотрите, как виртуальный помощник выполняет упражнение",
                durationSeconds = 4,
                secondsLeft = 4,
                calibrationProgress = 1f,
                executionProgress = 0f,
                activeCue = ExerciseCue.REST,
                hasFace = true,
                qualityPercent = 100,
                feedbackText = "Watch the execution technique demonstration",
                isPaused = false
            )
            delay(4000)
            runPhase(TrainingPhase.EXECUTION)
        }
    }

    private fun startExecutionTimer(title: String, instruction: String) {
        val totalDuration = 10
        var secondsLeft = totalDuration

        timerJob = viewModelScope.launch {
            while (secondsLeft > 0) {
                if (!isPaused) {
                    // Cyclic alteration simulation between dynamic directions
                    val activeCue = if (secondsLeft % 2 == 0) ExerciseCue.LOOK_LEFT else ExerciseCue.LOOK_RIGHT
                    _audioCueEvent.emit(activeCue)

                    _uiState.value = TrainingUiState.Active(
                        currentStepIndex = currentStepIdx,
                        totalSteps = mockExercises.size,
                        phase = TrainingPhase.EXECUTION,
                        stepTitle = title,
                        stepInstruction = instruction,
                        durationSeconds = totalDuration,
                        secondsLeft = secondsLeft,
                        calibrationProgress = 1f,
                        executionProgress = (totalDuration - secondsLeft).toFloat() / totalDuration,
                        activeCue = activeCue,
                        hasFace = true,
                        qualityPercent = 92,
                        feedbackText = "Follow the teleprompter voice prompts closely",
                        isPaused = false
                    )
                    delay(1000)
                    secondsLeft--
                } else {
                    delay(200)
                }
            }
            currentStepIdx++
            runPhase(TrainingPhase.CALIBRATION)
        }
    }

    fun toggleTraining() {
        isPaused = !isPaused
        val current = _uiState.value
        if (current is TrainingUiState.Active) {
            _uiState.value = current.copy(isPaused = isPaused)
        }
    }

    fun skipRelaxStep() {
        timerJob?.cancel()
        currentStepIdx++
        runPhase(TrainingPhase.CALIBRATION)
    }
}
