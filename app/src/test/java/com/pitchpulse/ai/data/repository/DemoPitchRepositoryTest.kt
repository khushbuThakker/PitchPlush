package com.pitchpulse.ai.data.repository

import com.pitchpulse.ai.domain.model.PitchStatus
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DemoPitchRepositoryTest {

    @Test
    fun `demo repository supports full submit analyze and approve lifecycle`() = runTest {
        val repo = DemoPitchRepository()

        val submitted = repo.submitPitch(
            pitch = "Smart inventory management for small retailers",
            targetCustomer = "Independent grocers",
        ).getOrThrow()

        assertEquals(PitchStatus.SUBMITTED, submitted.status)
        assertTrue(submitted.id.startsWith("demo-"))

        val report = repo.analyzePitch(
            pitchId = submitted.id,
            pitch = submitted.pitch,
            targetCustomer = submitted.targetCustomer,
        ).getOrThrow()
        assertEquals(5, report.interviewQuestions.size)

        repo.saveAnalysis(submitted.id, report).getOrThrow()
        val completed = repo.observePitch(submitted.id).first()
        assertEquals(PitchStatus.COMPLETED, completed?.status)

        val editedQuestions = listOf("Edited Q1?", "Edited Q2?")
        repo.approveBrief(submitted.id, editedQuestions).getOrThrow()

        val approved = repo.getPitchById(submitted.id).getOrThrow()
        assertTrue(approved.approved)
        assertEquals(PitchStatus.APPROVED, approved.status)
        assertEquals(editedQuestions, approved.interviewQuestions)
    }
}
