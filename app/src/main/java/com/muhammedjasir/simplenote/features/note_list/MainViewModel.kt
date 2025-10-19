package com.muhammedjasir.simplenote.features.note_list

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.data.repository.NoteRepository

class MainViewModel(private val repository: NoteRepository) : ViewModel() {

    val allNotes: LiveData<ArrayList<Note>> = repository.getAllNotes()

    fun deleteNote(note: Note?) {
        if(note != null) {
            repository.deleteNote(note)
        }
    }

}