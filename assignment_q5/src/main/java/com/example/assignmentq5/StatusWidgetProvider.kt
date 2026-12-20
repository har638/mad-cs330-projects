package com.example.assignmentq5

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

class StatusWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_ALERT = "com.example.assignmentq5.ACTION_ALERT"
        const val CHANNEL_ID = "status_channel"
        const val NOTIFICATION_ID = 1001
    }

    // Called every time the widget is placed / updated: build the RemoteViews UI
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_status)

            // Tap on the widget button -> broadcast back to this provider
            val alertIntent = Intent(context, StatusWidgetProvider::class.java).apply {
                action = ACTION_ALERT
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context, 0, alertIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.btnWidgetAlert, pendingIntent)
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    // Receives the button's broadcast and posts the notification
    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_ALERT) postStatusNotification(context)
    }

    private fun postStatusNotification(context: Context) {
        createNotificationChannel(context)                       // API 26+

        // API 33+ (Android 13): POST_NOTIFICATIONS is a runtime permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context, android.Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return   // MainActivity requests it at startup
        }

        // Tap action: immutable PendingIntent opening MainActivity
        val tapIntent = Intent(context, MainActivity::class.java)
        val tapPendingIntent = PendingIntent.getActivity(
            context, 0, tapIntent, PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Campus Status Alert")
            .setContentText("Tap to view today's class schedule")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(tapPendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
    }

    private fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID, "Campus Status", NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Status alerts raised from the home-screen widget"
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}
