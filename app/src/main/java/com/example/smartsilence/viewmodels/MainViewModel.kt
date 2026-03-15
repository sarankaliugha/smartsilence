package com.example.smartsilence.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.smartsilence.data.AppDatabase
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.repository.SilenceRuleRepository
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SilenceRuleRepository
    val allRules: LiveData<List<SilenceRule>>

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        val dao = AppDatabase.getInstance(application).silenceRuleDao()
        repository = SilenceRuleRepository(dao)
        allRules = repository.allRules
    }

    fun deleteRule(rule: SilenceRule) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.delete(rule)
            _isLoading.value = false
        }
    }

    fun toggleRuleStatus(rule: SilenceRule) {
        viewModelScope.launch {
            _isLoading.value = true
            val updatedRule = rule.copy(isActive = !rule.isActive)
            repository.update(updatedRule)
            _isLoading.value = false
        }
    }
}