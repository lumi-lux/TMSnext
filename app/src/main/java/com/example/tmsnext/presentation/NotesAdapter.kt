package com.example.tmsnext.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tmsnext.databinding.ItemNoteBinding
import com.example.tmsnext.domain.model.Note

class NotesAdapter(
    private val onDeleteClick: (Note) -> Unit,
    private val onItemClick: (Note) -> Unit
) : ListAdapter<Note, NotesAdapter.NoteViewHolder>(NoteDiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoteViewHolder(binding, onDeleteClick, onItemClick)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class NoteViewHolder(
        private val binding: ItemNoteBinding,
        private val onDeleteClick: (Note) -> Unit,
        private val onItemClick: (Note) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(note: Note) {
            binding.tvText.text = note.text
            binding.tvDate.text = note.date

            binding.btnDelete.setOnClickListener {
                onDeleteClick(note)
            }

            binding.root.setOnClickListener {
                onItemClick(note)
            }
        }
    }
}
