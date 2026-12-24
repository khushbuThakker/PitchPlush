package com.pitchpulse.ai.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pitchpulse.ai.domain.model.SampleIdea
import com.pitchpulse.ai.domain.repository.PitchRepository
import com.pitchpulse.ai.util.DemoModeConfig
import com.pitchpulse.ai.util.InputValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface HomeNavigationEvent {
    data class OpenAnalysis(val pitchId: String) : HomeNavigationEvent
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pitchRepository: PitchRepository,
    private val demoModeConfig: DemoModeConfig,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        HomeUiState(isDemoMode = demoModeConfig.isDemoMode.value),
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _navigationEvents = MutableSharedFlow<HomeNavigationEvent>()
    val navigationEvents: SharedFlow<HomeNavigationEvent> = _navigationEvents.asSharedFlow()

    init {
        viewModelScope.launch {
            demoModeConfig.isDemoMode.collect { enabled ->
                _uiState.update { it.copy(isDemoMode = enabled) }
            }
        }
    }

    fun onPitchChanged(value: String) {
        _uiState.update {
            it.copy(
                pitchInput = value,
                selectedSampleLabel = null,
                pitchError = null,
            )
        }
    }

    fun onTargetCustomerChanged(value: String) {
        _uiState.update {
            it.copy(
                targetCustomerInput = value,
                selectedSampleLabel = null,
                customerError = null,
            )
        }
    }

    fun onSampleSelected(sample: SampleIdea) {
        _uiState.update {
            it.copy(
                pitchInput = sample.pitch,
                targetCustomerInput = sample.targetCustomer,
                selectedSampleLabel = sample.label,
                pitchError = null,
                customerError = null,
            )
        }
    }

    fun onToggleDemoMode() {
        demoModeConfig.toggle()
    }

    fun onValidateClick() {
        val current = _uiState.value
        val validation = InputValidator.validate(current.pitchInput, current.targetCustomerInput)
        if (!validation.isValid) {
            _uiState.update {
                it.copy(
                    pitchError = validation.pitchError,
                    customerError = validation.customerError,
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true) }
            val result = pitchRepository.submitPitch(
                pitch = current.pitchInput.trim(),
                targetCustomer = current.targetCustomerInput.trim(),
            )
            result.fold(
                onSuccess = { brief ->
                    _uiState.update { it.copy(isSubmitting = false) }
                    _navigationEvents.emit(HomeNavigationEvent.OpenAnalysis(brief.id))
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            pitchError = error.message ?: "Failed to submit pitch brief.",
                        )
                    }
                },
            )
        }
    }
}
