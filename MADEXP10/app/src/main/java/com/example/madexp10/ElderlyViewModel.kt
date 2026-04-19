package com.example.madexp10

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ElderlyViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ElderlyRepository
    val allElderly: LiveData<List<ElderlyPerson>>

    init {
        val dao = AppDatabase.getDatabase(application).elderlyDao()
        repository = ElderlyRepository(dao)
        allElderly = repository.allElderly
    }

    fun insert(elderly: ElderlyPerson) = viewModelScope.launch { repository.insert(elderly) }
    fun delete(elderly: ElderlyPerson) = viewModelScope.launch { repository.delete(elderly) }
}