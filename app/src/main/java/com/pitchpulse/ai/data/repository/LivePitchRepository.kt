package com.pitchpulse.ai.data.repository

import com.pitchpulse.ai.data.remote.FirestorePitchDataSource
import com.pitchpulse.ai.data.remote.GeminiDataSource
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.ValidationReport
import com.pitchpulse.ai.domain.repository.PitchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LivePitchRepository @Inject constructor(
    private val firestoreDataSource: FirestorePitchDataSource,
    private val geminiDataSource: GeminiDataSource,
) : PitchRepository {

    override suspend fun submitPitch(pitch: String, targetCustomer: String): Result<PitchBrief> =
        runCatching { firestoreDataSource.submitPitch(pitch, targetCustomer) }

    override suspend fun analyzePitch(
        pitchId: String,
        pitch: String,
        targetCustomer: String,
    ): Result<ValidationReport> {
        runCatching { firestoreDataSource.markAnalyzing(pitchId) }
        return geminiDataSource.analyzePitch(pitch, targetCustomer)
    }

    override suspend fun saveAnalysis(pitchId: String, report: ValidationReport): Result<Unit> =
        runCatching { firestoreDataSource.saveAnalysis(pitchId, report) }

    override suspend fun markFailed(pitchId: String, reason: String): Result<Unit> =
        runCatching { firestoreDataSource.markFailed(pitchId) }

    override suspend fun getPitchById(pitchId: String): Result<PitchBrief> =
        runCatching { firestoreDataSource.getPitchById(pitchId) }

    override fun observePitch(pitchId: String): Flow<PitchBrief?> =
        firestoreDataSource.observePitch(pitchId)

    override fun observeApprovedBriefs(): Flow<List<PitchBrief>> =
        firestoreDataSource.observeApprovedBriefs()

    override suspend fun approveBrief(pitchId: String, editedQuestions: List<String>): Result<Unit> =
        runCatching { firestoreDataSource.approveBrief(pitchId, editedQuestions) }
}
