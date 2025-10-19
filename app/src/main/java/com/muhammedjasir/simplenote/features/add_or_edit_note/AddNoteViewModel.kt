package com.muhammedjasir.simplenote.features.add_or_edit_note

import androidx.lifecycle.ViewModel
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.data.repository.NoteRepository

class AddNoteViewModel(private val repository: NoteRepository): ViewModel() {

    fun addNote(title: String, content: String) {
        repository.addNote(title, content)
    }

    fun updateNote(note: Note) {
        repository.updateNote(note)
    }

    fun getNoteById(noteId: String) : Note? {
        return repository.getNoteById(noteId)
    }


}