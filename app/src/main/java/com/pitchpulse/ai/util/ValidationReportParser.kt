package com.pitchpulse.ai.util

import com.pitchpulse.ai.data.model.GeminiValidationResponse
import com.pitchpulse.ai.domain.model.ValidationReport
import kotlinx.serialization.json.Json

object ValidationReportParser {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    fun parseAndValidate(rawText: String?): Result<ValidationReport> {
        if (rawText.isNullOrBlank()) {
            return Result.failure(IllegalStateException("Gemini returned an empty response."))
        }

        val cleanedJson = stripMarkdownFences(rawText)
        val parsed = runCatching {
            json.decodeFromString<GeminiValidationResponse>(cleanedJson)
        }.getOrElse { error ->
            return Result.failure(
                IllegalStateException("Malformed AI JSON response: ${error.message}", error),
            )
        }

        val problem = parsed.problemStatement.trim()
        val solution = parsed.proposedSolution.trim()
        val customer = parsed.targetCustomerSummary.trim()
        val risk = parsed.biggestRisk.trim()
        val market = parsed.marketHypotheses.trim()
        val assumptions = parsed.keyAssumptions.map { it.trim() }.filter { it.isNotEmpty() }
        val questions = parsed.interviewQuestions.map { it.trim() }.filter { it.isNotEmpty() }

        if (problem.isEmpty() || solution.isEmpty() || customer.isEmpty() || risk.isEmpty() || market.isEmpty()) {
            return Result.failure(
                IllegalStateException("AI response is missing one or more required validation sections."),
            )
        }
        if (assumptions.isEmpty()) {
            return Result.failure(
                IllegalStateException("AI response must include at least one business assumption."),
            )
        }
        if (questions.size != 5) {
            return Result.failure(
                IllegalStateException("AI response must contain exactly 5 interview questions, but got ${questions.size}."),
            )
        }

        return Result.success(
            ValidationReport(
                problemStatement = problem,
                proposedSolution = solution,
                targetCustomerSummary = customer,
                keyAssumptions = assumptions,
                biggestRisk = risk,
                marketHypotheses = market,
                interviewQuestions = questions,
            ),
        )
    }

    private fun stripMarkdownFences(input: String): String {
        val trimmed = input.trim()
        if (!trimmed.startsWith("```")) return trimmed
        return trimmed
            .removePrefix("```json")
            .removePrefix("```")
            .removeSuffix("```")
            .trim()
    }
}
