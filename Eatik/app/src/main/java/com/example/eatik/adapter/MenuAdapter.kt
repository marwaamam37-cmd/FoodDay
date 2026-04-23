package com.example.eatik.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.eatik.data.local.entity.FoodEntity
import com.example.eatik.databinding.ItemsMenuBinding

class MenuAdapter(
    private val onDeleteClick: (Int, Int) -> Unit
) : ListAdapter<FoodEntity, MenuAdapter.ViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemsMenuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = getItem(position)
        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(data.id, position)
        }

        holder.binding.apply {
            tvNameFood.text = data.nama
            tvPrice.text = data.harga
            tvDescription.text = data.deskripsi
            tvCategory.text = data.kategori
            tvStatus.text = data.status

            val baseUrl = "http://192.168.0.238:8080/uploads/"
            val fullImageUrl = baseUrl + data.foto

            Glide.with(holder.itemView.context)
                .load(fullImageUrl)
                .placeholder(com.example.eatik.R.drawable.rounded_menu)
                .error(com.example.eatik.R.drawable.error_url)
                .into(holder.binding.ivItemPromosi)
        }
    }
    class ViewHolder(val binding: ItemsMenuBinding) : RecyclerView.ViewHolder(binding.root)
    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<FoodEntity>() {
            override fun areItemsTheSame(oldItem: FoodEntity, newItem: FoodEntity): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: FoodEntity, newItem: FoodEntity): Boolean {
                return oldItem == newItem
            }
        }
    }
}
