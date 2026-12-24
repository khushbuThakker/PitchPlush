package com.pitchpulse.ai.ui.screens.analysis

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PersonSearch
import androidx.compose.material.icons.rounded.QueryStats
import androidx.compose.material.icons.rounded.ReportProblem
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.PitchStatus
import com.pitchpulse.ai.ui.components.CardHeaderRow
import com.pitchpulse.ai.ui.components.ClarityCircularGauge
import com.pitchpulse.ai.ui.components.GradientPrimaryButton
import com.pitchpulse.ai.ui.components.IdeaRadarChart
import com.pitchpulse.ai.ui.components.MarketPositioningMatrix
import com.pitchpulse.ai.ui.components.MetricMiniTile
import com.pitchpulse.ai.ui.components.PitchSectionCard
import com.pitchpulse.ai.ui.components.ProblemSolutionFlowConnector
import com.pitchpulse.ai.ui.components.RadarAxisScore
import com.pitchpulse.ai.ui.components.RiskExposureGauge
import com.pitchpulse.ai.ui.components.SegmentedSeverityBar
import com.pitchpulse.ai.ui.components.StatusPill
import com.pitchpulse.ai.ui.theme.OutlineSubtle
import com.pitchpulse.ai.ui.theme.PulseBlue
import com.pitchpulse.ai.ui.theme.PulseBlueBorder
import com.pitchpulse.ai.ui.theme.PulseBlueSoft
import com.pitchpulse.ai.ui.theme.PulsePurple
import com.pitchpulse.ai.ui.theme.PulsePurpleBorder
import com.pitchpulse.ai.ui.theme.PulsePurpleSoft
import com.pitchpulse.ai.ui.theme.SuccessContainer
import com.pitchpulse.ai.ui.theme.SuccessText
import com.pitchpulse.ai.ui.theme.SurfaceCanvas
import com.pitchpulse.ai.ui.theme.SurfaceCard
import com.pitchpulse.ai.ui.theme.SurfaceTint
import com.pitchpulse.ai.ui.theme.SurfaceVariantSoft
import com.pitchpulse.ai.ui.theme.TextPrimary
import com.pitchpulse.ai.ui.theme.TextSecondary
import com.pitchpulse.ai.ui.theme.WarningAccent
import com.pitchpulse.ai.ui.theme.WarningBorder
import com.pitchpulse.ai.ui.theme.WarningContainer
import com.pitchpulse.ai.ui.theme.WarningText

sealed interface AnalysisUiState {
    data class Loading(val message: String = "Analyzing your startup idea with Gemini...") : AnalysisUiState
    data class Success(val brief: PitchBrief, val isDemoMode: Boolean) : AnalysisUiState
    data class Error(val message: String) : AnalysisUiState
}

@Composable
fun AnalysisScreen(
    uiState: AnalysisUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onReviewAndApprove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        containerColor = SurfaceCanvas,
        topBar = {
            AnalysisTopBar(
                isDemoMode = (uiState as? AnalysisUiState.Success)?.isDemoMode == true,
                status = (uiState as? AnalysisUiState.Success)?.brief?.status,
                onBack = onBack,
            )
        },
        bottomBar = {
            if (uiState is AnalysisUiState.Success) {
                Surface(
                    color = SurfaceCard,
                    shadowElevation = 8.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .navigationBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                    ) {
                        GradientPrimaryButton(
                            text = if (uiState.brief.approved) {
                                "View Approved Checklist"
                            } else {
                                "Review & Approve Questions"
                            },
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            onClick = onReviewAndApprove,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        },
        modifier = modifier,
    ) { innerPadding ->
        when (uiState) {
            is AnalysisUiState.Loading -> {
                AnalysisLoadingState(
                    message = uiState.message,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }

            is AnalysisUiState.Error -> {
                AnalysisErrorState(
                    message = uiState.message,
                    onRetry = onRetry,
                    onBack = onBack,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }

            is AnalysisUiState.Success -> {
                AnalysisReportContent(
                    brief = uiState.brief,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                )
            }
        }
    }
}

@Composable
private fun AnalysisTopBar(
    isDemoMode: Boolean,
    status: PitchStatus?,
    onBack: () -> Unit,
) {
    Surface(
        color = SurfaceCanvas,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary,
                )
            }
            Text(
                text = "Validation Report",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                modifier = Modifier.weight(1f),
            )
            when {
                status == PitchStatus.APPROVED -> StatusPill(
                    text = "Approved",
                    containerColor = SuccessContainer,
                    contentColor = SuccessText,
                )
                isDemoMode -> StatusPill(
                    text = "Demo Report",
                    containerColor = PulsePurpleSoft,
                    contentColor = PulsePurple,
                    icon = Icons.Rounded.AutoAwesome,
                )
                else -> StatusPill(
                    text = "AI Analysis",
                    containerColor = PulsePurpleSoft,
                    contentColor = PulsePurple,
                    icon = Icons.Rounded.AutoAwesome,
                )
            }
        }
    }
}

@Composable
private fun AnalysisLoadingState(
    message: String,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(32.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(PulseBlueSoft),
        ) {
            CircularProgressIndicator(
                color = PulseBlue,
                trackColor = PulsePurpleSoft,
                modifier = Modifier.size(44.dp),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Validating Your Idea",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun AnalysisErrorState(
    message: String,
    onRetry: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(28.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(WarningContainer),
        ) {
            Icon(
                imageVector = Icons.Rounded.ErrorOutline,
                contentDescription = null,
                tint = WarningAccent,
                modifier = Modifier.size(34.dp),
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Could Not Complete Analysis",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBack) {
                Text("Edit Pitch")
            }
            Button(onClick = onRetry) {
                Text("Retry Analysis")
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AnalysisReportContent(
    brief: PitchBrief,
    modifier: Modifier = Modifier,
) {
    val clarityProgress = computeClarityScore(brief)
    val clarityPercent = "${(clarityProgress * 100).toInt()}%"

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) {
        // 1. Visual Validation Pulse Summary Card
        PitchSectionCard {
            Column {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Validation Pulse",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                    )
                    Text(
                        text = "Idea Snapshot",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    ClarityCircularGauge(
                        progress = clarityProgress,
                        scoreLabel = clarityPercent,
                        subtitle = "Clarity",
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            MetricMiniTile(
                                icon = Icons.Rounded.Checklist,
                                value = "${brief.assumptions.size}",
                                label = "Assumptions",
                                containerColor = PulseBlueSoft,
                                accentColor = PulseBlue,
                                modifier = Modifier.weight(1f),
                            )
                            MetricMiniTile(
                                icon = Icons.Rounded.WarningAmber,
                                value = "1",
                                label = "High Risk",
                                containerColor = WarningContainer,
                                accentColor = WarningAccent,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            MetricMiniTile(
                                icon = Icons.Rounded.Forum,
                                value = "${brief.interviewQuestions.size}",
                                label = "Mom Test Qs",
                                containerColor = PulsePurpleSoft,
                                accentColor = PulsePurple,
                                modifier = Modifier.weight(1f),
                            )
                            MetricMiniTile(
                                icon = Icons.Rounded.AutoAwesome,
                                value = if (brief.approved) "Final" else "Draft",
                                label = "Status",
                                containerColor = if (brief.approved) SuccessContainer else SurfaceVariantSoft,
                                accentColor = if (brief.approved) SuccessText else TextSecondary,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    color = SurfaceTint,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, OutlineSubtle, RoundedCornerShape(14.dp)),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(top = 10.dp, bottom = 6.dp, start = 8.dp, end = 8.dp),
                    ) {
                        Text(
                            text = "Idea Signal Radar",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        IdeaRadarChart(axes = computeRadarAxes(brief, clarityProgress))
                    }
                }
            }
        }

        // 2. Problem -> Solution Bridge
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            PitchSectionCard {
                Column {
                    CardHeaderRow(
                        icon = Icons.Rounded.ReportProblem,
                        title = "Problem Statement",
                        iconTint = WarningAccent,
                        iconContainer = WarningContainer,
                        badgeText = "Pain Point",
                        badgeContainer = WarningContainer,
                        badgeTextColor = WarningText,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = brief.problem,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextPrimary,
                    )
                }
            }

            ProblemSolutionFlowConnector()

            PitchSectionCard {
                Column {
                    CardHeaderRow(
                        icon = Icons.Rounded.Lightbulb,
                        title = "Proposed Solution",
                        iconTint = PulsePurple,
                        iconContainer = PulsePurpleSoft,
                        badgeText = "AI Co-Pilot",
                        badgeContainer = PulsePurpleSoft,
                        badgeTextColor = PulsePurple,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = brief.solution,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextPrimary,
                    )
                }
            }
        }

        // 3. Target Customer Card with Visual Persona & Signal Bars
        PitchSectionCard {
            Column {
                CardHeaderRow(
                    icon = Icons.Rounded.Groups,
                    title = "Target Customer",
                    iconTint = PulseBlue,
                    iconContainer = PulseBlueSoft,
                    badgeText = "Persona",
                    badgeContainer = PulseBlueSoft,
                    badgeTextColor = PulseBlue,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceTint)
                        .border(1.dp, OutlineSubtle, RoundedCornerShape(14.dp))
                        .padding(12.dp),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(PulseBlueSoft)
                            .border(1.5.dp, PulseBlue.copy(alpha = 0.35f), CircleShape),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PersonSearch,
                            contentDescription = null,
                            tint = PulseBlue,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = brief.targetCustomer,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f),
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    PersonaSignalBar(
                        label = "Pain Urgency",
                        progress = 0.84f,
                        color = WarningAccent,
                        modifier = Modifier.weight(1f),
                    )
                    PersonaSignalBar(
                        label = "Reachability",
                        progress = 0.72f,
                        color = PulseBlue,
                        modifier = Modifier.weight(1f),
                    )
                    PersonaSignalBar(
                        label = "Wedge Fit",
                        progress = 0.80f,
                        color = PulsePurple,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // 4. Key Business Assumptions with Validation Need Bars
        PitchSectionCard {
            Column {
                CardHeaderRow(
                    icon = Icons.Rounded.Checklist,
                    title = "Key Business Assumptions",
                    iconTint = PulseBlue,
                    iconContainer = PulseBlueSoft,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    brief.assumptions.forEachIndexed { index, assumption ->
                        AssumptionVisualRow(
                            index = index + 1,
                            text = assumption,
                        )
                    }
                }
            }
        }

        // 5. Biggest Business Risk with Segmented Severity Meter
        PitchSectionCard(
            containerColor = WarningContainer.copy(alpha = 0.65f),
            borderColor = WarningBorder,
        ) {
            Column {
                CardHeaderRow(
                    icon = Icons.Rounded.WarningAmber,
                    title = "Biggest Business Risk",
                    iconTint = WarningAccent,
                    iconContainer = Color.White,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    RiskExposureGauge(
                        levelLabel = "High",
                        severityFraction = 0.78f,
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    SegmentedSeverityBar(
                        levelLabel = "3 / 4",
                        activeSegments = 3,
                        totalSegments = 4,
                        modifier = Modifier.weight(1f),
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = brief.biggestRisk,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarningText,
                )
            }
        }

        // 6. Preliminary Market & Competitor Hypotheses
        PitchSectionCard {
            Column {
                CardHeaderRow(
                    icon = Icons.Rounded.QueryStats,
                    title = "Preliminary Market & Competitor Hypotheses",
                    iconTint = PulseBlue,
                    iconContainer = PulseBlueSoft,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = SurfaceVariantSoft,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            tint = TextSecondary,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Preliminary AI hypotheses — not verified market research",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                MarketPositioningMatrix()
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Surface(
                        color = PulseBlueSoft.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, PulseBlueBorder, RoundedCornerShape(14.dp)),
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Bolt,
                                    contentDescription = null,
                                    tint = PulseBlue,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Your Wedge",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PulseBlue,
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = brief.solution,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary,
                                maxLines = 4,
                            )
                        }
                    }

                    Surface(
                        color = SurfaceTint,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, PulsePurpleBorder, RoundedCornerShape(14.dp)),
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Business,
                                    contentDescription = null,
                                    tint = PulsePurple,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Alternatives",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PulsePurple,
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = brief.competitorSummary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }
        }

        // 7. Customer Discovery Questions (Mom Test)
        PitchSectionCard {
            Column {
                CardHeaderRow(
                    icon = Icons.Rounded.Forum,
                    title = "Customer Discovery Questions (Mom Test)",
                    iconTint = PulsePurple,
                    iconContainer = PulsePurpleSoft,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    brief.interviewQuestions.forEachIndexed { index, question ->
                        val focusTag = when (index) {
                            0 -> "Past Behavior"
                            1 -> "Pain Frequency"
                            2 -> "Workaround"
                            3 -> "Budget & Priority"
                            else -> "Commitment"
                        }
                        Surface(
                            color = SurfaceTint,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, OutlineSubtle, RoundedCornerShape(14.dp)),
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(PulseBlueSoft),
                                        ) {
                                            Text(
                                                text = "${index + 1}",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = PulseBlue,
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = focusTag,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = PulsePurple,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = question,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextPrimary,
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun AssumptionVisualRow(
    index: Int,
    text: String,
) {
    val (needLabel, progress, barColor) = when (index % 3) {
        1 -> Triple("High", 0.78f, PulsePurple)
        2 -> Triple("Critical", 0.92f, WarningAccent)
        else -> Triple("Medium", 0.56f, PulseBlue)
    }

    Surface(
        color = SurfaceTint,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, OutlineSubtle, RoundedCornerShape(14.dp)),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(PulseBlueSoft),
                ) {
                    Text(
                        text = "$index",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = PulseBlue,
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "Validation Need",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                )
                Spacer(modifier = Modifier.width(10.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    color = barColor,
                    trackColor = OutlineSubtle,
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(CircleShape),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = needLabel,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = barColor,
                )
            }
        }
    }
}

@Composable
private fun PersonaSignalBar(
    label: String,
    progress: Float,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
            )
            Text(
                text = "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = color,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            color = color,
            trackColor = OutlineSubtle,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape),
        )
    }
}

private fun computeRadarAxes(
    brief: PitchBrief,
    clarityProgress: Float,
): List<RadarAxisScore> {
    val painScore = (0.58f + (brief.problem.length.coerceAtMost(180) / 180f) * 0.32f).coerceIn(0.55f, 0.92f)
    val wedgeScore = (0.56f + (brief.solution.length.coerceAtMost(180) / 180f) * 0.34f).coerceIn(0.55f, 0.92f)
    val segmentScore = (0.60f + (brief.targetCustomer.length.coerceAtMost(90) / 90f) * 0.28f).coerceIn(0.55f, 0.90f)
    val discoveryScore = (0.50f + (brief.interviewQuestions.size.coerceAtMost(5) / 5f) * 0.42f).coerceIn(0.50f, 0.94f)
    return listOf(
        RadarAxisScore("Clarity", clarityProgress),
        RadarAxisScore("Pain", painScore),
        RadarAxisScore("Wedge", wedgeScore),
        RadarAxisScore("Segment", segmentScore),
        RadarAxisScore("Discovery", discoveryScore),
    )
}

private fun computeClarityScore(brief: PitchBrief): Float {
    var score = 0.40f
    if (brief.problem.isNotBlank()) score += 0.12f
    if (brief.solution.isNotBlank()) score += 0.12f
    if (brief.assumptions.isNotEmpty()) score += 0.12f
    if (brief.biggestRisk.isNotBlank()) score += 0.10f
    if (brief.interviewQuestions.size >= 5) score += 0.10f
    return score.coerceIn(0.45f, 0.94f)
}
