package com.lifecare.app.utils

class ScoreCalculator {
    
    fun calculateDailyScore(logs: List<LogEntity>): Int {
        return logs.sumOf { it.scoreImpact }.coerceIn(0, 100)
    }

    fun detectActivity(packageName: String, title: String, text: String): String {
        return when (packageName) {
            "com.whatsapp", "com.instagram.android" -> "social"
            "com.google.android.apps.maps" -> "walking"
            "com.android.dialer" -> "call"
            else -> "other"
        }
    }

    // Placeholder - use Gemini in real
    fun analyzeSentiment(text: String): Int {
        val positiveWords = listOf("good", "happy", "great", "love")
        val negativeWords = listOf("sad", "bad", "hate", "stress")
        
        val posScore = positiveWords.count { text.lowercase().contains(it) }.times(5)
        val negScore = negativeWords.count { text.lowercase().contains(it) }.times(-3)
        
        return (posScore + negScore).coerceIn(-20, 20)
    }
}

