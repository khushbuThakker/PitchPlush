package com.pitchpulse.ai.data.repository

import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.ValidationReport
import com.pitchpulse.ai.domain.repository.PitchRepository
import com.pitchpulse.ai.util.DemoModeConfig
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
@OptIn(ExperimentalCoroutinesApi::class)
class SwitchingPitchRepository @Inject constructor(
    private val liveRepository: LivePitchRepository,
    private val demoRepository: DemoPitchRepository,
    private val demoModeConfig: DemoModeConfig,
) : PitchRepository {

    private fun activeFor(pitchId: String? = null): PitchRepository =
        if (demoModeConfig.isDemoMode.value || (pitchId != null && pitchId.startsWith("demo-"))) {
            demoRepository
        } else {
            liveRepository
        }

    override suspend fun submitPitch(pitch: String, targetCustomer: String): Result<PitchBrief> =
        activeFor().submitPitch(pitch, targetCustomer)

    override suspend fun analyzePitch(
        pitchId: String,
        pitch: String,
        targetCustomer: String,
    ): Result<ValidationReport> = activeFor(pitchId).analyzePitch(pitchId, pitch, targetCustomer)

    override suspend fun saveAnalysis(pitchId: String, report: ValidationReport): Result<Unit> =
        activeFor(pitchId).saveAnalysis(pitchId, report)

    override suspend fun markFailed(pitchId: String, reason: String): Result<Unit> =
        activeFor(pitchId).markFailed(pitchId, reason)

    override suspend fun getPitchById(pitchId: String): Result<PitchBrief> =
        activeFor(pitchId).getPitchById(pitchId)

    override fun observePitch(pitchId: String): Flow<PitchBrief?> =
        activeFor(pitchId).observePitch(pitchId)

    override fun observeApprovedBriefs(): Flow<List<PitchBrief>> =
        demoModeConfig.isDemoMode.flatMapLatest { isDemo ->
            if (isDemo) demoRepository.observeApprovedBriefs() else liveRepository.observeApprovedBriefs()
        }

    override suspend fun approveBrief(pitchId: String, editedQuestions: List<String>): Result<Unit> =
        activeFor(pitchId).approveBrief(pitchId, editedQuestions)
}
