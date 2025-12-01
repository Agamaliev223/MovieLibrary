package com.skorovnavi.movie_library.managers

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.skorovnavi.movie_library.domain.model.UserProfile
import com.skorovnavi.movie_library.domain.repository.AlarmPlanner
import java.util.Calendar

class AlarmPlannerImpl(private val appContext: Context): AlarmPlanner {

    override fun setReminder(profile: UserProfile) {
        val notificationTime = profile.notificationTime

        val (hoursStr, minutesStr) = notificationTime.split(":")
        val hours = hoursStr.toInt()
        val minutes = minutesStr.toInt()

        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hours)
            set(Calendar.MINUTE, minutes)
        }

        if (target.timeInMillis <= System.currentTimeMillis()) {
            target.add(Calendar.DATE, 1)
        }

        val triggerAt = target.timeInMillis

        val broadcastIntent = Intent(appContext, Receiver::class.java)

        val pending = PendingIntent.getBroadcast(
            appContext,
            1,
            broadcastIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val alarmService = appContext.getSystemService(AlarmManager::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            !alarmService.canScheduleExactAlarms()
        ) {
            return
        }

        alarmService.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerAt,
            pending
        )
    }
}