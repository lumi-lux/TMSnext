package com.example.tmsnext.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.ItemLoadBinding
import com.example.tmsnext.domain.model.LoadItem
import com.example.tmsnext.domain.model.LoadState

class LoadAdapter :
    ListAdapter<LoadItem, LoadAdapter.LoadViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LoadViewHolder {
        val binding = ItemLoadBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LoadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LoadViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class LoadViewHolder(
        private val binding: ItemLoadBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LoadItem) {
            binding.tvText.text = when (val state = item.state) {
                is LoadState.Loading -> "Загрузка..."
                is LoadState.Success -> state.data
                is LoadState.Error -> state.message
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<LoadItem>() {
        override fun areItemsTheSame(old: LoadItem, new: LoadItem) =
            old.id == new.id

        override fun areContentsTheSame(old: LoadItem, new: LoadItem) =
            old == new
    }
}
