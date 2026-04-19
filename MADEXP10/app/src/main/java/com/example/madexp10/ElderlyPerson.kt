package com.example.madexp10
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "elderly_table")
data class ElderlyPerson(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: Int,
    val condition: String,
    val medication: String,
    val notes: String
)