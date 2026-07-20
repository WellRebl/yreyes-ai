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
 * Temporary Domain Models for Eye States.
 * TODO: These models will be relocated to the pure :domain module during the upcoming data-driven refactoring phase.
 */
enum class EyeFeeling(
    val title: String,
    val englishTitle: String,
    val icon: String,
    val description: String
) {
    Normal(title = "Норма", englishTitle = "Fine", icon = "🙂", description = "Глаза в порядке, можно поддержать фокус и тонус."),
    Discomfort(title = "Дискомфорт", englishTitle = "Irritated", icon = "😣", description = "Есть сухость, раздражение или ощущение, что глазам некомфортно."),
    Strained(title = "Напряжение", englishTitle = "Strained", icon = "😵‍💫", description = "Глаза напряжены после работы, чтения или экрана."),
    Tired(title = "Усталость", englishTitle = "Tired", icon = "😴", description = "Глазам нужен более мягкий восстановительный режим.")
}

/**
 * Main Content Screen. Completely stateless, relying entirely on the decoupled ViewModel.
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
                                // Resolves the destination complex routing code via business rules
                                val targetComplexId = viewModel.onFeelingSelected(feeling.title)
                                // Routes the user directly to the first exercise screen of the selected complex
                                onOpenTraining(targetComplexId)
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
 * Static UI Layout Compiler Preview for Android Studio.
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
            // Diagnostic stub container capturing interactive tap payloads
        }
    )
}
