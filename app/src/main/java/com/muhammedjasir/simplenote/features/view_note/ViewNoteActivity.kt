package com.muhammedjasir.simplenote.features.view_note

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.muhammedjasir.simplenote.R
import com.muhammedjasir.simplenote.features.view_note.ViewNoteViewModel
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.data.repository.NoteRepository
import com.muhammedjasir.simplenote.databinding.ActivityViewNoteBinding
import com.muhammedjasir.simplenote.utils.ViewNoteViewModelFactory

class ViewNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewNoteBinding

    private lateinit var viewNoteViewModel: ViewNoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityViewNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val factory = ViewNoteViewModelFactory(NoteRepository.Companion.getInstance())
        viewNoteViewModel = ViewModelProvider(this, factory).get(ViewNoteViewModel::class.java)

        val bundle = intent.extras
        if(bundle != null) {
            val noteId = bundle.getString("note_id")
            fetchNoteData(noteId)
        }

    }

    fun fetchNoteData(noteId: String?) {
        if(noteId.isNullOrEmpty()){
            Toast.makeText(this,"Note not found", Toast.LENGTH_SHORT).show()
        }else {
            val note: Note? = viewNoteViewModel.getNoteById(noteId)
            if(note != null){
                binding.viewNoteTitle.text = note.title
                binding.viewNoteContent.text = note.content
            }
        }
    }
}