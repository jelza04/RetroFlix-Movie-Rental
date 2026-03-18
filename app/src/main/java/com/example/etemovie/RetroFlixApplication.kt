package com.example.etemovie

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.work.*
import com.example.etemovie.worker.RentalWorker
import java.util.concurrent.TimeUnit

class RetroFlixApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        scheduleRentalWorker()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                RentalWorker.CHANNEL_ID,
                RentalWorker.CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Reminders about your active movie rentals"
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun scheduleRentalWorker() {
        val constraints = Constraints.Builder()
            .build()

        val rentalWorkRequest = PeriodicWorkRequestBuilder<RentalWorker>(
            15, TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "rental_reminder_worker",
            ExistingPeriodicWorkPolicy.KEEP,
            rentalWorkRequest
        )
    }
}
