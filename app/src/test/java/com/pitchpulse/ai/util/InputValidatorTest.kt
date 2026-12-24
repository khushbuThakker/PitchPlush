package com.pitchpulse.ai.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InputValidatorTest {

    @Test
    fun `empty inputs return both validation errors`() {
        val result = InputValidator.validate("", "")
        assertFalse(result.isValid)
        assertNotNull(result.pitchError)
        assertNotNull(result.customerError)
    }

    @Test
    fun `too short pitch returns pitch error only`() {
        val result = InputValidator.validate("Short", "College students")
        assertFalse(result.isValid)
        assertNotNull(result.pitchError)
        assertNull(result.customerError)
    }

    @Test
    fun `valid pitch and target customer pass validation`() {
        val result = InputValidator.validate(
            pitch = "An AI study buddy that turns lecture slides into adaptive quizzes.",
            targetCustomer = "College STEM students",
        )
        assertTrue(result.isValid)
        assertNull(result.pitchError)
        assertNull(result.customerError)
        assertEquals(null, result.pitchError)
    }
}
