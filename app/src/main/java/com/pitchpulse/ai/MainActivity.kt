package com.pitchpulse.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pitchpulse.ai.ui.navigation.PitchPulseNavGraph
import com.pitchpulse.ai.ui.theme.PitchPulseTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PitchPulseTheme {
                PitchPulseNavGraph()
            }
        }
    }
}
