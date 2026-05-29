// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import androidx.fragment.app.Fragment
import com.fayyadazka.myselfapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Intent untuk Memanggil Telepon (Dial)
        binding.btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:085759950128") // Ganti dengan nomor aslimu
            startActivity(intent)
        }

        // 2. Intent untuk Mengirim Email
        binding.btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:fayyad.azka@email.unikom.ac.id") // Format email mahasiswa
            intent.putExtra(Intent.EXTRA_SUBJECT, "Pesan dari Aplikasi Myself")
            startActivity(intent)
        }

        // 3. Intent untuk Sosial Media (Melempar ke Browser/Aplikasi GitHub)
        binding.btnSocial.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://github.com/Fayyadazka") // Link menuju GitHub mu
            startActivity(intent)
        }

        /// 4. Intent untuk Google Maps (Mencari Lokasi Toko Hafi)
        binding.btnLocation.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=Toko Hafi")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")

            // Cek apakah ada aplikasi Maps di HP/Emulator
            if (mapIntent.resolveActivity(requireActivity().packageManager) != null) {
                startActivity(mapIntent)
            } else {
                // Jika tidak ada aplikasi Maps, buka lewat browser (Link resmi pencarian Maps)
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=Toko+Hafi"))
                startActivity(browserIntent)
            }
        }

        // 5. Menampilkan Custom Dialog untuk menu About
        binding.btnAbout.setOnClickListener {
            showAboutDialog()
        }
    }

    private fun showAboutDialog() {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.dialog_about)

        // Membuat latar belakang dialog menjadi transparan agar sudut melengkungnya terlihat
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val btnClose = dialog.findViewById<Button>(R.id.btnCloseDialog)
        btnClose.setOnClickListener {
            dialog.dismiss() // Menutup dialog saat tombol diklik
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}