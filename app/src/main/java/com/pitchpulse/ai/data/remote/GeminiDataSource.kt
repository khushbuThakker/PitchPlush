package com.pitchpulse.ai.data.remote

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import com.pitchpulse.ai.domain.model.ValidationReport
import com.pitchpulse.ai.util.ValidationReportParser
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiDataSource @Inject constructor() {

    private val responseSchema = Schema.obj(
        mapOf(
            "problem_statement" to Schema.string(),
            "proposed_solution" to Schema.string(),
            "target_customer_summary" to Schema.string(),
            "key_assumptions" to Schema.array(Schema.string()),
            "biggest_risk" to Schema.string(),
            "market_hypotheses" to Schema.string(),
            "interview_questions" to Schema.array(Schema.string()),
        ),
    )

    private val generativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = this@GeminiDataSource.responseSchema
                temperature = 0.4f
            },
        )
    }

    suspend fun analyzePitch(
        pitch: String,
        targetCustomer: String,
    ): Result<ValidationReport> {
        val prompt = buildValidationPrompt(pitch = pitch, targetCustomer = targetCustomer)
        return runCatching {
            val response = generativeModel.generateContent(prompt)
            ValidationReportParser.parseAndValidate(response.text).getOrThrow()
        }
    }

    companion object {
        const val MODEL_NAME = "gemini-3.5-flash-lite"

        fun buildValidationPrompt(pitch: String, targetCustomer: String): String = """
            You are an experienced startup mentor and customer discovery coach.
            Analyze the following early-stage startup idea and return a structured JSON validation report.

            Startup Idea:
            "$pitch"

            Intended Target Customer:
            "$targetCustomer"

            Instructions:
            1. problem_statement: Clearly state the core customer problem being addressed (2-3 concise sentences).
            2. proposed_solution: Summarize the proposed solution and how it addresses the problem (2-3 concise sentences).
            3. target_customer_summary: Refine the target customer profile, context, and primary workflow pain.
            4. key_assumptions: Provide 3 to 5 critical business, product, or adoption assumptions that must be tested.
            5. biggest_risk: Identify the single biggest business, adoption, or distribution risk.
            6. market_hypotheses: Suggest preliminary market alternatives or hypotheses (e.g., manual workflows, spreadsheets, generic tools). Do NOT invent factual competitor statistics, funding numbers, or claim verified market research.
            7. interview_questions: Generate EXACTLY 5 non-leading customer discovery interview questions following The Mom Test principles:
               - Ask about actual past experiences and specific recent events.
               - Focus on current behavior and existing workarounds.
               - NEVER ask hypothetical questions ("Would you use...", "Would you pay...").
               - NEVER pitch the product or ask leading questions.
        """.trimIndent()
    }
}
