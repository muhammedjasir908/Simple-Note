package com.muhammedjasir.simplenote.data.repository

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.muhammedjasir.simplenote.data.model.Note

class NoteRepository private constructor() {

//    private val _notes = MutableLiveData<ArrayList<Note>>()
//    val notes: LiveData<ArrayList<Note>> = _notes
//
//    private val noteList: ArrayList<Note> = arrayListOf()

//    init {
//        _notes.value = noteList
//    }

    private val TAG = "NoteRepository"

    private val notesLiveData = MutableLiveData<ArrayList<Note>>()
    private val noteList = arrayListOf<Note>()

    companion object {
        @Volatile private var INSTANCE: NoteRepository? = null

        fun getInstance() =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: NoteRepository().also { INSTANCE = it }
            }
    }


    fun getAllNotes() : LiveData<ArrayList<Note>> {
        notesLiveData.value = noteList
        return notesLiveData
    }

    fun addNote(title: String,content: String){
        val note = Note(title = title, content = content, timeStamp = System.currentTimeMillis())
        noteList.add(note)
        notesLiveData.value = ArrayList(noteList)
        Log.d(TAG, "Note Added: Title='${note.title}', ID='${note.id}'")
        Log.d(TAG, "Current NoteList Size: ${noteList.size}")
    }

    fun getNoteById(id: String): Note? {
        return noteList.find { it.id == id }
    }

    fun deleteNote(note: Note) {
        noteList.remove(note)
        notesLiveData.value = noteList
    }

    fun updateNote(note: Note) {
        val index = notesLiveData.value?.indexOfFirst { it.id == note.id }
        if (index != null && index != -1) {
            noteList.removeAt(index)
            noteList[index] = note
            notesLiveData.value = ArrayList(noteList)
        }else {
            addNote(note.title,note.content)
        }
    }
}