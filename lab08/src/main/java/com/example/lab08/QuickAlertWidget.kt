package com.example.lab08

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

class QuickAlertWidget : AppWidgetProvider() {

    companion object {
        const val ACTION_TRIGGER = "com.example.lab08.ACTION_TRIGGER"
        const val CHANNEL_ID = "quick_alert_channel"
        const val NOTIFICATION_ID = 2002

        // Also callable from the in-app button (MainActivity)
        fun postAlert(context: Context) {
            // API 26+: every notification needs a channel
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    CHANNEL_ID, "Quick Alerts", NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Alerts raised from the Quick Alert widget"
                }
                context.getSystemService(NotificationManager::class.java)
                    .createNotificationChannel(channel)
            }

            // API 33+ (Android 13): POST_NOTIFICATIONS is a runtime permission
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(
                    context, android.Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) return

            // Tap action: immutable PendingIntent opening MainActivity
            val tapIntent = Intent(context, MainActivity::class.java)
            val tapPending = PendingIntent.getActivity(
                context, 0, tapIntent, PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_alert)
                .setContentTitle("Quick Alert")
                .setContentText("Widget alert triggered successfully!")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(tapPending)
                .setAutoCancel(true)
                .build()

            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        }
    }

    // Build the RemoteViews and wire the button with an immutable PendingIntent
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_quick_alert)

            val intent = Intent(context, QuickAlertWidget::class.java).apply {
                action = ACTION_TRIGGER
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.btnTriggerAlert, pendingIntent)
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_TRIGGER) postAlert(context)
    }
}
