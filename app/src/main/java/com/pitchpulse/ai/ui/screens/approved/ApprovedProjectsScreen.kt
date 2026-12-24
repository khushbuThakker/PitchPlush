package com.pitchpulse.ai.ui.screens.approved

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.FolderCopy
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.ui.components.GradientPrimaryButton
import com.pitchpulse.ai.ui.components.MetricMiniTile
import com.pitchpulse.ai.ui.components.PitchSectionCard
import com.pitchpulse.ai.ui.components.StatusPill
import com.pitchpulse.ai.ui.theme.OutlineSubtle
import com.pitchpulse.ai.ui.theme.PulseBlue
import com.pitchpulse.ai.ui.theme.PulseBlueSoft
import com.pitchpulse.ai.ui.theme.PulsePurple
import com.pitchpulse.ai.ui.theme.PulsePurpleSoft
import com.pitchpulse.ai.ui.theme.SuccessAccent
import com.pitchpulse.ai.ui.theme.SuccessContainer
import com.pitchpulse.ai.ui.theme.SuccessText
import com.pitchpulse.ai.ui.theme.SurfaceCanvas
import com.pitchpulse.ai.ui.theme.SurfaceTint
import com.pitchpulse.ai.ui.theme.TextPrimary
import com.pitchpulse.ai.ui.theme.TextSecondary
import com.pitchpulse.ai.ui.theme.WarningAccent
import com.pitchpulse.ai.ui.theme.WarningContainer

@Composable
fun ApprovedProjectsScreen(
    uiState: ApprovedProjectsUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onProjectClick: (String) -> Unit,
    onValidateNewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        containerColor = SurfaceCanvas,
        topBar = {
            ApprovedProjectsTopBar(
                count = (uiState as? ApprovedProjectsUiState.Success)?.projects?.size,
                isDemoMode = (uiState as? ApprovedProjectsUiState.Success)?.isDemoMode == true,
                onBack = onBack,
            )
        },
        modifier = modifier,
    ) { innerPadding ->
        when (uiState) {
            is ApprovedProjectsUiState.Loading -> {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    CircularProgressIndicator(color = PulseBlue)
                }
            }

            is ApprovedProjectsUiState.Error -> {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(28.dp),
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
                        text = "Could Not Load Approved Projects",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = uiState.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(onClick = onRetry) {
                        Text("Retry")
                    }
                }
            }

            is ApprovedProjectsUiState.Success -> {
                if (uiState.projects.isEmpty()) {
                    ApprovedProjectsEmptyState(
                        onValidateNewClick = onValidateNewClick,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    )
                } else {
                    val totalQuestions = uiState.projects.sumOf { it.interviewQuestions.size }
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .navigationBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                    ) {
                        item {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                MetricMiniTile(
                                    icon = Icons.Rounded.CheckCircle,
                                    value = "${uiState.projects.size}",
                                    label = "Approved Ideas",
                                    containerColor = SuccessContainer,
                                    accentColor = SuccessAccent,
                                    modifier = Modifier.weight(1f),
                                )
                                MetricMiniTile(
                                    icon = Icons.Rounded.Forum,
                                    value = "$totalQuestions",
                                    label = "Mom Test Qs",
                                    containerColor = PulsePurpleSoft,
                                    accentColor = PulsePurple,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }

                        items(
                            items = uiState.projects,
                            key = { it.id },
                        ) { project ->
                            ApprovedProjectCard(
                                brief = project,
                                onClick = { onProjectClick(project.id) },
                            )
                        }

                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ApprovedProjectsTopBar(
    count: Int?,
    isDemoMode: Boolean,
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
                text = "Approved Projects",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                modifier = Modifier.weight(1f),
            )
            if (isDemoMode) {
                StatusPill(
                    text = "Demo",
                    containerColor = PulsePurpleSoft,
                    contentColor = PulsePurple,
                    icon = Icons.Rounded.AutoAwesome,
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            if (count != null) {
                StatusPill(
                    text = "$count Approved",
                    containerColor = SuccessContainer,
                    contentColor = SuccessText,
                )
            }
        }
    }
}

@Composable
private fun ApprovedProjectCard(
    brief: PitchBrief,
    onClick: () -> Unit,
) {
    PitchSectionCard(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(role = Role.Button, onClick = onClick),
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                StatusPill(
                    text = "APPROVED",
                    containerColor = SuccessContainer,
                    contentColor = SuccessText,
                    icon = Icons.Rounded.CheckCircle,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Checklist,
                        contentDescription = null,
                        tint = PulseBlue,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${brief.interviewQuestions.size} Qs",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = PulseBlue,
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = brief.pitch.ifBlank { brief.solution },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceTint)
                    .border(1.dp, OutlineSubtle, RoundedCornerShape(12.dp))
                    .padding(horizontal = 10.dp, vertical = 8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Groups,
                    contentDescription = null,
                    tint = PulsePurple,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = brief.targetCustomer,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open report",
                    tint = PulseBlue,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun ApprovedProjectsEmptyState(
    onValidateNewClick: () -> Unit,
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
            Icon(
                imageVector = Icons.Rounded.FolderCopy,
                contentDescription = null,
                tint = PulseBlue,
                modifier = Modifier.size(34.dp),
            )
        }
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "No Approved Projects Yet",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Validate a startup idea and approve its Mom Test checklist to see it saved here.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(24.dp))
        GradientPrimaryButton(
            text = "Validate an Idea",
            icon = Icons.Rounded.RocketLaunch,
            onClick = onValidateNewClick,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
