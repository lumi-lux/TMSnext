package com.example.tmsnext.presentation

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.ItemShoppingBinding
import com.example.tmsnext.domain.model.ShoppingItem

class ShoppingAdapter(
    private val onCheckedChange: (ShoppingItem, Boolean) -> Unit
) : RecyclerView.Adapter<ShoppingAdapter.ViewHolder>() {

    private var items: List<ShoppingItem> = emptyList()

    fun submitList(newItems: List<ShoppingItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemShoppingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class ViewHolder(
        private val binding: ItemShoppingBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ShoppingItem) {
            binding.checkBox.setOnCheckedChangeListener(null)

            binding.tvName.text = item.name
            binding.checkBox.isChecked = item.isBought

            if (item.isBought) {
                binding.tvName.paintFlags =
                    binding.tvName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvName.paintFlags =
                    binding.tvName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            binding.checkBox.setOnCheckedChangeListener { _, isChecked ->
                onCheckedChange(item, isChecked)
            }
        }
    }
}
