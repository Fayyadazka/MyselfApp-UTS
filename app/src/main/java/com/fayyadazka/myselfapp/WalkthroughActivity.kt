// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.fayyadazka.myselfapp.databinding.ActivityWalkthroughBinding

class WalkthroughActivity : AppCompatActivity() {

    // Menggunakan ViewBinding agar aman dan rapi
    private lateinit var binding: ActivityWalkthroughBinding
    private lateinit var adapter: WalkthroughAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWalkthroughBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()
        setupButtonAction()
    }

    private fun setupViewPager() {
        // Membuat 3 Data Dummy sesuai persona
        val walkthroughList = listOf(
            WalkthroughData(
                android.R.drawable.ic_menu_share, // Ikon bawaan sementara
                "Internet of Things",
                "Fokus pada integrasi hardware dan software, seperti pengembangan sistem otomatis."
            ),
            WalkthroughData(
                android.R.drawable.ic_menu_sort_by_size,
                "Data Analyst",
                "Menganalisis data menjadi informasi visual menggunakan Grafana dan PostgreSQL."
            ),
            WalkthroughData(
                android.R.drawable.ic_menu_myplaces,
                "Informatics Engineering",
                "Mahasiswa UNIKOM yang siap merancang solusi teknologi modern yang bermanfaat."
            )
        )

        // Menghubungkan data ke ViewPager
        adapter = WalkthroughAdapter(walkthroughList)
        binding.viewPager.adapter = adapter
    }

    private fun setupButtonAction() {
        binding.btnNext.setOnClickListener {
            // Cek apakah masih ada halaman berikutnya
            if (binding.viewPager.currentItem + 1 < adapter.itemCount) {
                // Geser ke halaman selanjutnya
                binding.viewPager.currentItem += 1
            } else {
                // Jika sudah di halaman terakhir (ke-3), pindah ke MainActivity (Menu Utama)
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Tutup Walkthrough agar tidak bisa di-back
            }
        }

        // Mengubah teks tombol saat mencapai slide terakhir
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == adapter.itemCount - 1) {
                    binding.btnNext.text = "Mulai Aplikasi"
                } else {
                    binding.btnNext.text = "Lanjut"
                }
            }
        })
    }
}