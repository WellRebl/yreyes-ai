package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wellrebl.yreyesai.android_ui.components.FloatingBottomBar

/**
 * Structural layout view injector ensuring persistent alignment of the lower floating track panel.
 */
@Composable
fun ScreenWithBottomNav(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        content()

        FloatingBottomBar(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 20.dp)
        )
    }
}
