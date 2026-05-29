package com.fayyadazka.myselfapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_activity_table")
data class DailyActivity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String
)