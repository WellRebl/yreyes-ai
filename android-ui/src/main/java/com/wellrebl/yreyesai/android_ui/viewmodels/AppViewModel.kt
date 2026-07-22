package com.wellrebl.yreyesai.android_ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wellrebl.yreyesai.application.usecase.InitializeAppOrchestrator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * Global application-scoped lifecycle boundary coordinator.
 * Listens directly to the application layer orchestrator readiness streams.
 */
class AppViewModel(
    initializeAppOrchestrator: InitializeAppOrchestrator
) : ViewModel() {

    /**
     * Exposes the system readiness signal piped straight from the core initialization orchestrator.
     */
    val isInitialized: StateFlow<Boolean> = initializeAppOrchestrator.isInitialized
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )
}
