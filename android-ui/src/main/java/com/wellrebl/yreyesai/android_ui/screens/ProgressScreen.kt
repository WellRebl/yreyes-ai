package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.TextMain

/**
 * Analytics and performance history screen visualizing AI gaze tracking telemetry graphs.
 */
@Composable
fun ProgressScreen(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenWithBottomNav(selectedTab = selectedTab, onTabSelected = onTabSelected) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Progress Screen (Analytics)",
                color = TextMain,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Static UI Layout Compiler Preview for Android Studio.
 */
@Preview(showBackground = true, name = "Progress Screen Preview")
@Composable
fun ProgressScreenPreview() {
    ProgressScreen(selectedTab = MainTab.PROGRESS, onTabSelected = {})
}
