package com.pitchpulse.ai.util

data class PitchValidationErrors(
    val pitchError: String? = null,
    val customerError: String? = null,
) {
    val isValid: Boolean get() = pitchError == null && customerError == null
}

object InputValidator {
    private const val MIN_PITCH_LENGTH = 12
    private const val MIN_CUSTOMER_LENGTH = 3

    fun validate(pitch: String, targetCustomer: String): PitchValidationErrors {
        val trimmedPitch = pitch.trim()
        val trimmedCustomer = targetCustomer.trim()

        val pitchError = when {
            trimmedPitch.isEmpty() -> "Please describe your startup idea."
            trimmedPitch.length < MIN_PITCH_LENGTH -> "Please add a bit more detail (at least $MIN_PITCH_LENGTH characters)."
            else -> null
        }

        val customerError = when {
            trimmedCustomer.isEmpty() -> "Please specify your target customer."
            trimmedCustomer.length < MIN_CUSTOMER_LENGTH -> "Target customer must be at least $MIN_CUSTOMER_LENGTH characters."
            else -> null
        }

        return PitchValidationErrors(
            pitchError = pitchError,
            customerError = customerError,
        )
    }
}
