package com.example.smartsilence.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.smartsilence.data.AppDatabase
import com.example.smartsilence.service.SilenceScheduler
import kotlinx.coroutines.*

class BootReceiver : BroadcastReceiver() {

    private val coroutineScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d("BootReceiver", "Device booted - rescheduling rules")

            coroutineScope.launch {
                try {
                    val db = AppDatabase.getInstance(context)
                    val activeRules = db.silenceRuleDao().getActiveRulesSync()

                    if (activeRules.isNotEmpty()) {
                        SilenceScheduler.rescheduleAllRules(activeRules)
                        Log.d("BootReceiver", "Rescheduled ${activeRules.size} rules")
                    }
                } catch (e: Exception) {
                    Log.e("BootReceiver", "Error", e)
                }
            }
        }
    }
}