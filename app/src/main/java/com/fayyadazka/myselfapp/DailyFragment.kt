// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.fayyadazka.myselfapp.data.AppDatabase
import com.fayyadazka.myselfapp.data.DailyActivity
import com.fayyadazka.myselfapp.databinding.FragmentDailyBinding
import java.util.concurrent.Executors

class DailyFragment : Fragment() {

    private var _binding: FragmentDailyBinding? = null
    private val binding get() = _binding!!

    private lateinit var dailyAdapter: DailyAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDailyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupFriendRecyclerView()
        setupDailyRecyclerView()
        loadDailyDataFromDatabase()
    }

    private fun setupFriendRecyclerView() {
        // Data Dummy Teman
        val friendList = listOf(
            FriendData("Rangga", android.R.drawable.ic_menu_camera),
            FriendData("Bima", android.R.drawable.ic_menu_mapmode),
            FriendData("Burhan", android.R.drawable.ic_menu_call),
            FriendData("Dimas", android.R.drawable.ic_menu_agenda),
            FriendData("Tole", android.R.drawable.ic_menu_gallery)
        )
        val friendAdapter = FriendAdapter(friendList)

        // Atur agar menyamping (Horizontal)
        binding.rvFriends.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvFriends.adapter = friendAdapter
    }

    private fun setupDailyRecyclerView() {
        // PERBAIKAN: Menambahkan <DailyActivity> secara eksplisit
        dailyAdapter = DailyAdapter(emptyList<DailyActivity>())

        // Atur agar ke bawah (Vertical)
        binding.rvDaily.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDaily.adapter = dailyAdapter
    }

    private fun loadDailyDataFromDatabase() {
        // Mengambil data dari Room Database di jalur latar belakang (Background Thread)
        Executors.newSingleThreadExecutor().execute {
            val db = AppDatabase.getDatabase(requireContext())
            val activitiesFromDb = db.dailyActivityDao().getAllActivities()

            // Setelah data didapat, lempar kembali ke layar utama (UI Thread)
            Handler(Looper.getMainLooper()).post {
                dailyAdapter.updateData(activitiesFromDb)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}