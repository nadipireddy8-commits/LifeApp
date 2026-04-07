package com.lifecare.app.utils

import android.content.Context
import androidx.work.*
import com.lifecare.app.data.LifecareDatabase
import com.lifecare.app.data.dao.GoalDao
import com.lifecare.app.worker.GoalReminderWorker
import java.util.concurrent.TimeUnit

class WorkManagerScheduler(private val context: Context) {
    
    fun scheduleDailyGoalReminders() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .build()

        val dailyWorkRequest = PeriodicWorkRequestBuilder<GoalReminderWorker>(1, TimeUnit.DAYS)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "goal_reminders",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyWorkRequest
        )
    }
}

