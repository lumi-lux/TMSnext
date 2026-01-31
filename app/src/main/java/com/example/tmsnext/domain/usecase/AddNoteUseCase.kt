package com.example.tmsnext.domain.usecase

import com.example.tmsnext.domain.model.Note
import com.example.tmsnext.domain.repository.NotesRepository

class AddNoteUseCase(
    private val repository: NotesRepository
) {
    fun execute(note: Note) {
        repository.addNote(note)
    }
}