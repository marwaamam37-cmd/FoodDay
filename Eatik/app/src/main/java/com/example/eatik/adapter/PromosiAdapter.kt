package com.example.eatik.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.eatik.R
import com.example.eatik.model.Promosi

class PromosiAdapter(private val list: List<Promosi>) :
        RecyclerView.Adapter<PromosiAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPromosi: ImageView = view.findViewById(R.id.iv_item_promosi)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_promosi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        Glide.with(holder.itemView.context)
            .load(item.image)
            .placeholder(R.drawable.error_url)
            .error(R.drawable.error_url)
            .centerCrop()
            .into(holder.imgPromosi)
    }

    override fun getItemCount(): Int = list.size

}