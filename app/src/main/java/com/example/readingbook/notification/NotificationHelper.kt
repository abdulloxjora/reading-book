package com.example.readingbook.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.readingbook.MainActivity
import com.example.readingbook.R

/**
 * Bildirishnomalarni yaratuvchi va yuboruvchi yordamchi obyekt.
 */
object NotificationHelper {

    private const val CHANNEL_ID = "reading_book_channel"
    private const val CHANNEL_NAME = "Reading Book Bildirishnomalari"
    private const val NOTIFICATION_ID = 1001

    /**
     * Notification kanalini yaratish (Android 8.0+ uchun majburiy).
     */
    private fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Yangi kitoblar va eslatmalar"
            }
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Kitob haqida bildirishnoma yuborish.
     */
    fun showBookNotification(context: Context) {
        createNotificationChannel(context)

        // Bildirishnomaga bosilganda - MainActivity ochilsin
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_book)
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(context.getString(R.string.notification_text))
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("Bugun kitob o'qish vaqti! Reading Book ilovasini ochib, qiziqarli kitoblardan birini tanlang va o'qishni boshlang. 📖")
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID, notification)
    }
}