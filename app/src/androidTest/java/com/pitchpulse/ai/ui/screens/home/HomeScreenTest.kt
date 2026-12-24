package com.pitchpulse.ai.ui.screens.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.pitchpulse.ai.domain.model.SampleIdeas
import com.pitchpulse.ai.ui.theme.PitchPulseTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `home screen displays branding, sample chips, and validate CTA`() {
        var selectedSampleLabel = ""

        composeTestRule.setContent {
            PitchPulseTheme {
                HomeScreen(
                    uiState = HomeUiState(),
                    onPitchChanged = {},
                    onTargetCustomerChanged = {},
                    onSampleSelected = { selectedSampleLabel = it.label },
                    onToggleDemoMode = {},
                    onValidateClick = {},
                )
            }
        }

        composeTestRule.onNodeWithText("PitchPulse AI").assertIsDisplayed()
        composeTestRule.onNodeWithText("Validate My Idea").assertIsDisplayed()

        val firstSample = SampleIdeas.all.first()
        composeTestRule.onNodeWithText(firstSample.label).performClick()
        assertEquals(firstSample.label, selectedSampleLabel)
    }
}
