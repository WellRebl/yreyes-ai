package com.wellrebl.yreyesai.android_ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.components.PrimaryButton
import com.wellrebl.yreyesai.android_ui.components.SecondaryButton
import com.wellrebl.yreyesai.android_ui.components.SoftCard
import com.wellrebl.yreyesai.android_ui.viewmodels.TrainingUiState

/**
 * Analytics dashboard screen showcasing aggregate eye gym metrics,
 * accurate score evaluation lists, and synchronized gaze path tracking replays.
 */
@Composable
fun WorkoutSummarySubScreen(
    state: TrainingUiState.Finished,
    onRepeat: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedReplayIdx by remember { mutableStateOf(0) }
    val safeIdx = selectedReplayIdx.coerceIn(0, state.stepReports.lastIndex.coerceAtLeast(0))
    val currentReport = state.stepReports.getOrNull(safeIdx)
    val filteredSamples = state.samples.filter { it.stepIndex == safeIdx }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text(
                text = "Тренировка завершена",
                color = Color(0xFF1C1B1F),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 30.sp
            )
        }

        item {
            Text(
                text = "Ознакомьтесь с оценкой точности каждого упражнения ниже. Оранжевая линия — эталон, синяя — движение ваших глаз.",
                color = Color(0xFF767680),
                fontSize = 15.sp,
                lineHeight = 21.sp
            )
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    AnalyticsMetricPill(title = "Общий итог", value = "${state.totalQualityPercent}%")
                }
                Box(modifier = Modifier.weight(1f)) {
                    AnalyticsMetricPill(title = "Записано точек", value = state.totalSamplesCount.toString())
                }
            }
        }

        item {
            Text(
                text = "Результаты по упражнениям",
                color = Color(0xFF1C1B1F),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Optimized stateless iteration bypassing dynamic calculations inside lazy layers
        itemsIndexed(state.stepReports) { index, report ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (safeIdx == index) Color(0xFFE2E1EC) else Color(0xFFE7E6ED))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = report.stepTitle,
                        color = Color(0xFF1C1B1F),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "точность ${report.accuracyPercent}% · плавность ${report.smoothnessPercent}% · трекинг ${report.trackingPercent}%",
                        color = Color(0xFF767680),
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = "${report.scorePercent}%",
                    color = Color(0xFF007AFF),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (currentReport != null) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Повтор: ${safeIdx + 1}. ${currentReport.stepTitle}",
                        color = Color(0xFF1C1B1F),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        SecondaryButton(
                            text = "Назад",
                            onClick = { selectedReplayIdx = (safeIdx - 1).coerceAtLeast(0) },
                            modifier = Modifier.weight(1f)
                        )
                        SecondaryButton(
                            text = "Далее",
                            onClick = { selectedReplayIdx = (safeIdx + 1).coerceAtMost(state.stepReports.lastIndex) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        item {
            if (filteredSamples.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .background(Color(0xFFE7E6ED), RoundedCornerShape(28.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Траектория для данного упражнения не записывалась",
                        color = Color(0xFF767680),
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                TrajectoryHardwareReplay(samples = filteredSamples, replayKey = safeIdx)
            }
        }

        item {
            PrimaryButton(
                text = "Повторить тренировку",
                onClick = onRepeat,
                modifier = Modifier.fillMaxWidth(),
                iconRight = Icons.Rounded.Replay
            )
        }
    }
}

@Composable
fun AnalyticsMetricPill(title: String, value: String) {
    SoftCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = title, color = Color(0xFF767680), fontSize = 13.sp)
            Text(text = value, color = Color(0xFF1C1B1F), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * Clean hardware synchronized trajectory animation loop processing data frames natively.
 */
@Composable
fun TrajectoryHardwareReplay(
    samples: List<com.wellrebl.yreyesai.android_ui.viewmodels.GazeSampleUiModel>,
    replayKey: Int
) {
    var tickCounter by remember(replayKey) { mutableStateOf(0) }

    // Industrial standard 2026 performance rendering loop leveraging display vsync rate frames
    LaunchedEffect(replayKey, samples.size) {
        if (samples.isEmpty()) return@LaunchedEffect
        while (true) {
            withFrameMillis {
                tickCounter = (tickCounter + 1) % samples.size
            }
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFFE7E6ED))
            .padding(12.dp)
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radiusX = size.width * 0.4f
        val radiusY = size.height * 0.38f

        fun mapToCanvasSpace(point: Offset): Offset = Offset(
            x = center.x + point.x.coerceIn(-1f, 1f) * radiusX,
            y = center.y + point.y.coerceIn(-1f, 1f) * radiusY
        )

        // Draw crosshair axes
        drawLine(Color(0xFF87C5EA), Offset(center.x - radiusX, center.y), Offset(center.x + radiusX, center.y), strokeWidth = 2f)
        drawLine(Color(0xFF87C5EA), Offset(center.x, center.y - radiusY), Offset(center.x, center.y + radiusY), strokeWidth = 2f)

        val activeSamples = samples.take(tickCounter + 1)
        for (i in 1 until activeSamples.size) {
            // Draw ideal reference trajectory vector
            drawLine(
                color = Color(0xFFE16C00).copy(alpha = 0.6f),
                start = mapToCanvasSpace(activeSamples[i - 1].target),
                end = mapToCanvasSpace(activeSamples[i].target),
                strokeWidth = 4f,
                cap = StrokeCap.Round
            )
            // Draw live calculated tracking gaze path
            drawLine(
                color = Color(0xFF007AFF).copy(alpha = 0.6f),
                start = mapToCanvasSpace(activeSamples[i - 1].gaze),
                end = mapToCanvasSpace(activeSamples[i].gaze),
                strokeWidth = 4f,
                cap = StrokeCap.Round
            )
        }

        activeSamples.lastOrNull()?.let { current ->
            drawCircle(Color(0xFFE16C00), radius = 10f, center = mapToCanvasSpace(current.target))
            drawCircle(Color(0xFF007AFF), radius = 12f, center = mapToCanvasSpace(current.gaze))
            drawCircle(Color.White, radius = 4f, center = mapToCanvasSpace(current.gaze))
        }
    }
}
