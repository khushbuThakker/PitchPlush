package com.pitchpulse.ai.ui.screens.approval

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pitchpulse.ai.domain.repository.PitchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ApprovalViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pitchRepository: PitchRepository,
) : ViewModel() {

    private val pitchId: String = checkNotNull(savedStateHandle["pitchId"])

    private val _uiState = MutableStateFlow(ApprovalUiState(pitchId = pitchId))
    val uiState: StateFlow<ApprovalUiState> = _uiState.asStateFlow()

    private val replacementPool = listOf(
        "Tell me about the last time you ran into this problem—what did you do right after?",
        "What tools, spreadsheets, or workarounds are you currently using to handle this?",
        "How much time or money did this issue cost you in the past month?",
        "Have you looked for a better solution recently? What stopped you from switching?",
        "Who else on your team is involved when you decide how to solve this?",
    )

    init {
        loadBrief()
    }

    private fun loadBrief() {
        viewModelScope.launch {
            pitchRepository.getPitchById(pitchId).fold(
                onSuccess = { brief ->
                    _uiState.update {
                        it.copy(
                            questions = brief.interviewQuestions,
                            isApproved = brief.approved,
                            errorMessage = null,
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(errorMessage = error.message ?: "Unable to load interview questions.")
                    }
                },
            )
        }
    }

    fun onQuestionChanged(index: Int, updatedText: String) {
        _uiState.update { state ->
            val mutable = state.questions.toMutableList()
            if (index in mutable.indices) {
                mutable[index] = updatedText
            }
            state.copy(questions = mutable, errorMessage = null)
        }
    }

    fun onReplaceQuestion(index: Int) {
        _uiState.update { state ->
            val mutable = state.questions.toMutableList()
            if (index in mutable.indices) {
                val current = mutable[index]
                val next = replacementPool.firstOrNull { it != current && it !in mutable }
                    ?: replacementPool[index % replacementPool.size]
                mutable[index] = next
            }
            state.copy(questions = mutable, errorMessage = null)
        }
    }

    fun onRemoveQuestion(index: Int) {
        _uiState.update { state ->
            if (state.questions.size <= 1) return@update state
            val mutable = state.questions.toMutableList()
            if (index in mutable.indices) {
                mutable.removeAt(index)
            }
            state.copy(questions = mutable, errorMessage = null)
        }
    }

    fun onAddQuestion() {
        _uiState.update { state ->
            if (state.questions.size >= 5) return@update state
            val next = replacementPool.firstOrNull { it !in state.questions }
                ?: "Walk me through the last time you dealt with this workflow."
            state.copy(questions = state.questions + next, errorMessage = null)
        }
    }

    fun onApproveClick() {
        val cleaned = _uiState.value.questions
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        if (cleaned.isEmpty()) {
            _uiState.update {
                it.copy(errorMessage = "Keep at least one interview question before approving.")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            pitchRepository.approveBrief(pitchId, cleaned).fold(
                onSuccess = {
                    _uiState.update {
                        it.copy(
                            questions = cleaned,
                            isSaving = false,
                            isApproved = true,
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isSaving = false,
                            errorMessage = error.message ?: "Failed to approve checklist.",
                        )
                    }
                },
            )
        }
    }
}
