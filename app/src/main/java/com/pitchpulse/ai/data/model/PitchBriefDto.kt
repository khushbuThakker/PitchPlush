package com.pitchpulse.ai.data.model

import com.google.firebase.Timestamp
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.PitchStatus

data class PitchBriefDto(
    val id: String = "",
    val pitch: String = "",
    val targetCustomer: String = "",
    val status: String = PitchStatus.SUBMITTED.value,
    val problem: String = "",
    val solution: String = "",
    val assumptions: List<String> = emptyList(),
    val biggestRisk: String = "",
    val competitorSummary: String = "",
    val interviewQuestions: List<String> = emptyList(),
    val approved: Boolean = false,
    val createdAt: Timestamp = Timestamp.now(),
) {
    fun toDomain(): PitchBrief = PitchBrief(
        id = id,
        pitch = pitch,
        targetCustomer = targetCustomer,
        status = PitchStatus.fromString(status),
        problem = problem,
        solution = solution,
        assumptions = assumptions,
        biggestRisk = biggestRisk,
        competitorSummary = competitorSummary,
        interviewQuestions = interviewQuestions,
        approved = approved,
        createdAtMillis = createdAt.toDate().time,
    )
}
