package com.example.tmsnext


import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tmsnext.databinding.ImagePostItemBinding

class ImageViewHolder(
    private val binding: ImagePostItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(post: Post.ImagePost) {
        binding.tvText.text = post.text
        Glide.with(binding.ivImage)
            .load(post.imageUrl)
            .into(binding.ivImage)
    }
}