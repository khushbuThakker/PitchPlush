package com.pitchpulse.ai.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FolderCopy
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.pitchpulse.ai.R
import com.pitchpulse.ai.domain.model.SampleIdea
import com.pitchpulse.ai.domain.model.SampleIdeas
import com.pitchpulse.ai.ui.components.GradientPrimaryButton
import com.pitchpulse.ai.ui.components.PitchSectionCard
import com.pitchpulse.ai.ui.components.ValidationPipelineGraphic
import com.pitchpulse.ai.ui.theme.OutlineSubtle
import com.pitchpulse.ai.ui.theme.PulseBlue
import com.pitchpulse.ai.ui.theme.PulseBlueBorder
import com.pitchpulse.ai.ui.theme.PulseBlueSoft
import com.pitchpulse.ai.ui.theme.PulsePurple
import com.pitchpulse.ai.ui.theme.PulsePurpleSoft
import com.pitchpulse.ai.ui.theme.SurfaceCanvas
import com.pitchpulse.ai.ui.theme.SurfaceCard
import com.pitchpulse.ai.ui.theme.SurfaceVariantSoft
import com.pitchpulse.ai.ui.theme.TextPrimary
import com.pitchpulse.ai.ui.theme.TextSecondary

data class HomeUiState(
    val pitchInput: String = "",
    val targetCustomerInput: String = "",
    val selectedSampleLabel: String? = null,
    val pitchError: String? = null,
    val customerError: String? = null,
    val isSubmitting: Boolean = false,
    val isDemoMode: Boolean = false,
)

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onPitchChanged: (String) -> Unit,
    onTargetCustomerChanged: (String) -> Unit,
    onSampleSelected: (SampleIdea) -> Unit,
    onToggleDemoMode: () -> Unit,
    onOpenApprovedProjects: () -> Unit,
    onValidateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        HomeTopBar(
            isDemoMode = uiState.isDemoMode,
            onToggleDemoMode = onToggleDemoMode,
            onOpenApprovedProjects = onOpenApprovedProjects,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = buildAnnotatedString {
                append("Validate your idea ")
                withStyle(SpanStyle(color = PulseBlue)) {
                    append("before ")
                }
                withStyle(SpanStyle(color = PulsePurple)) {
                    append("you build.")
                }
            },
            style = MaterialTheme.typography.headlineLarge,
            color = TextPrimary,
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Turn a 1-3 sentence pitch into visual signals, risk gauges, and Mom Test discovery questions.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
        )

        Spacer(modifier = Modifier.height(16.dp))

        ValidationPipelineGraphic()

        Spacer(modifier = Modifier.height(18.dp))

        PitchSectionCard {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = PulseBlue,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Startup Idea",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = uiState.pitchInput,
                    onValueChange = onPitchChanged,
                    placeholder = {
                        Text(
                            text = "Describe your startup idea in 1-3 sentences...",
                            color = TextSecondary.copy(alpha = 0.7f),
                        )
                    },
                    isError = uiState.pitchError != null,
                    supportingText = uiState.pitchError?.let { error ->
                        { Text(text = error) }
                    },
                    minLines = 4,
                    maxLines = 6,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PulseBlue,
                        unfocusedBorderColor = OutlineSubtle,
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Groups,
                        contentDescription = null,
                        tint = PulsePurple,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Target Customer",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = uiState.targetCustomerInput,
                    onValueChange = onTargetCustomerChanged,
                    placeholder = {
                        Text(
                            text = "Who is your primary customer?",
                            color = TextSecondary.copy(alpha = 0.7f),
                        )
                    },
                    isError = uiState.customerError != null,
                    supportingText = uiState.customerError?.let { error ->
                        { Text(text = error) }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PulseBlue,
                        unfocusedBorderColor = OutlineSubtle,
                        focusedContainerColor = SurfaceCard,
                        unfocusedContainerColor = SurfaceCard,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = PulsePurple,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Try a sample idea",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SampleIdeas.all.forEach { sample ->
                        SampleIdeaChip(
                            label = sample.label,
                            selected = uiState.selectedSampleLabel == sample.label,
                            onClick = { onSampleSelected(sample) },
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        GradientPrimaryButton(
            text = if (uiState.isSubmitting) "Creating Pitch Brief..." else "Validate My Idea",
            icon = Icons.Rounded.RocketLaunch,
            enabled = !uiState.isSubmitting,
            onClick = onValidateClick,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun HomeTopBar(
    isDemoMode: Boolean,
    onToggleDemoMode: () -> Unit,
    onOpenApprovedProjects: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.ic_pitchpulse_logo),
                contentDescription = "PitchPulse AI Logo",
                modifier = Modifier.size(38.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "PitchPulse AI",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Surface(
                color = PulseBlueSoft,
                contentColor = PulseBlue,
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(
                    width = 1.dp,
                    color = PulseBlueBorder,
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .clickable(role = Role.Button, onClick = onOpenApprovedProjects),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FolderCopy,
                        contentDescription = "Approved Projects",
                        modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "Approved",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Surface(
                color = if (isDemoMode) PulsePurpleSoft else SurfaceVariantSoft,
                contentColor = if (isDemoMode) PulsePurple else TextSecondary,
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isDemoMode) PulsePurple.copy(alpha = 0.35f) else OutlineSubtle,
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .clickable(role = Role.Switch, onClick = onToggleDemoMode),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (isDemoMode) PulsePurple else TextSecondary.copy(alpha = 0.5f)),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isDemoMode) "Demo" else "Live",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

@Composable
private fun SampleIdeaChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        color = if (selected) PulseBlueSoft else Color.White,
        contentColor = if (selected) PulseBlue else TextPrimary,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) PulseBlue else OutlineSubtle,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(role = Role.Button, onClick = onClick),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(if (selected) PulseBlue.copy(alpha = 0.14f) else SurfaceVariantSoft),
            ) {
                Icon(
                    imageVector = if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.TipsAndUpdates,
                    contentDescription = null,
                    tint = if (selected) PulseBlue else PulsePurple,
                    modifier = Modifier.size(16.dp),
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                modifier = Modifier.weight(1f),
            )
        }
    }
}
