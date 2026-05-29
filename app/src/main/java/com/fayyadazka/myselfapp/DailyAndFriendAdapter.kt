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
import com.fayyadazka.myselfapp.data.DailyActivity

// --- ADAPTER UNTUK FRIENDS (HORIZONTAL) ---
data class FriendData(val name: String, val image: Int)

class FriendAdapter(private val friends: List<FriendData>) : RecyclerView.Adapter<FriendAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvFriendName)
        val img: ImageView = view.findViewById(R.id.ivFriend)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_friend, parent, false))
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.name.text = friends[position].name
        holder.img.setImageResource(friends[position].image)
    }
    override fun getItemCount() = friends.size
}

// --- ADAPTER UNTUK DAILY ACTIVITY (VERTICAL & ROOM DATABASE) ---
class DailyAdapter(private var activities: List<DailyActivity>) : RecyclerView.Adapter<DailyAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvDailyTitle)
        val desc: TextView = view.findViewById(R.id.tvDailyDesc)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_daily, parent, false))
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = activities[position].title
        holder.desc.text = activities[position].description
    }
    override fun getItemCount() = activities.size

    // Fungsi untuk memperbarui data dari database
    fun updateData(newActivities: List<DailyActivity>) {
        activities = newActivities
        notifyDataSetChanged()
    }
}