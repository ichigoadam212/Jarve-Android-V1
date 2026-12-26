package com.ichigoadam.jarvis.voice

class WakeWordDetector(
    private val wakeWord: String = "jarvis"
) {
    private val wakeWordRegex = Regex(
        "(?i)(?<![\\p{L}\\p{N}])(?:يا\\s+)?(?:${Regex.escape(wakeWord)}|jarvis|جارفيس|جارفس)(?![\\p{L}\\p{N}])"
    )

    fun isWakeWord(text: String): Boolean = wakeWordRegex.containsMatchIn(normalize(text))

    fun removeWakeWord(text: String): String = clean(text)
        .replace(wakeWordRegex, " ")
        .replace(Regex("\\s+"), " ")
        .trim()

    private fun normalize(text: String): String = clean(text).lowercase()

    // Keeps letter case so dictated reply text is not altered.
    private fun clean(text: String): String = text
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .replace("ـ", "")
        .trim()
}