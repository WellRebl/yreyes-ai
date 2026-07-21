package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.EyeStateCard
import com.wellrebl.yreyesai.android_ui.components.QuickStatsRow
import com.wellrebl.yreyesai.android_ui.components.TextMain
import com.wellrebl.yreyesai.android_ui.components.TextMuted
import com.wellrebl.yreyesai.android_ui.viewmodels.HomeViewModel

/**
 * Presentation Model mapping user's current eye wellness state to dedicated workout configurations.
 *
 * TODO: This metadata layout configuration will be refactored into the dynamic asset pipeline
 * and localized via standard Android resource management systems in the next iteration.
 *
 * @property title The localized Russian string displayed on the card component.
 * @property englishTitle The fallback or diagnostic English localized identifier.
 * @property icon Visual emoji anchor representing the eye fatigue or wellness archetype.
 * @property description Explanatory text summarizing the anatomical focus of the associated workout.
 * @property workoutId Strict unique identifier matching the JSON-driven data domain specifications.
 */
enum class EyeFeeling(
    val workoutId: String,
    val title: String,
    val englishTitle: String,
    val icon: String,
    val description: String
) {
    Normal(
        workoutId = "workout_normal_maintenance",
        title = "Норма",
        englishTitle = "Fine",
        icon = "🙂",
        description = "Глаза в порядке, можно поддержать фокус и тонус."
    ),
    Discomfort(
        workoutId = "workout_discomfort_soothing",
        title = "Дискомфорт",
        englishTitle = "Irritated",
        icon = "😣",
        description = "Есть сухость, раздражение или ощущение, что глазам некомфортно."
    ),
    Strained(
        workoutId = "workout_tension_relaxation",
        title = "Напряжение",
        englishTitle = "Strained",
        icon = "😵‍💫",
        description = "Глаза напряжены после работы, чтения или экрана."
    ),
    Tired(
        workoutId = "workout_fatigue_recovery",
        title = "Усталость",
        englishTitle = "Tired",
        icon = "😴",
        description = "Глазам нужен более мягкий восстановительный режим."
    )
}

/**
 * Main Dashboards and Wellbeing Assessment Content Screen.
 *
 * Completely stateless layout utilizing unidirectional data flow mechanics, delegating business
 * evaluations to the architecture presentation layer and handling interactive navigation triggers.
 *
 * @param viewModel Presentation logic state holder providing runtime contextual properties.
 * @param selectedTab Core navigation state flag tracking the active platform container tab item.
 * @param onTabSelected Event handler callback emitted when the global host navigation requests state alterations.
 * @param onOpenTraining Event handler callback emitting the strict domain workout configuration key for active tracking execution.
 * @param modifier Explicit layout modifier passed to customize the core container presentation layer.
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    onOpenTraining: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Dynamic time-based greeting fetched from the presentation logic layer
    val greeting = viewModel.getGreetingForNow()

    // Encapsulating the theme and system background layer inside the UI module itself
    MaterialTheme {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            ScreenWithBottomNav(selectedTab = selectedTab, onTabSelected = onTabSelected) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 20.dp,
                        end = 20.dp,
                        top = 28.dp,
                        bottom = 120.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    item {
                        Column {
                            Text(text = greeting, color = TextMuted, fontSize = 17.sp)
                            Text(
                                text = "Как твои глаза\nсейчас?",
                                color = TextMain,
                                fontSize = 30.sp,
                                lineHeight = 33.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    item {
                        EyeStateCard(
                            onFeelingSelected = { feeling ->
                                // Direct routing via strict domain identifier without intermediate string evaluation loops
                                onOpenTraining(feeling.workoutId)
                            }
                        )
                    }
                    item {
                        // TODO: Connect the real local persistence database history from ViewModel stream later
                        QuickStatsRow(sessions = emptyList())
                    }
                }
            }
        }
    }
}

/**
 * Static UI Layout Compiler Preview Environment for Android Studio Canvas.
 */
@Preview(showBackground = true, name = "Home Screen Light Mode")
@Composable
fun HomeScreenPreview() {
    // Local remember-scoped viewmodel instantiation tailored specifically for the IDE preview tool
    val mockViewModel = remember { HomeViewModel() }
    HomeScreen(
        viewModel = mockViewModel,
        selectedTab = MainTab.HOME,
        onTabSelected = {},
        onOpenTraining = { trainingId ->
            // Diagnostic stub container capturing interactive tap payloads for trace verification
        }
    )
}
