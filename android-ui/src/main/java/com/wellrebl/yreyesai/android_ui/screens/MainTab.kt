package com.wellrebl.yreyesai.android_ui.screens

/**
 * Navigation tabs matching lower panel requirements.
 */
enum class MainTab(val title: String) {
    HOME("Главная"),
    WORKOUTS("Комплексы"),
    EXERCISES("Упражнения"), // Added the new separate exercises catalog tab
    PROGRESS("Прогресс"),
    SETTINGS("Настройки")
}