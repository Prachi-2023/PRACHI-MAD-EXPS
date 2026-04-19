package com.example.madexp10

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ElderlyDao {
    @Query("SELECT * FROM elderly_table ORDER BY name ASC")
    fun getAllElderly(): LiveData<List<ElderlyPerson>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(elderly: ElderlyPerson)

    @Delete
    suspend fun delete(elderly: ElderlyPerson)
}