package com.example.smartsilence.service

import android.content.Context
import androidx.work.*
import com.example.smartsilence.models.SilenceRule
import java.util.Calendar
import java.util.concurrent.TimeUnit

object SilenceScheduler {

    fun scheduleRule(rule: SilenceRule) {
        val context = com.example.smartsilence.SmartSilenceApp.instance.applicationContext
        for (dayIndex in 0..6) {
            if (rule.getDaysList()[dayIndex] == 1) {
                scheduleForDay(context, rule, dayIndex)
            }
        }
    }

    private fun scheduleForDay(context: Context, rule: SilenceRule, dayIndex: Int) {
        val calendarDay = when (dayIndex) {
            0 -> Calendar.MONDAY
            1 -> Calendar.TUESDAY
            2 -> Calendar.WEDNESDAY
            3 -> Calendar.THURSDAY
            4 -> Calendar.FRIDAY
            5 -> Calendar.SATURDAY
            6 -> Calendar.SUNDAY
            else -> Calendar.MONDAY
        }
        scheduleStart(context, rule, calendarDay)
        scheduleEnd(context, rule, calendarDay)
    }

    private fun scheduleStart(context: Context, rule: SilenceRule, dayOfWeek: Int) {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.DAY_OF_WEEK, dayOfWeek)
            set(Calendar.HOUR_OF_DAY, rule.startHour)
            set(Calendar.MINUTE, rule.startMinute)
        }
        if (calendar.timeInMillis <= System.currentTimeMillis()) calendar.add(Calendar.DAY_OF_YEAR, 7)
        val delay = calendar.timeInMillis - System.currentTimeMillis()

        val workRequest = OneTimeWorkRequestBuilder<SilenceWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(workDataOf("rule_id" to rule.id, "action" to "START", "ringer_mode" to rule.ringerMode))
            .addTag("rule_${rule.id}")
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork("start_${rule.id}_$dayOfWeek", ExistingWorkPolicy.REPLACE, workRequest)
    }

    private fun scheduleEnd(context: Context, rule: SilenceRule, dayOfWeek: Int) {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.DAY_OF_WEEK, dayOfWeek)
            set(Calendar.HOUR_OF_DAY, rule.endHour)
            set(Calendar.MINUTE, rule.endMinute)
        }
        if (calendar.timeInMillis <= System.currentTimeMillis()) calendar.add(Calendar.DAY_OF_YEAR, 7)
        val delay = calendar.timeInMillis - System.currentTimeMillis()

        val workRequest = OneTimeWorkRequestBuilder<SilenceWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(workDataOf("rule_id" to rule.id, "action" to "END", "ringer_mode" to rule.ringerMode))
            .addTag("rule_${rule.id}")
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork("end_${rule.id}_$dayOfWeek", ExistingWorkPolicy.REPLACE, workRequest)
    }

    fun cancelRule(ruleId: Int) {
        val context = com.example.smartsilence.SmartSilenceApp.instance.applicationContext
        WorkManager.getInstance(context).cancelAllWorkByTag("rule_$ruleId")
    }

    fun rescheduleAllRules(rules: List<SilenceRule>) {
        rules.forEach { rule ->
            cancelRule(rule.id)
            if (rule.isActive) scheduleRule(rule)
        }
    }
}