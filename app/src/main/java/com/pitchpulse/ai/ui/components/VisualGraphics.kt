package com.pitchpulse.ai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pitchpulse.ai.ui.theme.OutlineSubtle
import com.pitchpulse.ai.ui.theme.PulseBlue
import com.pitchpulse.ai.ui.theme.PulseBlueBorder
import com.pitchpulse.ai.ui.theme.PulseBlueSoft
import com.pitchpulse.ai.ui.theme.PulsePurple
import com.pitchpulse.ai.ui.theme.PulsePurpleBorder
import com.pitchpulse.ai.ui.theme.PulsePurpleSoft
import com.pitchpulse.ai.ui.theme.SuccessAccent
import com.pitchpulse.ai.ui.theme.SuccessContainer
import com.pitchpulse.ai.ui.theme.SuccessText
import com.pitchpulse.ai.ui.theme.SurfaceCard
import com.pitchpulse.ai.ui.theme.SurfaceTint
import com.pitchpulse.ai.ui.theme.SurfaceVariantSoft
import com.pitchpulse.ai.ui.theme.TextPrimary
import com.pitchpulse.ai.ui.theme.TextSecondary
import com.pitchpulse.ai.ui.theme.WarningAccent
import com.pitchpulse.ai.ui.theme.WarningContainer
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class RadarAxisScore(
    val label: String,
    val score: Float,
)

/**
 * 3-step visual workflow strip for the Home screen:
 * Pitch -> AI Pulse -> Mom Test.
 */
@Composable
fun ValidationPipelineGraphic(
    modifier: Modifier = Modifier,
) {
    Surface(
        color = SurfaceCard,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, OutlineSubtle, RoundedCornerShape(18.dp)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .padding(horizontal = 42.dp),
            ) {
                val y = size.height / 2f
                val dashEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                drawLine(
                    brush = Brush.horizontalGradient(listOf(PulseBlue, PulsePurple, SuccessAccent)),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = dashEffect,
                )
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                PipelineNode(
                    icon = Icons.Rounded.EditNote,
                    label = "1. Pitch",
                    caption = "1-3 sentences",
                    containerColor = PulseBlueSoft,
                    accentColor = PulseBlue,
                    modifier = Modifier.weight(1f),
                )
                PipelineNode(
                    icon = Icons.Rounded.AutoAwesome,
                    label = "2. AI Pulse",
                    caption = "Signals & risks",
                    containerColor = PulsePurpleSoft,
                    accentColor = PulsePurple,
                    modifier = Modifier.weight(1f),
                )
                PipelineNode(
                    icon = Icons.Rounded.Forum,
                    label = "3. Mom Test",
                    caption = "5 interview Qs",
                    containerColor = SuccessContainer,
                    accentColor = SuccessAccent,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun PipelineNode(
    icon: ImageVector,
    label: String,
    caption: String,
    containerColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(containerColor)
                .border(1.5.dp, accentColor.copy(alpha = 0.35f), CircleShape),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            maxLines = 1,
        )
        Text(
            text = caption,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * 5-axis spider/radar chart visualizing idea validation dimensions.
 */
@Composable
fun IdeaRadarChart(
    axes: List<RadarAxisScore>,
    modifier: Modifier = Modifier,
) {
    if (axes.size < 3) return

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth(),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp),
        ) {
            Canvas(modifier = Modifier.size(156.dp)) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val radius = size.minDimension / 2f - 8.dp.toPx()
                val count = axes.size
                val startAngle = -PI / 2.0

                // Draw 3 concentric polygon rings
                listOf(0.35f, 0.68f, 1.0f).forEach { ringScale ->
                    val ringPath = Path()
                    for (i in 0 until count) {
                        val angle = startAngle + (2.0 * PI * i / count)
                        val pt = Offset(
                            x = center.x + (radius * ringScale * cos(angle)).toFloat(),
                            y = center.y + (radius * ringScale * sin(angle)).toFloat(),
                        )
                        if (i == 0) ringPath.moveTo(pt.x, pt.y) else ringPath.lineTo(pt.x, pt.y)
                    }
                    ringPath.close()
                    drawPath(
                        path = ringPath,
                        color = OutlineSubtle,
                        style = Stroke(width = 1.2.dp.toPx()),
                    )
                }

                // Draw radial spokes
                for (i in 0 until count) {
                    val angle = startAngle + (2.0 * PI * i / count)
                    val endPt = Offset(
                        x = center.x + (radius * cos(angle)).toFloat(),
                        y = center.y + (radius * sin(angle)).toFloat(),
                    )
                    drawLine(
                        color = OutlineSubtle,
                        start = center,
                        end = endPt,
                        strokeWidth = 1.dp.toPx(),
                    )
                }

                // Build data polygon
                val dataPoints = axes.mapIndexed { i, axis ->
                    val angle = startAngle + (2.0 * PI * i / count)
                    val clamped = axis.score.coerceIn(0.15f, 1.0f)
                    Offset(
                        x = center.x + (radius * clamped * cos(angle)).toFloat(),
                        y = center.y + (radius * clamped * sin(angle)).toFloat(),
                    )
                }

                val dataPath = Path().apply {
                    dataPoints.forEachIndexed { index, pt ->
                        if (index == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
                    }
                    close()
                }

                drawPath(
                    path = dataPath,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            PulseBlue.copy(alpha = 0.24f),
                            PulsePurple.copy(alpha = 0.24f),
                        ),
                    ),
                )
                drawPath(
                    path = dataPath,
                    brush = Brush.linearGradient(listOf(PulseBlue, PulsePurple)),
                    style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round),
                )

                // Vertex dots
                dataPoints.forEach { pt ->
                    drawCircle(
                        color = Color.White,
                        radius = 5.dp.toPx(),
                        center = pt,
                    )
                    drawCircle(
                        color = PulsePurple,
                        radius = 3.5.dp.toPx(),
                        center = pt,
                    )
                }
            }

            // Axis labels positioned cleanly around the radar
            RadarAxisLabel(
                axis = axes[0],
                modifier = Modifier.align(Alignment.TopCenter),
            )
            RadarAxisLabel(
                axis = axes[1],
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 4.dp, bottom = 36.dp),
            )
            RadarAxisLabel(
                axis = axes[2],
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 18.dp, bottom = 4.dp),
            )
            RadarAxisLabel(
                axis = axes[3],
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 18.dp, bottom = 4.dp),
            )
            if (axes.size > 4) {
                RadarAxisLabel(
                    axis = axes[4],
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 4.dp, bottom = 36.dp),
                )
            }
        }
    }
}

@Composable
private fun RadarAxisLabel(
    axis: RadarAxisScore,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = SurfaceVariantSoft,
        shape = RoundedCornerShape(999.dp),
        modifier = modifier,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        ) {
            Text(
                text = axis.label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontSize = 10.sp,
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${(axis.score * 100).toInt()}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = PulseBlue,
                fontSize = 10.sp,
            )
        }
    }
}

/**
 * 2x2 Quadrant Matrix contrasting Your Wedge vs Existing Alternatives.
 */
@Composable
fun MarketPositioningMatrix(
    modifier: Modifier = Modifier,
) {
    Surface(
        color = SurfaceTint,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, OutlineSubtle, RoundedCornerShape(16.dp)),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "Positioning Hypothesis",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    LegendDot(color = PulseBlue, label = "Your Wedge")
                    LegendDot(color = PulsePurple, label = "Alternatives")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(144.dp),
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                ) {
                    val midX = size.width / 2f
                    val midY = size.height / 2f

                    // Highlight top-right target quadrant ("AI + Focused")
                    drawRoundRect(
                        color = PulseBlueSoft,
                        topLeft = Offset(midX + 2.dp.toPx(), 0f),
                        size = Size(midX - 2.dp.toPx(), midY - 2.dp.toPx()),
                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                    )

                    // Crosshair axes
                    drawLine(
                        color = OutlineSubtle,
                        start = Offset(0f, midY),
                        end = Offset(size.width, midY),
                        strokeWidth = 1.5.dp.toPx(),
                    )
                    drawLine(
                        color = OutlineSubtle,
                        start = Offset(midX, 0f),
                        end = Offset(midX, size.height),
                        strokeWidth = 1.5.dp.toPx(),
                    )

                    val altPt = Offset(size.width * 0.25f, size.height * 0.70f)
                    val wedgePt = Offset(size.width * 0.78f, size.height * 0.24f)

                    // Dashed opportunity vector from Alternatives -> Your Wedge
                    drawLine(
                        brush = Brush.linearGradient(listOf(PulsePurple, PulseBlue)),
                        start = altPt,
                        end = wedgePt,
                        strokeWidth = 2.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f),
                    )

                    // Alternatives dot
                    drawCircle(
                        color = PulsePurple.copy(alpha = 0.18f),
                        radius = 12.dp.toPx(),
                        center = altPt,
                    )
                    drawCircle(
                        color = PulsePurple,
                        radius = 6.dp.toPx(),
                        center = altPt,
                    )

                    // Your Wedge glowing dot
                    drawCircle(
                        color = PulseBlue.copy(alpha = 0.18f),
                        radius = 15.dp.toPx(),
                        center = wedgePt,
                    )
                    drawCircle(
                        color = PulseBlue,
                        radius = 7.dp.toPx(),
                        center = wedgePt,
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 2.5.dp.toPx(),
                        center = wedgePt,
                    )
                }

                // Quadrant axis captions
                Text(
                    text = "Focused Wedge",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = TextSecondary,
                    modifier = Modifier.align(Alignment.TopCenter),
                )
                Text(
                    text = "Broad / Generic",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = TextSecondary,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
                Text(
                    text = "Manual",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = TextSecondary,
                    modifier = Modifier.align(Alignment.CenterStart),
                )
                Text(
                    text = "AI-First",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PulseBlue,
                    modifier = Modifier.align(Alignment.CenterEnd),
                )
            }
        }
    }
}

@Composable
private fun LegendDot(
    color: Color,
    label: String,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
        )
    }
}

/**
 * Semicircular risk exposure dial with colored severity zones and needle.
 */
@Composable
fun RiskExposureGauge(
    levelLabel: String,
    severityFraction: Float = 0.76f,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        Box(
            contentAlignment = Alignment.BottomCenter,
            modifier = Modifier
                .width(120.dp)
                .height(68.dp),
        ) {
            Canvas(modifier = Modifier.size(110.dp, 62.dp)) {
                val stroke = 10.dp.toPx()
                val arcSize = Size(size.width - stroke, (size.width - stroke))
                val topLeft = Offset(stroke / 2f, stroke / 2f)

                val zones = listOf(
                    180f to SuccessAccent,
                    225f to PulseBlue,
                    270f to Color(0xFFF59E0B),
                    315f to WarningAccent,
                )
                zones.forEach { (start, color) ->
                    drawArc(
                        color = color.copy(alpha = 0.28f),
                        startAngle = start,
                        sweepAngle = 41f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = stroke, cap = StrokeCap.Round),
                    )
                }

                // Active needle
                val needleAngleRad = PI + (PI * severityFraction.coerceIn(0.05f, 0.95f))
                val pivot = Offset(size.width / 2f, size.width / 2f)
                val needleLen = (size.width / 2f) - stroke * 1.1f
                val tip = Offset(
                    x = pivot.x + (needleLen * cos(needleAngleRad)).toFloat(),
                    y = pivot.y + (needleLen * sin(needleAngleRad)).toFloat(),
                )
                drawLine(
                    color = WarningAccent,
                    start = pivot,
                    end = tip,
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round,
                )
                drawCircle(
                    color = WarningAccent,
                    radius = 5.dp.toPx(),
                    center = pivot,
                )
            }
            Text(
                text = levelLabel,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = WarningAccent,
            )
        }
    }
}

/**
 * Visual flow connector between Problem and Solution cards.
 */
@Composable
fun ProblemSolutionFlowConnector(
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(42.dp),
    ) {
        Canvas(
            modifier = Modifier
                .width(2.dp)
                .height(42.dp),
        ) {
            drawLine(
                brush = Brush.verticalGradient(listOf(WarningAccent, PulsePurple)),
                start = Offset(size.width / 2f, 0f),
                end = Offset(size.width / 2f, size.height),
                strokeWidth = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f), 0f),
            )
        }
        Surface(
            color = SurfaceCard,
            shape = RoundedCornerShape(999.dp),
            modifier = Modifier.border(1.dp, PulsePurpleBorder, RoundedCornerShape(999.dp)),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Insights,
                    contentDescription = null,
                    tint = PulsePurple,
                    modifier = Modifier.size(14.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "AI Wedge",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = PulsePurple,
                )
            }
        }
    }
}

/**
 * 3-step visual progress header for ApprovalScreen.
 */
@Composable
fun ApprovalStepperHeader(
    readyCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = SurfaceCard,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, OutlineSubtle, RoundedCornerShape(18.dp)),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                StepBadge(
                    number = "1",
                    label = "Report",
                    completed = true,
                    active = false,
                )
                StepConnector(active = true, modifier = Modifier.weight(1f))
                StepBadge(
                    number = "2",
                    label = "Refine Qs",
                    completed = false,
                    active = true,
                )
                StepConnector(active = false, modifier = Modifier.weight(1f))
                StepBadge(
                    number = "3",
                    label = "Approve",
                    completed = false,
                    active = false,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(PulseBlueSoft)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
            ) {
                Text(
                    text = "Discovery Checklist Readiness",
                    style = MaterialTheme.typography.labelMedium,
                    color = PulseBlue,
                )
                Text(
                    text = "$readyCount / $totalCount ready",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = PulseBlue,
                )
            }
        }
    }
}

@Composable
private fun StepBadge(
    number: String,
    label: String,
    completed: Boolean,
    active: Boolean,
) {
    val bg = when {
        completed -> SuccessContainer
        active -> PulseBlueSoft
        else -> SurfaceVariantSoft
    }
    val fg = when {
        completed -> SuccessText
        active -> PulseBlue
        else -> TextSecondary
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(bg)
                .border(1.dp, fg.copy(alpha = 0.35f), CircleShape),
        ) {
            if (completed) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(16.dp),
                )
            } else {
                Text(
                    text = number,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = fg,
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = if (active || completed) FontWeight.SemiBold else FontWeight.Normal,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun StepConnector(
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .padding(horizontal = 6.dp)
            .padding(bottom = 16.dp)
            .height(2.dp)
            .clip(CircleShape)
            .background(if (active) SuccessAccent else OutlineSubtle),
    )
}
