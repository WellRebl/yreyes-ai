package com.wellrebl.yreyesai.android_ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wellrebl.yreyesai.android_ui.screens.EyeFeeling

// Temporary style placeholders - to be integrated with official DesignSystem later
val TextMain = Color(0xFF1C1B1F)
val TextMuted = Color(0xFF767680)

/**
 * Grid-aligned dashboard container displaying selectable eye state conditions.
 */
@Composable
fun EyeStateCard(
    onFeelingSelected: (EyeFeeling) -> Unit,
    modifier: Modifier = Modifier
) {
    SoftCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Самочувствие",
                color = TextMain,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                EyeFeelingChip(EyeFeeling.Normal, Modifier.weight(1f), onFeelingSelected)
                EyeFeelingChip(EyeFeeling.Discomfort, Modifier.weight(1f), onFeelingSelected)
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                EyeFeelingChip(EyeFeeling.Strained, Modifier.weight(1f), onFeelingSelected)
                EyeFeelingChip(EyeFeeling.Tired, Modifier.weight(1f), onFeelingSelected)
            }
        }
    }
}

/**
 * Clickable item grid cell mapping distinct ophthalmology feelings.
 */
@Composable
fun EyeFeelingChip(
    feeling: EyeFeeling,
    modifier: Modifier = Modifier,
    onFeelingSelected: (EyeFeeling) -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFFE7E6ED))
            .clickable { onFeelingSelected(feeling) }
            .padding(horizontal = 10.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(text = feeling.icon, fontSize = 27.sp)
        Text(
            text = feeling.title,
            color = TextMain,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/**
 * Horizontal analytics layout wrapper demonstrating historical performance statistics data.
 */
@Composable
fun QuickStatsRow(
    sessions: List<String>,
    modifier: Modifier = Modifier
) {
    // TODO: Implement actual streak counter and domain-driven localized days label later
    val streak = 0
    val lastScore = "—"
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        QuickStat("Серия", "$streak дней", "🔥", Modifier.weight(1f))
        QuickStat("Последняя оценка", lastScore, "🌿", Modifier.weight(1f))
    }
}

/**
 * Atomic stat card presenting unique target performance indicators metrics.
 */
@Composable
fun QuickStat(
    title: String,
    value: String,
    icon: String,
    modifier: Modifier = Modifier
) {
    SoftCard(modifier = modifier.height(118.dp)) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = icon, fontSize = 28.sp)
            Column {
                Text(
                    text = title,
                    color = TextMuted,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = value,
                    color = TextMain,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * Core decorative canvas sheet wrapper standardizing visual layout hierarchy.
 */
@Composable
fun SoftCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFFF2F1F6))
    ) {
        content()
    }
}
