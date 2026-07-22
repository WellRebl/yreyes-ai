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
import com.wellrebl.yreyesai.android_ui.viewmodels.ExercisesViewModel
import com.wellrebl.yreyesai.domain.model.Exercise

/**
 * Stateful wrapper for the isolated exercises catalog screen.
 */
@Composable
fun ExercisesScreen(
    viewModel: ExercisesViewModel,
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val exercises by viewModel.exercisesState.collectAsState()

    ExercisesScreenContent(
        exercises = exercises,
        selectedTab = selectedTab,
        onTabSelected = onTabSelected,
        modifier = modifier
    )
}

/**
 * Stateless layout optimized for Preview compilations and isolated UI testing.
 */
@Composable
fun ExercisesScreenContent(
    exercises: List<Exercise>,
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenWithBottomNav(selectedTab = selectedTab, onTabSelected = onTabSelected) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Isolated Exercises (${exercises.size} Available)",
                    color = TextMain,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(exercises) { exercise ->
                        Column(
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = "ID: ${exercise.id}",
                                color = TextMain,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Pattern: ${exercise.pattern::class.simpleName} | Target: ${exercise.target::class.simpleName}",
                                color = TextMain,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Exercises Screen Preview")
@Composable
fun ExercisesScreenPreview() {
    ExercisesScreenContent(
        exercises = emptyList(),
        selectedTab = MainTab.WORKOUTS, // Using your core tab identifier reference
        onTabSelected = {}
    )
}
