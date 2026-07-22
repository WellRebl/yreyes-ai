package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.FloatingBottomBar
import com.wellrebl.yreyesai.android_ui.components.TextMain
import com.wellrebl.yreyesai.android_ui.viewmodels.ExercisesViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.HomeViewModel
import com.wellrebl.yreyesai.android_ui.viewmodels.WorkoutsViewModel

/**
 * Global persistent host container orchestrating the primary 4-tab workflow layouts.
 *
 * Configured with a standardized Material 3 TopAppBar matching the preferences layout height,
 * rendering contextual localized screen titles dynamically based on active tab state.
 *
 * @param homeViewModel State holder orchestrating user dashboard metrics and greetings.
 * @param workoutsViewModel Registry state bridge providing compiled eye workout sets.
 * @param exercisesViewModel Directory provider listing isolated ocular exercise items.
 * @param onOpenTraining External trigger signaling the host root to swap into AI capture modes.
 * @param onOpenSettings External navigation hook re-routing layout configurations to the preference panels.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTabsContainerScreen(
    homeViewModel: HomeViewModel,
    workoutsViewModel: WorkoutsViewModel,
    exercisesViewModel: ExercisesViewModel,
    onOpenTraining: (String) -> Unit,
    onOpenSettings: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(MainTab.HOME) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = selectedTab.title,
                        color = TextMain,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        // 48.dp matches the standard navigation icon touch target width to line up layout grids
                        modifier = Modifier.padding(start = 48.dp)
                    )
                },
                actions = {
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Open App Preferences",
                            tint = TextMain,
                            // Apply an explicit upward vertical offset to correct the optical alignment anomaly
                            modifier = Modifier.offset(y = (-2).dp)

                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .offset(y = (-8).dp)
        ) {
            when (selectedTab) {
                MainTab.HOME -> {
                    HomeScreen(
                        viewModel = homeViewModel,
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it },
                        onOpenTraining = onOpenTraining
                    )
                }
                MainTab.WORKOUTS -> {
                    WorkoutsScreen(
                        viewModel = workoutsViewModel,
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it }
                    )
                }
                MainTab.EXERCISES -> {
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
            }

            FloatingBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 16.dp, vertical = 20.dp)
            )
        }
    }
}
