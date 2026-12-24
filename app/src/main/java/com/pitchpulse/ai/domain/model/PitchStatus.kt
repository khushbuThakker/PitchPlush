package com.pitchpulse.ai.domain.model

enum class PitchStatus(val value: String) {
    SUBMITTED("SUBMITTED"),
    ANALYZING("ANALYZING"),
    COMPLETED("COMPLETED"),
    APPROVED("APPROVED"),
    FAILED("FAILED");

    companion object {
        fun fromString(raw: String): PitchStatus =
            entries.firstOrNull { it.value.equals(raw, ignoreCase = true) } ?: SUBMITTED
    }
}
