package com.pitchpulse.ai.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidationReportParserTest {

    @Test
    fun `valid structured JSON parses into ValidationReport`() {
        val json = """
            {
              "problem_statement": "Small grocers lose margin to stockouts and spoilage.",
              "proposed_solution": "Mobile POS-connected reorder alerts.",
              "target_customer_summary": "Independent grocers with 1-3 stores.",
              "key_assumptions": ["POS data is clean", "Owners trust alerts"],
              "biggest_risk": "Messy SKU data causes inaccurate forecasts.",
              "market_hypotheses": "Preliminary alternatives include spreadsheets and manual counts.",
              "interview_questions": [
                "Walk me through the last time you ran out of a top-selling item.",
                "How did you decide what to order last week?",
                "What spreadsheets or tools do you use today?",
                "How much time did you spend counting shelves last week?",
                "Have you tried an inventory app before and stopped using it?"
              ]
            }
        """.trimIndent()

        val result = ValidationReportParser.parseAndValidate(json)
        assertTrue(result.isSuccess)
        val report = result.getOrThrow()
        assertEquals(2, report.keyAssumptions.size)
        assertEquals(5, report.interviewQuestions.size)
    }

    @Test
    fun `markdown fenced JSON is stripped and parsed`() {
        val fenced = """
            ```json
            {
              "problem_statement": "Problem",
              "proposed_solution": "Solution",
              "target_customer_summary": "Customers",
              "key_assumptions": ["Assumption 1"],
              "biggest_risk": "Distribution risk",
              "market_hypotheses": "Manual spreadsheets",
              "interview_questions": ["Q1?", "Q2?", "Q3?", "Q4?", "Q5?"]
            }
            ```
        """.trimIndent()

        val result = ValidationReportParser.parseAndValidate(fenced)
        assertTrue(result.isSuccess)
    }

    @Test
    fun `malformed JSON returns failure`() {
        val result = ValidationReportParser.parseAndValidate("{not valid json")
        assertTrue(result.isFailure)
    }

    @Test
    fun `wrong interview question count returns failure`() {
        val json = """
            {
              "problem_statement": "Problem",
              "proposed_solution": "Solution",
              "target_customer_summary": "Customers",
              "key_assumptions": ["Assumption 1"],
              "biggest_risk": "Risk",
              "market_hypotheses": "Alternatives",
              "interview_questions": ["Q1?", "Q2?"]
            }
        """.trimIndent()

        val result = ValidationReportParser.parseAndValidate(json)
        assertTrue(result.isFailure)
    }
}
