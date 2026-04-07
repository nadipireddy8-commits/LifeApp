package com.lifecare.app.services

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.os.Looper
import com.google.android.gms.location.*
import com.lifecare.app.data.LifecareDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ActivityMonitorService : Service() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var activityRecognitionClient: ActivityRecognitionClient
    private val database by lazy { LifecareDatabase.getDatabase(this) }

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        activityRecognitionClient = ActivityRecognition.getClient(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startActivityRecognition()
        return START_STICKY
    }

    private fun startActivityRecognition() {
        val request = ActivityRecognitionRequest.Builder(
            ActivityTransitionRequest(),
            5000
        ).build()

        val task = activityRecognitionClient.requestActivityUpdates(
            5000,
            request,
            PendingIntent.getService(this, 0, Intent(this, ActivityMonitorService::class.java), PendingIntent.FLAG_UPDATE_CURRENT)
        )

        task.addOnSuccessListener {
            // Started
        }.addOnFailureListener {
            // Handle error
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

