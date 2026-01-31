package com.example.tmsnext

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.data.repository.NotesRepositoryImpl
import com.example.tmsnext.data.storage.NotesStorage
import com.example.tmsnext.databinding.ActivityMainBinding
import com.example.tmsnext.domain.model.Note
import com.example.tmsnext.domain.usecase.AddNoteUseCase
import com.example.tmsnext.domain.usecase.DeleteNoteUseCase
import com.example.tmsnext.domain.usecase.UpdateNoteUseCase
import com.example.tmsnext.presentation.NotesAdapter
import com.example.tmsnext.presentation.NotesViewModel
import com.example.tmsnext.presentation.NotesViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: NotesViewModel
    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- Clean Architecture ---
        val storage = NotesStorage()
        val repository = NotesRepositoryImpl(storage)

        val addNoteUseCase = AddNoteUseCase(repository)
        val deleteNoteUseCase = DeleteNoteUseCase(repository)
        val updateNoteUseCase = UpdateNoteUseCase(repository)

        val factory = NotesViewModelFactory(
            addNoteUseCase,
            deleteNoteUseCase,
            updateNoteUseCase,
            repository
        )

        viewModel = ViewModelProvider(this, factory)[NotesViewModel::class.java]

        // RecyclerView
        adapter = NotesAdapter(
            onDeleteClick = { note ->
                viewModel.deleteNote(note)
            },
            onItemClick = { note ->
                showEditDialog(note)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // LiveData
        viewModel.notes.observe(this) { notes ->
            adapter.submitList(notes)
        }

        // Add button
        binding.btnAdd.setOnClickListener {
            val text = binding.etNote.text.toString()
            viewModel.addNote(text)
            binding.etNote.text.clear()
        }
    }

    private fun showEditDialog(note: Note) {
        val editText = EditText(this)
        editText.setText(note.text)

        AlertDialog.Builder(this)
            .setTitle("Редактировать заметку")
            .setView(editText)
            .setPositiveButton("Сохранить") { _, _ ->
                val updatedNote = note.copy(
                    text = editText.text.toString()
                )
                viewModel.updateNote(updatedNote)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}