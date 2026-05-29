// Tanggal pengerjaan: 25 Mei 2026
// NIM: 10121054
// Nama: Fayyad Azka Muhammad
// Kelas: IF 12 K

package com.fayyadazka.myselfapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// --- ADAPTER UNTUK GALLERY (GRID) ---
data class GalleryData(val imageRes: Int, val title: String)

class GalleryAdapter(private val items: List<GalleryData>) : RecyclerView.Adapter<GalleryAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivGallery)
        val title: TextView = view.findViewById(R.id.tvGalleryTitle)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_gallery, parent, false))
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.img.setImageResource(items[position].imageRes)
        holder.title.text = items[position].title
    }
    override fun getItemCount() = items.size
}

// --- ADAPTER UNTUK MUSIC (LIST) ---
data class MusicData(val title: String, val artist: String)

class MusicAdapter(private val songs: List<MusicData>) : RecyclerView.Adapter<MusicAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvMusicTitle)
        val artist: TextView = view.findViewById(R.id.tvMusicArtist)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_music, parent, false))
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = songs[position].title
        holder.artist.text = songs[position].artist
    }
    override fun getItemCount() = songs.size
}