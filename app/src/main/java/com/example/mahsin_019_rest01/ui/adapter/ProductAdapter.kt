package com.example.mahsin_019_rest01.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mahsin_019_rest01.data.model.ProductDto
import com.example.mahsin_019_rest01.databinding.RowProductBinding

class ProductAdapter : RecyclerView.Adapter<ProductAdapter.ProductVH>() {

    private val items = mutableListOf<ProductDto>()

    fun submitList(newItems: List<ProductDto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductVH {
        val binding = RowProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductVH(binding)
    }

    override fun onBindViewHolder(holder: ProductVH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ProductVH(private val binding: RowProductBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ProductDto) {
            binding.tvTitle.text = item.title
            binding.tvPrice.text = "Price: ${item.price}"
            binding.tvDesc.text = item.description ?: ""

            val imgUrl = item.firstImageUrl()

            Glide.with(binding.root.context)
                .load(imgUrl)
                .centerCrop()
                .into(binding.ivProduct)
        }
    }
}
