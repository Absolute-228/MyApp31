package com.example.myapplication31

import android.Manifest
import android.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

object NotificationHelper{
    fun onCreateNotificationChannels(context: Context){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                "simple_channel",
                "Простые уведомления",
                NotificationManager.IMPORTANCE_DEFAULT
            )

            val important = NotificationChannel(
                "important_channel",
                "Важные уведомления",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Уведомление с высоким приоритетом"
                enableLights(true)
                enableVibration(true)
            }

            val silent = NotificationChannel(
                "silent_channel",
                "Уведомления без звука",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Беззвучное уведомление"
                setSound(null,null)
            }

            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
            manager.createNotificationChannel(important)
            manager.createNotificationChannel(silent)
        }
    }
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showSimpleNotification(context: Context){
        val notification = NotificationCompat.Builder(
            context,
            "simple_channel"
        )
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Заголовок уведомления")
            .setContentText("Текст уведомления")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        NotificationManagerCompat.from(context)
            .notify(1001,notification)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showNotificationWithIntent(context: Context){
        val intent = Intent(context, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context,"simple_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Открыть приложение")
            .setContentText("Нажми и откроеться приложение")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(2,notification)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showNotificationWithCommand(context: Context){
        val intent = Intent(context, CommandReceiver::class.java).apply {
            putExtra("command","hi from notification")
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context,"simple_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Уведомление с командой")
            .setContentText("Нажми кнопку выполнить")
            .addAction(
                R.drawable.ic_input_add,
                "Выполнить",
                pendingIntent
            )
            .build()

        NotificationManagerCompat.from(context)
            .notify(3,notification)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showImportantNotification(context: Context){
        val notification = NotificationCompat.Builder(context,"important_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Уведомление важное")
            .setContentText("Это уведомление высокого приоритета")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        NotificationManagerCompat.from(context)
            .notify(4,notification)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showSilentNotification(context: Context){
        val notification = NotificationCompat.Builder(context,"silent_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Тихое уведомление")
            .setContentText("Звука нет")
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()

        NotificationManagerCompat.from(context)
            .notify(5,notification)
    }
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showBlockScreenNotification(context: Context){
        val notification = NotificationCompat.Builder(context,"important_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Важное уведомление")
            .setContentText("Видно на экране блокировки")
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()

        NotificationManagerCompat.from(context)
            .notify(6,notification)
    }
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showNotificationRusol(context: Context){
        val notification = NotificationCompat.Builder(context,"important_channel")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setContentTitle("Русол")
            .setContentText("Хочу 5")
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()

        NotificationManagerCompat.from(context)
            .notify(7,notification)
    }

}