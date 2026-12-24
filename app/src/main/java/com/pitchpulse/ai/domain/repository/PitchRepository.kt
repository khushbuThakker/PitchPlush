package com.pitchpulse.ai.domain.repository

import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.ValidationReport
import kotlinx.coroutines.flow.Flow

interface PitchRepository {
    suspend fun submitPitch(pitch: String, targetCustomer: String): Result<PitchBrief>
    suspend fun analyzePitch(pitchId: String, pitch: String, targetCustomer: String): Result<ValidationReport>
    suspend fun saveAnalysis(pitchId: String, report: ValidationReport): Result<Unit>
    suspend fun markFailed(pitchId: String, reason: String): Result<Unit>
    suspend fun getPitchById(pitchId: String): Result<PitchBrief>
    fun observePitch(pitchId: String): Flow<PitchBrief?>
    fun observeApprovedBriefs(): Flow<List<PitchBrief>>
    suspend fun approveBrief(pitchId: String, editedQuestions: List<String>): Result<Unit>
}
