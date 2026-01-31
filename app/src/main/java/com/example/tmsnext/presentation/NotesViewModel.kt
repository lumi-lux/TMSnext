package com.example.tmsnext.presentation


import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.tmsnext.domain.model.Note
import com.example.tmsnext.domain.repository.NotesRepository
import com.example.tmsnext.domain.usecase.AddNoteUseCase
import com.example.tmsnext.domain.usecase.DeleteNoteUseCase
import com.example.tmsnext.domain.usecase.UpdateNoteUseCase
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotesViewModel(
    private val addNoteUseCase: AddNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val repository: NotesRepository
) : ViewModel() {

    val notes: LiveData<List<Note>> = repository.getNotes()

    fun addNote(text: String) {
        if (text.isBlank()) return

        val note = Note(
            id = System.currentTimeMillis(),
            text = text,
            date = getCurrentDate()
        )

        addNoteUseCase.execute(note)
    }

    fun deleteNote(note: Note) {
        deleteNoteUseCase.execute(note)
    }

    fun updateNote(note: Note) {
        updateNoteUseCase.execute(note)
    }

    private fun getCurrentDate(): String {
        val formatter = SimpleDateFormat(
            "dd.MM.yyyy HH:mm",
            Locale.getDefault()
        )
        return formatter.format(Date())
    }
}
