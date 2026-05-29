// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DailyActivityDao {
    @Insert
    fun insertAll(activities: List<DailyActivity>)

    @Query("SELECT * FROM daily_activity_table")
    fun getAllActivities(): List<DailyActivity>
}