package com.example.madexp10

import androidx.lifecycle.LiveData

class ElderlyRepository(private val dao: ElderlyDao) {
    val allElderly: LiveData<List<ElderlyPerson>> = dao.getAllElderly()

    suspend fun insert(elderly: ElderlyPerson) {
        dao.insert(elderly)
    }

    suspend fun delete(elderly: ElderlyPerson) {
        dao.delete(elderly)
    }
}