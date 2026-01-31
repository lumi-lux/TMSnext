package com.example.tmsnext.domain.usecase

import com.example.tmsnext.domain.model.Note
import com.example.tmsnext.domain.repository.NotesRepository

class UpdateNoteUseCase(
    private val repository: NotesRepository
) {
    fun execute(note: Note) {
        repository.updateNote(note)
    }
}
