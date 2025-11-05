package com.pmob.igeigean_235

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import de.hdodenhof.circleimageview.CircleImageView // Pastikan ini diimpor

class UserProfileAdapter(
    // Sekarang menerima List<StoryProfile>, bukan List<Int>
    private val profiles: List<StoryProfile>
) : RecyclerView.Adapter<UserProfileAdapter.UserProfileViewHolder>() {

    class UserProfileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Hubungkan ke ID di item_profile_icon.xml
        val imgProfile: CircleImageView = itemView.findViewById(R.id.imgToolbarProfile)
        val tvName: TextView = itemView.findViewById(R.id.tvProfileName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserProfileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_profile_icon, parent, false)
        return UserProfileViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserProfileViewHolder, position: Int) {
        // Ambil data profil (nama dan gambar)
        val profile = profiles[position]

        // Set gambar
        Glide.with(holder.itemView.context)
            .load(profile.imageResId)
            .into(holder.imgProfile)

        // Set nama
        holder.tvName.text = profile.name
    }

    override fun getItemCount(): Int = profiles.size
}