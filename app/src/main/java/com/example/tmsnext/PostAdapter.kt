package com.example.tmsnext


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.ImagePostItemBinding
import com.example.tmsnext.databinding.TextButtonPostItemBinding
import com.example.tmsnext.databinding.TextPostItemBinding

class PostAdapter(
    private val onButtonClick: (Post.TextButtonPost) -> Unit
) : ListAdapter<Post, RecyclerView.ViewHolder>(PostDiffCallback())
{

    companion object {
        private const val TYPE_TEXT = 0
        private const val TYPE_IMAGE = 1
        private const val TYPE_TEXT_BUTTON = 2
    }

    override fun getItemViewType(position: Int): Int =
        when (getItem(position)) {
            is Post.TextPost -> TYPE_TEXT
            is Post.ImagePost -> TYPE_IMAGE
            is Post.TextButtonPost -> TYPE_TEXT_BUTTON
        }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            TYPE_TEXT -> TextViewHolder(
                TextPostItemBinding.inflate(inflater, parent, false)
            )

            TYPE_IMAGE -> ImageViewHolder(
                ImagePostItemBinding.inflate(inflater, parent, false)
            )

            TYPE_TEXT_BUTTON -> TextButtonViewHolder(
                TextButtonPostItemBinding.inflate(inflater, parent, false),
                onButtonClick
            )

            else -> throw IllegalArgumentException("Unknown viewType: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)

        when {
            holder is TextViewHolder && item is Post.TextPost -> holder.bind(item)
            holder is ImageViewHolder && item is Post.ImagePost -> holder.bind(item)
            holder is TextButtonViewHolder && item is Post.TextButtonPost -> holder.bind(item)
        }
    }
}