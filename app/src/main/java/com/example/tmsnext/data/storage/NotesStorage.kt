package com.example.tmsnext.data.storage

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.tmsnext.domain.model.Note

class NotesStorage {

    private val notes = MutableLiveData<List<Note>>(emptyList())

    fun getNotes(): LiveData<List<Note>> = notes

    fun addNote(note: Note) {
        notes.value = notes.value.orEmpty() + note
    }

    fun deleteNote(note: Note) {
        notes.value = notes.value.orEmpty()
            .filter { it.id != note.id }
    }

    fun updateNote(note: Note) {
        notes.value = notes.value.orEmpty()
            .map { if (it.id == note.id) note else it }
    }
}