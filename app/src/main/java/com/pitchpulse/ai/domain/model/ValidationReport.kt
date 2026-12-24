package com.pitchpulse.ai.domain.model

data class ValidationReport(
    val problemStatement: String,
    val proposedSolution: String,
    val targetCustomerSummary: String,
    val keyAssumptions: List<String>,
    val biggestRisk: String,
    val marketHypotheses: String,
    val interviewQuestions: List<String>,
)
