package com.wellrebl.yreyesai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.wellrebl.yreyesai.android_ui.screens.ExercisesScreen
import com.wellrebl.yreyesai.android_ui.screens.EyeTrainingContainerScreen
import com.wellrebl.yreyesai.android_ui.screens.HomeScreen
import com.wellrebl.yreyesai.android_ui.screens.MainTab
import com.wellrebl.yreyesai.android_ui.screens.ProgressScreen
import com.wellrebl.yreyesai.android_ui.screens.SettingsScreen
import com.wellrebl.yreyesai.android_ui.screens.SplashScreen
import com.wellrebl.yreyesai.android_ui.screens.WorkoutsScreen
import com.wellrebl.yreyesai.android_ui.viewmodels.AppViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.EyeTrainingViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.HomeViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.WorkoutsViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.ExercisesViewModel

/**
 * The main entry point (Composition Root) for the YrEyes AI application (MediaPipe build flavor).
 * Responsible for bootstrapping the Jetpack Compose engine and linking the UI layers.
 */
class MainActivity : ComponentActivity() {

    /**
     * Top-level application routing states for screen-to-screen navigation orchestration.
     */
    enum class AppScreen { SPLASH, HOME, TRAINING }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Extract the thread-safe global container from the application context
        val appContainer = (application as YrEyesApplication).appContainer

        // Step 2: Inject dedicated business-layer components into respective production ViewModels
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
            var activeComplexId by remember { mutableStateOf<String>("") }

            // If the application initialization workflow is still active, lock layout on Splash Screen
            if (!isReady) {
                SplashScreen()
            } else {
                // Main operational application navigation graph router
                when (currentScreen) {
                    AppScreen.SPLASH -> { /* Bypassed after successful initialization */ }
                    AppScreen.HOME -> {
                        var selectedTab by remember { mutableStateOf<MainTab>(MainTab.HOME) }
                        when (selectedTab) {
                            MainTab.HOME -> {
                                HomeScreen(
                                    viewModel = homeViewModel,
                                    selectedTab = selectedTab,
                                    onTabSelected = { selectedTab = it },
                                    onOpenTraining = { complexId ->
                                        activeComplexId = complexId
                                        currentScreen = AppScreen.TRAINING
                                    }
                                )
                            }
                            MainTab.WORKOUTS -> {
                                WorkoutsScreen(
                                    viewModel = workoutsViewModel,
                                    selectedTab = selectedTab,
                                    onTabSelected = { selectedTab = it }
                                )
                            }
                            MainTab.EXERCISES -> { // Wire up the newly created exercises catalog screen here!
                                ExercisesScreen(
                                    viewModel = exercisesViewModel,
                                    selectedTab = selectedTab,
                                    onTabSelected = { selectedTab = it }
                                )
                            }
                            MainTab.PROGRESS -> {
                                ProgressScreen(
                                    selectedTab = selectedTab,
                                    onTabSelected = { selectedTab = it }
                                )
                            }
                            MainTab.SETTINGS -> {
                                SettingsScreen(
                                    selectedTab = selectedTab,
                                    onTabSelected = { selectedTab = it }
                                )
                            }
                        }
                    }
                    AppScreen.TRAINING -> {
                        EyeTrainingContainerScreen(
                            complexId = activeComplexId,
                            viewModel = trainingViewModel,
                            onFinish = { currentScreen = AppScreen.HOME }
                        )
                    }
                }
            }
        }
    }
}
