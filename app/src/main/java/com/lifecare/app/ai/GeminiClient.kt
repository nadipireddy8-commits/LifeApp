package com.lifecare.app.ai

import android.content.Context
import com.google.ai.client.generativeai.GenerativeModel
import com.lifecare.app.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiClient(context: Context) {
    private val model: GenerativeModel

    init {
        val apiKey = context.getString(R.string.gemini_api_key)
        if (apiKey.contains("<!--")) {
            throw IllegalStateException("Please add your Gemini API key to strings.xml")
        }
        model = GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = apiKey
        )
    }

    suspend fun chat(message: String): String = withContext(Dispatchers.IO) {
        try {
            val prompt = """
You are LifeCare AI, a caring personal assistant. Respond with empathy, motivation, and positivity. 
Analyze the context and provide helpful suggestions, appreciation, or encouragement.

User: $message

Response:"""

            val response = model.generateContent(prompt)
            response.text ?: "Great to hear from you! How can I support you today? 😊"
        } catch (e: Exception) {
            "I'm here for you! Connection issue, but your effort is amazing! 💙"
        }
    }

    suspend fun analyzeText(text: String): Int = withContext(Dispatchers.IO) {
        val prompt = """
Analyze sentiment of this text for happiness score impact (-20 to +20):
$text

Score only as number:"""

        try {
            val response = model.generateContent(prompt)
            response.text?.toIntOrNull() ?: 0
        } catch (e: Exception) {
            0
        }
    }

    suspend fun detectActivity(packageName: String, title: String, text: String): String = withContext(Dispatchers.IO) {
        val prompt = """
Detect main activity from app notification:
Package: $packageName
Title: $title
Text: $text

Respond with one word: walking, running, social, work, eating, gaming, other
"""

        try {
            val response = model.generateContent(prompt)
            response.text?.trim()?.lowercase() ?: "other"
        } catch (e: Exception) {
            "other"
        }
    }
}

