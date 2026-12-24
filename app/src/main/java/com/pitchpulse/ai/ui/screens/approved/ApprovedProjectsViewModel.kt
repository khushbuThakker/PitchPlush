package com.pitchpulse.ai.ui.screens.approved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.repository.PitchRepository
import com.pitchpulse.ai.util.DemoModeConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface ApprovedProjectsUiState {
    data object Loading : ApprovedProjectsUiState
    data class Success(
        val projects: List<PitchBrief>,
        val isDemoMode: Boolean,
    ) : ApprovedProjectsUiState
    data class Error(val message: String) : ApprovedProjectsUiState
}

@HiltViewModel
class ApprovedProjectsViewModel @Inject constructor(
    private val pitchRepository: PitchRepository,
    private val demoModeConfig: DemoModeConfig,
) : ViewModel() {

    private val _uiState = MutableStateFlow<ApprovedProjectsUiState>(ApprovedProjectsUiState.Loading)
    val uiState: StateFlow<ApprovedProjectsUiState> = _uiState.asStateFlow()

    init {
        observeApproved()
    }

    fun retry() {
        _uiState.value = ApprovedProjectsUiState.Loading
        observeApproved()
    }

    private fun observeApproved() {
        viewModelScope.launch {
            combine(
                pitchRepository.observeApprovedBriefs(),
                demoModeConfig.isDemoMode,
            ) { projects, isDemoMode ->
                ApprovedProjectsUiState.Success(
                    projects = projects,
                    isDemoMode = isDemoMode,
                )
            }
                .catch { throwable ->
                    _uiState.value = ApprovedProjectsUiState.Error(
                        throwable.message ?: "Unable to load approved projects.",
                    )
                }
                .collect { state ->
                    _uiState.value = state
                }
        }
    }
}
