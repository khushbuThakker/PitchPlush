package com.pitchpulse.ai.util

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoModeConfig @Inject constructor() {
    private val _isDemoMode = MutableStateFlow(false)
    val isDemoMode: StateFlow<Boolean> = _isDemoMode.asStateFlow()

    fun toggle() {
        _isDemoMode.value = !_isDemoMode.value
    }

    fun setDemoMode(enabled: Boolean) {
        _isDemoMode.value = enabled
    }
}
