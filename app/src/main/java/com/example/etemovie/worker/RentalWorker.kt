package com.example.etemovie.worker

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.etemovie.MainActivity
import com.example.etemovie.R
import com.example.etemovie.data.local.RetroFlixDatabase
import kotlinx.coroutines.flow.first

class RentalWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val db = RetroFlixDatabase.getDatabase(context)
            val rentals = db.rentalDao().getAllRentals().first()

            if (rentals.isNotEmpty()) {
                showNotification(context, rentals.size)
            }

            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }

    companion object {
        const val CHANNEL_ID = "rental_channel"
        const val CHANNEL_NAME = "Rental Reminders"
        const val NOTIFICATION_ID = 1001

        fun showNotification(context: Context, count: Int) {
            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            val pendingIntent = PendingIntent.getActivity(
                context, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("RetroFlix 🎬")
                .setContentText("You have $count active movie rental${if (count > 1) "s" else ""}!")
                .setStyle(
                    NotificationCompat.BigTextStyle()
                        .bigText("You have $count active movie rental${if (count > 1) "s" else ""}! Tap to manage your cart.")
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
}
