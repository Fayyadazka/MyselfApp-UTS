// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.MediaController
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.fayyadazka.myselfapp.databinding.FragmentMediaBinding

class MediaFragment : Fragment() {

    private var _binding: FragmentMediaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMediaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup VideoView dengan Video Sampel Online
        val mediaController = MediaController(requireContext())
        mediaController.setAnchorView(binding.videoView)
        binding.videoView.setMediaController(mediaController)

        // Memutar video
        val videoUrl = "https://www.youtube.com/watch?v=A7ry4cx6HfY"
        binding.videoView.setVideoURI(Uri.parse(videoUrl))
        binding.videoView.start()

        // Setup Music List
        val musicList = listOf(
            MusicData("Dan Bandung", "Pidi Baiq"),
            MusicData("Afterlife", "Avenged Sevenfold"),
            MusicData("Nightmare", "Avenged Sevenfold"),
            MusicData("Tech Talk Podcast", "Spotify Original")
        )

        binding.rvMusic.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMusic.adapter = MusicAdapter(musicList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}