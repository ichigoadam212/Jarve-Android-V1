package com.ichigoadam.jarvis.voice

class WakeWordDetector(
    private val wakeWord: String = "jarvis"
) {
    private val wakeWordRegex = Regex(
        "(?i)(?<![\\p{L}\\p{N}])(?:${Regex.escape(wakeWord)}|jarvis|جارفيس|جارفس)(?![\\p{L}\\p{N}])"
    )

    fun isWakeWord(text: String): Boolean = wakeWordRegex.containsMatchIn(normalize(text))

    fun removeWakeWord(text: String): String = normalize(text)
        .replace(wakeWordRegex, " ")
        .replace(Regex("\\s+"), " ")
        .trim()

    private fun normalize(text: String): String = text
        .lowercase()
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .replace("ـ", "")
        .trim()
}
