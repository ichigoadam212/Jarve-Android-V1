package com.ichigoadam.jarvis.core

/** Rule-based recognition for the supported built-in app shortcuts. */
class RuleIntentRecognizer : IntentRecognizer {

    private data class AppAlias(
        val packageName: String,
        val label: String,
        val aliases: Set<String>
    )

    private val apps = listOf(
        AppAlias(
            packageName = "com.whatsapp",
            label = "واتساب",
            aliases = setOf("whatsapp", "واتساب", "الواتساب", "واتس", "الواتس", "واتس اب", "وتساب")
        ),
        AppAlias(
            packageName = "com.instagram.android",
            label = "إنستجرام",
            aliases = setOf("instagram", "انستجرام", "انستغرام", "إنستجرام", "إنستغرام", "انستا", "الانستا")
        ),
        AppAlias(
            packageName = "com.facebook.katana",
            label = "فيسبوك",
            aliases = setOf("facebook", "فيسبوك", "الفيسبوك", "فيس بوك", "فيس", "الفيس")
        )
    )

    private val commandPrefixes = listOf(
        "افتحلي", "افتح", "شغللي", "شغل", "شغلي",
        "open", "launch", "start", "run"
    )

    override fun recognize(text: String): JarvisIntent {
        val normalized = normalize(text)
        if (normalized.isBlank()) return JarvisIntent.Unknown

        val command = commandPrefixes.firstNotNullOfOrNull { prefix ->
            if (normalized == prefix) null
            else if (normalized.startsWith("$prefix ")) {
                normalized.removePrefix(prefix).trim()
            } else null
        } ?: return JarvisIntent.Unknown

        val app = apps.firstOrNull { candidate ->
            candidate.aliases.any { alias -> normalize(alias) == command }
        } ?: return JarvisIntent.Unknown

        return JarvisIntent.OpenApp(
            packageName = app.packageName,
            label = app.label
        )
    }

    private fun normalize(value: String): String = value
        .lowercase()
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .replace("ـ", "")
        .replace(Regex("[أإآ]"), "ا")
        .replace(Regex("\\s+"), " ")
        .trim()
}