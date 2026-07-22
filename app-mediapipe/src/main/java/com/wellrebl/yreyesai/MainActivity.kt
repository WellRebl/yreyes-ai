package com.wellrebl.yreyesai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.wellrebl.yreyesai.android_ui.screens.EyeTrainingContainerScreen
import com.wellrebl.yreyesai.android_ui.screens.MainTabsContainerScreen
import com.wellrebl.yreyesai.android_ui.screens.SettingsScreen
import com.wellrebl.yreyesai.android_ui.screens.SplashScreen
import com.wellrebl.yreyesai.android_ui.viewmodels.AppViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.ExercisesViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.EyeTrainingViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.HomeViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.WorkoutsViewModel

/**
 * The main entry point (Composition Root) for the YrEyes AI application (MediaPipe build flavor).
 * Responsible for bootstrapping the Jetpack Compose engine and linking the UI layers.
 */
class MainActivity : ComponentActivity() {

    /**
     * Top-level application routing states for screen-to-screen navigation orchestration.
     */
    enum class AppScreen { SPLASH, HOME, TRAINING, SETTINGS }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Extract the thread-safe global container from the application context
        val appContainer = (application as YrEyesApplication).appContainer

        // Inject dedicated business-layer components into respective production ViewModels
        val appViewModel = AppViewModel(initializeAppOrchestrator = appContainer.initializeAppOrchestrator)
        val homeViewModel = HomeViewModel()
        val workoutsViewModel = WorkoutsViewModel(workoutRegistry = appContainer.workoutRegistry)
        val exercisesViewModel = ExercisesViewModel(exerciseRegistry = appContainer.exerciseRegistry)
        val trainingViewModel = EyeTrainingViewModel()

        setContent {
            // Reactively observing the system readiness signal driven straight by the Application Orchestrator
            val isReady by appViewModel.isInitialized.collectAsState()

            // Explicitly typed state variables for safety
            var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.HOME) }
            var activeComplexId by remember { mutableStateOf("") }

            // If the application initialization workflow is still active, lock layout on Splash Screen
            if (!isReady) {
                SplashScreen()
            } else {
                // Main operational application navigation graph router
                when (currentScreen) {
                    AppScreen.SPLASH -> {
                        /* Bypassed after successful initialization */
                    }
                    AppScreen.HOME -> {
                        // MainActivity only knows about the global high-level container
                        MainTabsContainerScreen(
                            homeViewModel = homeViewModel,
                            workoutsViewModel = workoutsViewModel,
                            exercisesViewModel = exercisesViewModel,
                            onOpenTraining = { complexId ->
                                activeComplexId = complexId
                                currentScreen = AppScreen.TRAINING
                            },
                            onOpenSettings = {
                                // Route to the top-level global settings destination
                                currentScreen = AppScreen.SETTINGS
                            }
                        )
                    }
                    AppScreen.TRAINING -> {
                        EyeTrainingContainerScreen(
                            complexId = activeComplexId,
                            viewModel = trainingViewModel,
                            onFinish = { currentScreen = AppScreen.HOME }
                        )
                    }
                    AppScreen.SETTINGS -> {
                        // Clean top-level routing for app preferences management
                        SettingsScreen(
                            onBack = { currentScreen = AppScreen.HOME }
                        )
                    }
                }
            }
        }
    }
}
