package com.example.tmsnext.data.repository

import androidx.lifecycle.LiveData
import com.example.tmsnext.data.storage.NotesStorage
import com.example.tmsnext.domain.model.Note
import com.example.tmsnext.domain.repository.NotesRepository

class NotesRepositoryImpl(
    private val storage: NotesStorage
) : NotesRepository {

    override fun getNotes(): LiveData<List<Note>> {
        return storage.getNotes()
    }

    override fun addNote(note: Note) {
        storage.addNote(note)
    }

    override fun deleteNote(note: Note) {
        storage.deleteNote(note)
    }

    override fun updateNote(note: Note) {
        storage.updateNote(note)
    }
}