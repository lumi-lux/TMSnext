package com.example.tmsnext

import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.TextPostItemBinding

class TextViewHolder(
    private val binding: TextPostItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(post: Post.TextPost) {
        binding.tvAuthor.text = post.author
        binding.tvText.text = post.text
    }
}