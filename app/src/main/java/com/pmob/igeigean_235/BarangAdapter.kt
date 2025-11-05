package com.pmob.igeigean_235

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pmob.igeigean_235.databinding.ItemBarangBinding

class BarangAdapter(
    private val context: Context,
    private val barangList: List<Barang>,
    private val onDelete: (Barang) -> Unit,
    private val onEdit: (Barang) -> Unit
) : RecyclerView.Adapter<BarangAdapter.BarangViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BarangViewHolder {
        val binding = ItemBarangBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BarangViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BarangViewHolder, position: Int) {
        holder.bind(barangList[position])
    }

    override fun getItemCount() = barangList.size

    inner class BarangViewHolder(private val binding: ItemBarangBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(post: Barang) {
            binding.apply {
                tvNama.text = post.username
                tvCaption.text = post.caption

                val imageIndex = post.id % 6

                val profileResId = when (imageIndex) {
                    0 -> R.drawable.kucing_1
                    1 -> R.drawable.kucing_2
                    2 -> R.drawable.kucing_3
                    3 -> R.drawable.kucing_4
                    4 -> R.drawable.kucing_5
                    else -> R.drawable.kucing_6
                }

                Glide.with(context)
                    .load(profileResId)
                    .into(imgProfile)

                Glide.with(context)
                    .load(Uri.parse(post.imageUri))
                    .into(imgPost)

                btnMenu.setOnClickListener {
                    val popup = PopupMenu(itemView.context, btnMenu)
                    popup.inflate(R.menu.menu_post)
                    popup.setOnMenuItemClickListener {
                        when (it.itemId) {
                            R.id.action_edit -> {
                                onEdit(post)
                                true
                            }
                            R.id.action_delete -> {
                                onDelete(post)
                                true
                            }
                            else -> false
                        }
                    }
                    popup.show()
                }
            }
        }
    }
}