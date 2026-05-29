// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import java.util.concurrent.Executors

@Database(entities = [DailyActivity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dailyActivityDao(): DailyActivityDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "myself_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                Executors.newSingleThreadExecutor().execute {
                    val dao = database.dailyActivityDao()

                    // PERHATIKAN BAGIAN INI: Bungkus datanya dengan listOf()
                    dao.insertAll(
                        listOf(
                            DailyActivity(title = "Riset Pengembangan IoT", description = "Melakukan kalibrasi sensor pH dan suhu untuk project Smart Bioreactor."),
                            DailyActivity(title = "Data Analysis", description = "Menyusun report logistik untuk sistem PT. Cahaya Trans Manunggal (CTM Trans)."),
                            DailyActivity(title = "Sertifikasi Profesional", description = "Mempersiapkan berkas untuk uji kompetensi BNSP Data Analyst.")
                        )
                    )
                }
            }
        }
    }
}