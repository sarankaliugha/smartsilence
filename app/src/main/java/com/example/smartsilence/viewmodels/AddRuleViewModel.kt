package com.example.smartsilence.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.smartsilence.data.AppDatabase
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.models.TimetableEntry
import com.example.smartsilence.repository.SilenceRuleRepository
import kotlinx.coroutines.launch

class AddRuleViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SilenceRuleRepository
    private val _rule = MutableLiveData(SilenceRule())
    val rule: LiveData<SilenceRule> = _rule
    
    private val _isSaving = MutableLiveData(false)
    val isSaving: LiveData<Boolean> = _isSaving
    
    private val _saveComplete = MutableLiveData<Boolean?>(null)
    val saveComplete: LiveData<Boolean?> = _saveComplete

    init {
        val dao = AppDatabase.getInstance(application).silenceRuleDao()
        repository = SilenceRuleRepository(dao)
    }

    fun setRule(rule: SilenceRule) {
        _rule.value = rule
    }
    
    fun getTimetable(ruleId: Int): LiveData<List<TimetableEntry>> {
        return repository.getTimetableForRule(ruleId)
    }

    fun updateDays(daysList: List<Int>) { 
        _rule.value = _rule.value?.apply { days = daysList.joinToString("") }
    }
    
    fun updateRingerMode(mode: Int) { _rule.value = _rule.value?.copy(ringerMode = mode) }
    fun updateRuleName(name: String) { _rule.value = _rule.value?.copy(ruleName = name) }

    fun updateLocation(lat: Double, lng: Double, address: String) {
        _rule.value = _rule.value?.copy(
            latitude = lat,
            longitude = lng,
            locationName = address
        )
    }

    fun updateTime(startH: Int, startM: Int, endH: Int, endM: Int) {
        _rule.value = _rule.value?.copy(
            startHour = startH,
            startMinute = startM,
            endHour = endH,
            endMinute = endM
        )
    }

    fun addTimetableEntry(entry: TimetableEntry) {
        viewModelScope.launch {
            repository.insertTimetableEntry(entry)
        }
    }

    fun deleteTimetableEntry(entry: TimetableEntry) {
        viewModelScope.launch {
            repository.deleteTimetableEntry(entry)
        }
    }

    fun saveRule() {
        viewModelScope.launch {
            _isSaving.value = true
            val currentRule = _rule.value ?: return@launch
            if (currentRule.id == 0) repository.insert(currentRule) else repository.update(currentRule)
            _saveComplete.value = true
            _isSaving.value = false
        }
    }
}
