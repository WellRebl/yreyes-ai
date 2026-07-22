package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Navigation tabs matching lower panel requirements.
 */
enum class MainTab(val title: String, val icon: ImageVector) {
    HOME("Главная", Icons.Rounded.Home),
    WORKOUTS("Комплексы", Icons.Rounded.PlayArrow),
    EXERCISES("Упражнения", Icons.Rounded.PlayArrow), // Replace with specific exercise icon later if needed
    PROGRESS("Прогресс", Icons.Rounded.BarChart),
    //SETTINGS("Настройки")
}