package com.pitchpulse.ai.domain.model

data class PitchBrief(
    val id: String = "",
    val pitch: String = "",
    val targetCustomer: String = "",
    val status: PitchStatus = PitchStatus.SUBMITTED,
    val problem: String = "",
    val solution: String = "",
    val assumptions: List<String> = emptyList(),
    val biggestRisk: String = "",
    val competitorSummary: String = "",
    val interviewQuestions: List<String> = emptyList(),
    val approved: Boolean = false,
    val createdAtMillis: Long = 0L,
)
