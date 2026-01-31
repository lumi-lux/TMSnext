package com.example.tmsnext.domain.repository

import androidx.lifecycle.LiveData
import com.example.tmsnext.domain.model.Note

interface NotesRepository {
    fun getNotes(): LiveData<List<Note>>
    fun addNote(note: Note)
    fun deleteNote(note: Note)
    fun updateNote(note: Note)
}