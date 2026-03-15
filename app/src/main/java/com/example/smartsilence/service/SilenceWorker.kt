package com.example.smartsilence.service

import android.content.Context
import android.media.AudioManager
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.smartsilence.data.AppDatabase
import kotlinx.coroutines.runBlocking
import java.util.Calendar

class SilenceWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        val action = inputData.getString("action") ?: ""
        val ruleId = inputData.getInt("rule_id", -1)
        val defaultRingerMode = inputData.getInt("ringer_mode", 0)

        if (action == "START") {
            checkAndSetRingerMode(ruleId, defaultRingerMode)
        } else {
            restoreRingerMode()
        }

        return Result.success()
    }

    private fun checkAndSetRingerMode(ruleId: Int, defaultMode: Int) {
        val am = applicationContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        val db = AppDatabase.getInstance(applicationContext)
        
        runBlocking {
            val timetable = db.silenceRuleDao().getTimetableForRuleSync(ruleId)
            val now = Calendar.getInstance()
            val currentHour = now.get(Calendar.HOUR_OF_DAY)
            val currentMinute = now.get(Calendar.MINUTE)
            val currentTimeInMinutes = currentHour * 60 + currentMinute

            // Check if current time falls into any timetable entry (e.g., class time)
            val activeEntry = timetable.find { entry ->
                val start = entry.startHour * 60 + entry.startMinute
                val end = entry.endHour * 60 + entry.endMinute
                currentTimeInMinutes in start until end
            }

            val targetMode = activeEntry?.ringerMode ?: defaultMode
            
            setRingerMode(am, targetMode)
            Log.d("SilenceWorker", "Setting mode to $targetMode for rule $ruleId (Entry: ${activeEntry?.entryName ?: "Default"})")
        }
    }

    private fun setRingerMode(am: AudioManager, mode: Int) {
        am.ringerMode = when (mode) {
            0 -> AudioManager.RINGER_MODE_SILENT
            1 -> AudioManager.RINGER_MODE_VIBRATE
            else -> AudioManager.RINGER_MODE_NORMAL
        }
    }

    private fun restoreRingerMode() {
        val am = applicationContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        am.ringerMode = AudioManager.RINGER_MODE_NORMAL
    }
}
