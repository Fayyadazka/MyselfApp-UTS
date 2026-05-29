// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Membuat delay 3 detik (3000 milliseconds) sebelum pindah halaman
        Handler(Looper.getMainLooper()).postDelayed({
            // Berpindah dari SplashActivity ke WalkthroughActivity
            val intent = Intent(this, WalkthroughActivity::class.java)
            startActivity(intent)

            // Menutup SplashActivity agar tidak bisa di-back
            finish()
        }, 3000)
    }
}