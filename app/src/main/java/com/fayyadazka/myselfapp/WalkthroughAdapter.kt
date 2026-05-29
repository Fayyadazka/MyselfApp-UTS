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

// Struktur data untuk Walkthrough
data class WalkthroughData(val imageRes: Int, val title: String, val description: String)

class WalkthroughAdapter(private val listData: List<WalkthroughData>) :
    RecyclerView.Adapter<WalkthroughAdapter.WalkthroughViewHolder>() {

    inner class WalkthroughViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivIllustration: ImageView = itemView.findViewById(R.id.ivIllustration)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WalkthroughViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_walkthrough, parent, false)
        return WalkthroughViewHolder(view)
    }

    override fun onBindViewHolder(holder: WalkthroughViewHolder, position: Int) {
        val currentItem = listData[position]
        holder.ivIllustration.setImageResource(currentItem.imageRes)
        holder.tvTitle.text = currentItem.title
        holder.tvDescription.text = currentItem.description
    }

    override fun getItemCount(): Int {
        return listData.size
    }
}