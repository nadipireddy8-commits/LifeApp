package com.lifecare.app.services

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import com.lifecare.app.data.LifecareDatabase
import com.lifecare.app.utils.ScoreCalculator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NotificationMonitorService : NotificationListenerService() {

    private val database by lazy { LifecareDatabase.getDatabase(this) }
    private val scoreCalculator = ScoreCalculator()

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        super.onNotificationPosted(sbn)
        sbn?.let { notification ->
            val packageName = notification.packageName
            val title = notification.notification.extras?.getString("android.title") ?: ""
            val text = notification.notification.extras?.getString("android.text") ?: ""
            
            Log.d("LifeCare", "Notification from $packageName: $title - $text")
            
            // Analyze notification content
            CoroutineScope(Dispatchers.IO).launch {
                val sentimentScore = scoreCalculator.analyzeSentiment(text)
                val activityType = scoreCalculator.detectActivity(packageName, title, text)
                
                // Log activity
                val log = LogEntity(
                    activity = activityType,
                    emotion = if (sentimentScore > 0) "Positive" else "Negative",
                    scoreImpact = sentimentScore,
                    source = "notification"
                )
                database.logDao().insertLog(log)
                
                // Send response notification if needed
                if (sentimentScore < 0) {
                    sendMotivationNotification("Hey, saw something sad. You're stronger than this! 💪")
                }
            }
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        super.onNotificationRemoved(sbn)
    }

    private fun sendMotivationNotification(message: String) {
        // TODO: Use NotificationService to send
        Log.d("LifeCare", "Motivation: $message")
    }

    companion object {
        const val TAG = "NotificationMonitorService"
    }
}

