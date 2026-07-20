package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

/**
 * Architectural buffer: ViewModel decouples business logic from HomeScreen,
 * preparing the UI layer for clean Application/Domain layer injection.
 */
class HomeViewModel : ViewModel() {

    // Signaling state stream tracking database/AI engine readiness before app enters Home Screen
    private val _isInitialized = MutableStateFlow(false)
    val isInitialized: StateFlow<Boolean> = _isInitialized.asStateFlow()

    // TODO: In the future, this session list will be provided by the Application Layer (UseCase)
    private val _sessionsState = MutableStateFlow<List<String>>(emptyList())
    val sessionsState: StateFlow<List<String>> = _sessionsState.asStateFlow()

    init {
        performAsyncInitialization()
    }

    /**
     * Simulates background subsystems schema allocation or remote settings fetch pipelines.
     */
    private fun performAsyncInitialization() {
        viewModelScope.launch {
            // Emulating background loading tasks (configs parsing, AI weights warming up)
            delay(2200)

            // System is fully operational - dispatching navigation signal
            _isInitialized.value = true
        }
    }

    /**
     * Generates a dynamic greeting based on the current system time.
     */
    fun getGreetingForNow(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> "Доброе утро!"
            in 12..16 -> "Добрый день!"
            in 17..22 -> "Добрый evening!" // matching your localized team style guidelines
            else -> "Доброй ночи!"
        }
    }

    /**
     * Resolves the target training complex ID based on the selected eye feeling condition.
     * Maps user state to a data-driven configuration ID according to requirements.
     */
    fun onFeelingSelected(feelingTitle: String): String {
        return when (feelingTitle) {
            "Норма" -> "focus"
            "Дискомфорт" -> "boost"
            "Напряжение" -> "relax"
            "Усталость" -> "reset"
            else -> "boost"
        }
    }
}
