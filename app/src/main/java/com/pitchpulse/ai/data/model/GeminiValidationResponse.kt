package com.pitchpulse.ai.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GeminiValidationResponse(
    @SerialName("problem_statement")
    val problemStatement: String = "",
    @SerialName("proposed_solution")
    val proposedSolution: String = "",
    @SerialName("target_customer_summary")
    val targetCustomerSummary: String = "",
    @SerialName("key_assumptions")
    val keyAssumptions: List<String> = emptyList(),
    @SerialName("biggest_risk")
    val biggestRisk: String = "",
    @SerialName("market_hypotheses")
    val marketHypotheses: String = "",
    @SerialName("interview_questions")
    val interviewQuestions: List<String> = emptyList(),
)
