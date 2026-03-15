package com.example.smartsilence.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.models.TimetableEntry

@Dao
interface SilenceRuleDao {

    @Query("SELECT * FROM silence_rules ORDER BY id DESC")
    fun getAllRules(): LiveData<List<SilenceRule>>

    @Query("SELECT * FROM silence_rules WHERE isActive = 1")
    fun getActiveRules(): LiveData<List<SilenceRule>>

    @Query("SELECT * FROM silence_rules WHERE id = :id")
    suspend fun getRuleById(id: Int): SilenceRule?

    @Insert
    suspend fun insertRule(rule: SilenceRule): Long

    @Update
    suspend fun updateRule(rule: SilenceRule)

    @Delete
    suspend fun deleteRule(rule: SilenceRule)

    @Query("SELECT * FROM silence_rules WHERE isActive = 1")
    suspend fun getActiveRulesSync(): List<SilenceRule>

    @Insert
    suspend fun insertTimetableEntry(entry: TimetableEntry)

    @Update
    suspend fun updateTimetableEntry(entry: TimetableEntry)

    @Delete
    suspend fun deleteTimetableEntry(entry: TimetableEntry)

    @Query("SELECT * FROM timetable_entries WHERE ruleId = :ruleId ORDER BY startHour, startMinute")
    fun getTimetableForRule(ruleId: Int): LiveData<List<TimetableEntry>>

    @Query("SELECT * FROM timetable_entries WHERE ruleId = :ruleId ORDER BY startHour, startMinute")
    suspend fun getTimetableForRuleSync(ruleId: Int): List<TimetableEntry>
}
