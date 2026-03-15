package com.example.smartsilence

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class SmartSilenceApp : Application() {

    companion object {
        lateinit var instance: SmartSilenceApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "silence_channel",
                "Silence Service",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Background service for silence rules"
            }

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}