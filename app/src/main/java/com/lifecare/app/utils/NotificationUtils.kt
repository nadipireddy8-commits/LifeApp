package com.lifecare.app.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import com.lifecare.app.services.NotificationService

object NotificationUtils {
    fun createChannels(context: Context) {
        val service = NotificationService(context)
        // Channels created in service
    }

    fun sendMotivation(context: Context, message: String) {
        val service = NotificationService(context)
        service.sendMotivation(message)
    }
}

