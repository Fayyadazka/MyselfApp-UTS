// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.fayyadazka.myselfapp.databinding.FragmentGalleryBinding

class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val galleryList = listOf(
            GalleryData(android.R.drawable.ic_menu_camera, "Tipografi Speed Rabbit Farm"),
            GalleryData(android.R.drawable.ic_menu_edit, "Arsitektur Masjid Agung"),
            GalleryData(android.R.drawable.ic_menu_gallery, "Branding TB. AGUNG JAYA"),
            GalleryData(android.R.drawable.ic_menu_view, "Video Editing"),
            GalleryData(android.R.drawable.ic_menu_mapmode, "Skematik Smart Bioreactor")
        )

        // Membuat format Grid 3 Kolom
        binding.rvGallery.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.rvGallery.adapter = GalleryAdapter(galleryList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}