package com.skorovnavi.movie_library.managers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.skorovnavi.movie_library.R
import com.skorovnavi.movie_library.ui.MainActivity

class Receiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val channelIdentifier = "movies_updates_channel"

        val notificationManager = context.getSystemService(NotificationManager::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val movieChannel = NotificationChannel(
                channelIdentifier,
                "Уведомления о фильмах",
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(movieChannel)
        }

        val launchAppIntent = Intent(context, MainActivity::class.java)

        val launchPending = PendingIntent.getActivity(
            context,
            2,
            launchAppIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, channelIdentifier)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Свежий релиз уже в библиотеке!")
            .setContentText("Загляни и открой для себя новый фильм.")
            .setContentIntent(launchPending)
            .setAutoCancel(true)

        notificationManager.notify(3, builder.build())
    }
}