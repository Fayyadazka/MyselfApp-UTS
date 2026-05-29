// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.fayyadazka.myselfapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Halaman yang pertama kali muncul saat MainActivity dibuka
        replaceFragment(HomeFragment())

        // Mengatur aksi ketika menu bawah diklik
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment()) // Membuka Home
                    true
                }
                R.id.nav_daily -> {
                    replaceFragment(DailyFragment())
                    true
                }
                R.id.nav_gallery -> {
                    replaceFragment(GalleryFragment())
                    true
                }
                R.id.nav_media -> {
                    replaceFragment(MediaFragment())
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    // Fungsi untuk menukar halaman di tengah layar (frame_container)
    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragment_container, fragment)
        fragmentTransaction.commit()
    }
}