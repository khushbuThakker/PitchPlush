package com.pitchpulse.ai.ui.screens.analysis

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.PitchStatus
import com.pitchpulse.ai.domain.repository.PitchRepository
import com.pitchpulse.ai.util.DemoModeConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnalysisViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pitchRepository: PitchRepository,
    private val demoModeConfig: DemoModeConfig,
) : ViewModel() {

    private val pitchId: String = checkNotNull(savedStateHandle["pitchId"])

    private val _uiState = MutableStateFlow<AnalysisUiState>(
        AnalysisUiState.Loading(
            if (demoModeConfig.isDemoMode.value) {
                "Running Demo Mode validation preview..."
            } else {
                "Analyzing your startup idea with Gemini..."
            },
        ),
    )
    val uiState: StateFlow<AnalysisUiState> = _uiState.asStateFlow()

    private var hasTriggeredAnalysis = false

    init {
        observePitch()
    }

    private fun observePitch() {
        viewModelScope.launch {
            pitchRepository.observePitch(pitchId).collect { brief ->
                if (brief == null) {
                    _uiState.value = AnalysisUiState.Error("Pitch brief not found.")
                    return@collect
                }

                when (brief.status) {
                    PitchStatus.SUBMITTED -> {
                        if (!hasTriggeredAnalysis) {
                            hasTriggeredAnalysis = true
                            runAnalysis(brief)
                        }
                    }

                    PitchStatus.ANALYZING -> {
                        _uiState.value = AnalysisUiState.Loading(
                            if (demoModeConfig.isDemoMode.value) {
                                "Simulating structured AI analysis..."
                            } else {
                                "Generating structured validation report..."
                            },
                        )
                    }

                    PitchStatus.COMPLETED,
                    PitchStatus.APPROVED -> {
                        _uiState.value = AnalysisUiState.Success(
                            brief = brief,
                            isDemoMode = demoModeConfig.isDemoMode.value,
                        )
                    }

                    PitchStatus.FAILED -> {
                        _uiState.value = AnalysisUiState.Error(
                            "Analysis failed. Please check your connection or enable Demo Mode and try again.",
                        )
                    }
                }
            }
        }
    }

    fun retryAnalysis() {
        viewModelScope.launch {
            _uiState.value = AnalysisUiState.Loading("Retrying validation analysis...")
            val briefResult = pitchRepository.getPitchById(pitchId)
            briefResult.fold(
                onSuccess = { brief -> runAnalysis(brief) },
                onFailure = { error ->
                    _uiState.value = AnalysisUiState.Error(
                        error.message ?: "Unable to load pitch brief.",
                    )
                },
            )
        }
    }

    private suspend fun runAnalysis(brief: PitchBrief) {
        _uiState.value = AnalysisUiState.Loading(
            if (demoModeConfig.isDemoMode.value) {
                "Generating Demo Mode validation report..."
            } else {
                "Analyzing problem, assumptions, risks, and Mom Test questions..."
            },
        )
        val analysisResult = pitchRepository.analyzePitch(
            pitchId = brief.id,
            pitch = brief.pitch,
            targetCustomer = brief.targetCustomer,
        )
        analysisResult.fold(
            onSuccess = { report ->
                val saveResult = pitchRepository.saveAnalysis(brief.id, report)
                saveResult.onFailure { error ->
                    _uiState.value = AnalysisUiState.Error(
                        error.message ?: "Failed to save analysis report.",
                    )
                }
            },
            onFailure = { error ->
                pitchRepository.markFailed(
                    pitchId = brief.id,
                    reason = error.message ?: "Unknown AI analysis failure",
                )
                _uiState.value = AnalysisUiState.Error(
                    error.message ?: "Gemini could not generate a valid report.",
                )
            },
        )
    }
}
