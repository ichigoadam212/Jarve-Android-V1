package com.ichigoadam.jarvis.core

sealed interface JarvisIntent {
    data class OpenApp(val packageName: String, val label: String) : JarvisIntent
    data object Unknown : JarvisIntent
}

interface IntentRecognizer {
    fun recognize(text: String): JarvisIntent
}

interface AppLauncher {
    fun open(intent: JarvisIntent.OpenApp): CommandResult
}
