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
import com.wellrebl.yreyesai.android_ui.screens.HomeScreen
import com.wellrebl.yreyesai.android_ui.screens.MainTab
import com.wellrebl.yreyesai.android_ui.screens.ProgressScreen
import com.wellrebl.yreyesai.android_ui.screens.SettingsScreen
import com.wellrebl.yreyesai.android_ui.screens.SplashScreen
import com.wellrebl.yreyesai.android_ui.screens.WorkoutsScreen
import com.wellrebl.yreyesai.android_ui.viewmodels.EyeTrainingViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.HomeViewModel

/**
 * The main entry point (Composition Root) for the YrEyes AI application (MediaPipe build flavor).
 * Responsible for bootstrapping the Jetpack Compose engine and linking the UI layers.
 */
class MainActivity : ComponentActivity() {

    /**
     * Top-level application routing states for screen-to-screen navigation orchestration.
     */
    enum class AppScreen {
        SPLASH,
        HOME,
        TRAINING
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val homeViewModel = HomeViewModel()
        val trainingViewModel = EyeTrainingViewModel()

        setContent {
            // Reactively observing the asynchronous backend initialization signal state
            val isReady by homeViewModel.isInitialized.collectAsState()

            // Explicitly typed state variables for safety
            var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.HOME) }
            var activeComplexId by remember { mutableStateOf<String>("") }

            // If the background synchronization tasks are still running, lock layout on Splash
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
                            onFinish = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }
                }
            }
        }
    }
}
