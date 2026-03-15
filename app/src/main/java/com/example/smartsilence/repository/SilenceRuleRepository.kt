package com.example.smartsilence.repository

import androidx.lifecycle.LiveData
import com.example.smartsilence.data.SilenceRuleDao
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.models.TimetableEntry
import com.example.smartsilence.service.SilenceScheduler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SilenceRuleRepository(private val ruleDao: SilenceRuleDao) {

    val allRules: LiveData<List<SilenceRule>> = ruleDao.getAllRules()

    suspend fun insert(rule: SilenceRule): Long {
        return withContext(Dispatchers.IO) {
            val id = ruleDao.insertRule(rule)
            rule.id = id.toInt()
            if (rule.isActive) {
                SilenceScheduler.scheduleRule(rule)
            }
            id
        }
    }

    suspend fun update(rule: SilenceRule) {
        withContext(Dispatchers.IO) {
            ruleDao.updateRule(rule)
            SilenceScheduler.cancelRule(rule.id)
            if (rule.isActive) {
                SilenceScheduler.scheduleRule(rule)
            }
        }
    }

    suspend fun delete(rule: SilenceRule) {
        withContext(Dispatchers.IO) {
            ruleDao.deleteRule(rule)
            SilenceScheduler.cancelRule(rule.id)
        }
    }

    suspend fun getActiveRules(): List<SilenceRule> {
        return withContext(Dispatchers.IO) {
            ruleDao.getActiveRulesSync()
        }
    }

    // Timetable operations
    fun getTimetableForRule(ruleId: Int): LiveData<List<TimetableEntry>> {
        return ruleDao.getTimetableForRule(ruleId)
    }

    suspend fun insertTimetableEntry(entry: TimetableEntry) {
        withContext(Dispatchers.IO) {
            ruleDao.insertTimetableEntry(entry)
        }
    }

    suspend fun deleteTimetableEntry(entry: TimetableEntry) {
        withContext(Dispatchers.IO) {
            ruleDao.deleteTimetableEntry(entry)
        }
    }
}
