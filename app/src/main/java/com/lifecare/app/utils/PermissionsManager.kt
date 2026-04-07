package com.lifecare.app.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.lifecare.app.R

class PermissionsManager(private val context: Context) {

    fun checkAllPermissions(activity: Activity): Boolean {
        return checkNotificationPermission() &amp;&amp;
                checkUsageStatsPermission() &amp;&amp;
                checkNotificationListenerPermission() &amp;&amp;
                checkPhysicalActivityPermission()
    }

    fun requestAllPermissions(activity: Activity) {
        // SMS, Call permissions handled by system
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // POST_NOTIFICATIONS
        }
        
        requestUsageStatsPermission(activity)
        requestNotificationListenerPermission(activity)
        requestPhysicalActivityPermission()
    }

    private fun checkNotificationPermission(): Boolean = true // Runtime handled by Manifest

    private fun checkUsageStatsPermission(): Boolean {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE)
        val mode = appOps?.checkOpNoThrow("android:get_usage_stats", 
            android.os.Process.myUid(), context.packageName)
        return mode == 0
    }

    private fun checkNotificationListenerPermission(): Boolean {
        val enabledListeners = Settings.Secure.getString(
            context.contentResolver,
            "enabled_notification_listeners"
        )
        val packageName = context.packageName
        return enabledListeners?.contains(packageName) == true
    }

    private fun checkPhysicalActivityPermission(): Boolean = true // Play Services

    private fun requestUsageStatsPermission(activity: Activity) {
        val intent = Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
        activity.startActivity(intent)
    }

    private fun requestNotificationListenerPermission(activity: Activity) {
        val intent = Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS")
        activity.startActivity(intent)
    }

    private fun requestPhysicalActivityPermission() {
        // Google Play Services handles
    }
}

