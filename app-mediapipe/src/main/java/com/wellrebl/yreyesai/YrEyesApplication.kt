package com.wellrebl.yreyesai

import android.app.Application
import com.wellrebl.yreyesai.di.AppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Root Application class serving as the global process execution context.
 * Manages the top-level manual DI container instantiation and schedules cold-start workflows.
 */
class YrEyesApplication : Application() {

    /**
     * Singleton instance of the manual DI container accessible across the application process.
     */
    lateinit var appContainer: AppContainer
        private set

    // Application-scoped asynchronous boundary safe for background compilation routines
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()

        // Step 1: Initialize the single composition root container
        appContainer = AppContainer(applicationContext)

        // Step 2: Fire and forget the asynchronous dynamic asset preload pipeline
        applicationScope.launch {
            appContainer.initializeAppOrchestrator.initialize()
                .onSuccess {
                    // Cache warmed up successfully, system is fully responsive
                }
                .onFailure { exception ->
                    // System structural validation failure (e.g., corrupted JSON asset syntax)
                    exception.printStackTrace()
                }
        }
    }
}
