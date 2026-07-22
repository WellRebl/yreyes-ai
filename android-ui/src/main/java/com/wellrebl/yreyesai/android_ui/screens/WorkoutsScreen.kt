package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.TextMain
import com.wellrebl.yreyesai.android_ui.viewmodels.WorkoutsViewModel
import com.wellrebl.yreyesai.domain.model.Workout

/**
 * Stateful wrapper for the workouts catalog screen to inject architecture components.
 */
@Composable
fun WorkoutsScreen(
    viewModel: WorkoutsViewModel,
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val workouts by viewModel.sessionsState.collectAsState()

    WorkoutsScreenContent(
        workouts = workouts,
        selectedTab = selectedTab,
        onTabSelected = onTabSelected,
        modifier = modifier
    )
}

/**
 * Stateless presentation layout driven by raw domain aggregates, enabling native Preview compiler support.
 */
@Composable
fun WorkoutsScreenContent(
    workouts: List<Workout>,
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    // Leave ScreenWithBottomNav untouched without illegal modifier parameters
    ScreenWithBottomNav(selectedTab = selectedTab, onTabSelected = onTabSelected) {
        // Chain the external modifier explicitly with standard sizing layout rules
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Workouts Screen (Catalog)",
                    color = TextMain,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // LazyColumn will now properly render and display because constraints are transparent
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(workouts) { workout ->
                        Text(
                            text = "Workout: ${workout.id} (${workout.exercises.size} exercises)",
                            color = TextMain,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Workouts Screen Preview")
@Composable
fun WorkoutsScreenPreview() {
    // Supplying empty mock list to the stateless content to support layout rendering
    WorkoutsScreenContent(
        workouts = emptyList(),
        selectedTab = MainTab.WORKOUTS,
        onTabSelected = {}
    )
}
