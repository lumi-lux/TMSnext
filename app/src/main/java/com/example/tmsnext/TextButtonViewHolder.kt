package com.example.tmsnext

import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.TextButtonPostItemBinding

class TextButtonViewHolder(
    private val binding: TextButtonPostItemBinding,
    private val onButtonClick: (Post.TextButtonPost) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(post: Post.TextButtonPost) {
        binding.tvText.text = post.text
        binding.btnAction.text = post.buttonText

        binding.btnAction.setOnClickListener {
            onButtonClick(post)
        }
    }
}