package com.muhammedjasir.simplenote.features.view_note

import androidx.lifecycle.ViewModel
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.data.repository.NoteRepository

class ViewNoteViewModel(private  val repository: NoteRepository) : ViewModel() {

    fun getNoteById(id: String): Note? {
        return repository.getNoteById(id)
    }

    fun deleteNote(note: Note) {
        repository.deleteNote(note)
    }
}