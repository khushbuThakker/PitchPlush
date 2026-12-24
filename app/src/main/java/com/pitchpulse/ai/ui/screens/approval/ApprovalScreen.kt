package com.pitchpulse.ai.ui.screens.approval

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.pitchpulse.ai.ui.components.ApprovalStepperHeader
import com.pitchpulse.ai.ui.components.GradientPrimaryButton
import com.pitchpulse.ai.ui.components.PitchSectionCard
import com.pitchpulse.ai.ui.components.StatusPill
import com.pitchpulse.ai.ui.theme.OutlineSubtle
import com.pitchpulse.ai.ui.theme.PulseBlue
import com.pitchpulse.ai.ui.theme.PulseBlueSoft
import com.pitchpulse.ai.ui.theme.SuccessAccent
import com.pitchpulse.ai.ui.theme.SuccessContainer
import com.pitchpulse.ai.ui.theme.SuccessText
import com.pitchpulse.ai.ui.theme.SurfaceCanvas
import com.pitchpulse.ai.ui.theme.SurfaceCard
import com.pitchpulse.ai.ui.theme.TextPrimary
import com.pitchpulse.ai.ui.theme.TextSecondary
import com.pitchpulse.ai.ui.theme.WarningAccent
import com.pitchpulse.ai.ui.theme.WarningContainer
import com.pitchpulse.ai.ui.theme.WarningText

data class ApprovalUiState(
    val pitchId: String = "",
    val questions: List<String> = emptyList(),
    val isSaving: Boolean = false,
    val isApproved: Boolean = false,
    val errorMessage: String? = null,
)

@Composable
fun ApprovalScreen(
    uiState: ApprovalUiState,
    onBack: () -> Unit,
    onQuestionChanged: (Int, String) -> Unit,
    onReplaceQuestion: (Int) -> Unit,
    onRemoveQuestion: (Int) -> Unit,
    onAddQuestion: () -> Unit,
    onApproveClick: () -> Unit,
    onStartNewValidation: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        containerColor = SurfaceCanvas,
        topBar = {
            ApprovalTopBar(
                isApproved = uiState.isApproved,
                onBack = onBack,
            )
        },
        modifier = modifier,
    ) { innerPadding ->
        if (uiState.isApproved) {
            ApprovalConfirmedView(
                questionCount = uiState.questions.count { it.isNotBlank() },
                onStartNewValidation = onStartNewValidation,
                onBackToReport = onBack,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .navigationBarsPadding(),
            ) {
                ApprovalStepperHeader(
                    readyCount = uiState.questions.count { it.isNotBlank() },
                    totalCount = uiState.questions.size.coerceAtLeast(1),
                )

                uiState.errorMessage?.let { error ->
                    Surface(
                        color = WarningContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = error,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarningText,
                            modifier = Modifier.padding(12.dp),
                        )
                    }
                }

                uiState.questions.forEachIndexed { index, question ->
                    QuestionEditorCard(
                        index = index,
                        question = question,
                        focusTag = focusLabelForIndex(index),
                        canRemove = uiState.questions.size > 1,
                        onQuestionChanged = { onQuestionChanged(index, it) },
                        onReplace = { onReplaceQuestion(index) },
                        onRemove = { onRemoveQuestion(index) },
                    )
                }

                if (uiState.questions.size < 5) {
                    OutlinedButton(
                        onClick = onAddQuestion,
                        shape = RoundedCornerShape(999.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Add Another Question (${uiState.questions.size}/5)")
                    }
                }

                PitchSectionCard {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(PulseBlueSoft),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.VerifiedUser,
                                    contentDescription = null,
                                    tint = PulseBlue,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Ready for Customer Discovery",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary,
                                )
                                Text(
                                    text = "Confirm your edited checklist to mark it APPROVED.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        GradientPrimaryButton(
                            text = if (uiState.isSaving) "Saving & Approving..." else "Approve & Save Checklist",
                            icon = Icons.Rounded.CheckCircle,
                            enabled = !uiState.isSaving && uiState.questions.any { it.isNotBlank() },
                            onClick = onApproveClick,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ApprovalTopBar(
    isApproved: Boolean,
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
                text = "Review & Approve",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                modifier = Modifier.weight(1f),
            )
            if (isApproved) {
                StatusPill(
                    text = "APPROVED",
                    containerColor = SuccessContainer,
                    contentColor = SuccessText,
                )
            } else {
                StatusPill(
                    text = "PENDING APPROVAL",
                    containerColor = WarningContainer,
                    contentColor = WarningText,
                )
            }
        }
    }
}

@Composable
private fun QuestionEditorCard(
    index: Int,
    question: String,
    focusTag: String,
    canRemove: Boolean,
    onQuestionChanged: (String) -> Unit,
    onReplace: () -> Unit,
    onRemove: () -> Unit,
) {
    PitchSectionCard {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                StatusPill(
                    text = "Q${index + 1}",
                    containerColor = PulseBlueSoft,
                    contentColor = PulseBlue,
                )
                Text(
                    text = focusTag,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = question,
                onValueChange = onQuestionChanged,
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PulseBlue,
                    unfocusedBorderColor = OutlineSubtle,
                    focusedContainerColor = SurfaceCard,
                    unfocusedContainerColor = SurfaceCard,
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth(),
            ) {
                TextButton(onClick = onReplace) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        tint = PulseBlue,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Replace",
                        color = PulseBlue,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                if (canRemove) {
                    Spacer(modifier = Modifier.width(8.dp))
                    TextButton(onClick = onRemove) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = null,
                            tint = WarningAccent,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Remove",
                            color = WarningAccent,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ApprovalConfirmedView(
    questionCount: Int,
    onStartNewValidation: () -> Unit,
    onBackToReport: () -> Unit,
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
                .size(80.dp)
                .clip(CircleShape)
                .background(SuccessContainer),
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = SuccessAccent,
                modifier = Modifier.size(46.dp),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Validation Checklist Approved!",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Your $questionCount Mom Test discovery questions have been saved and the brief status is now APPROVED.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(28.dp))
        GradientPrimaryButton(
            text = "Validate Another Idea",
            onClick = onStartNewValidation,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(
            onClick = onBackToReport,
            shape = RoundedCornerShape(999.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        ) {
            Text("Back to Validation Report")
        }
    }
}

private fun focusLabelForIndex(index: Int): String = when (index) {
    0 -> "Past Behavior"
    1 -> "Decision Process"
    2 -> "Current Workflow"
    3 -> "Time & Cost"
    else -> "Existing Alternatives"
}
