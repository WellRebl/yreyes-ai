package com.wellrebl.yreyesai.android_ui.viewmodels

/**
 * Presentation layer model mapping visual screen indicators to short voice prompts.
 * Localized variants will be injected through dynamic domain parameters in later stages.
 */
enum class ExerciseCue(val screenText: String, val audioPhrase: String) {
    LOOK_CENTER("Смотри прямо", "Центр"),
    BLINK("Моргай", "Моргай"),
    REST("Отдохни", "Отдохни"),
    SQUEEZE("Зажмурься", "Зажмурься"),
    OPEN_EYES("Открой глаза", "Открой глаза"),
    LOOK_UP("Вверх", "Вверх"),
    LOOK_DOWN("Вниз", "Вниз"),
    LOOK_LEFT("Влево", "Влево"),
    LOOK_RIGHT("Вправо", "Вправо"),
    CLOCKWISE("По часовой стрелке", "По часовой"),
    COUNTER_CLOCKWISE("Против часовой стрелки", "Против часовой"),
    LOOK_DISTANT("Вдаль", "Вдаль"),
    LOOK_DOT("На точку", "На точку"),
    LOOK_SPACE("Смотри в пространство", "В пространство"),
    DIAGONAL_LEFT_UP("Влево-вверх", "Влево вверх"),
    DIAGONAL_RIGHT_DOWN("Вправо-вниз", "Вправо вниз"),
    DIAGONAL_RIGHT_UP("Вправо-вверх", "Вправо вверх"),
    DIAGONAL_LEFT_DOWN("Влево-вниз", "Влево вниз")
}
