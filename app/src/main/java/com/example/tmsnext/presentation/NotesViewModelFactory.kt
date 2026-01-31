package com.example.tmsnext.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tmsnext.domain.repository.NotesRepository
import com.example.tmsnext.domain.usecase.AddNoteUseCase
import com.example.tmsnext.domain.usecase.DeleteNoteUseCase
import com.example.tmsnext.domain.usecase.UpdateNoteUseCase

class NotesViewModelFactory(
    private val addNoteUseCase: AddNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val repository: NotesRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotesViewModel(
                addNoteUseCase,
                deleteNoteUseCase,
                updateNoteUseCase,
                repository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
