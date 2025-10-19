package com.muhammedjasir.simplenote.features.add_or_edit_note

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.muhammedjasir.simplenote.features.add_or_edit_note.AddNoteViewModel
import com.muhammedjasir.simplenote.R
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.data.repository.NoteRepository
import com.muhammedjasir.simplenote.databinding.ActivityAddNoteBinding
import com.muhammedjasir.simplenote.utils.AddNoteViewModelFactory

class AddNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding

    private lateinit var addNoteViewModel: AddNoteViewModel

    private var isEdit = false
    private var note: Note? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val factory = AddNoteViewModelFactory(NoteRepository.Companion.getInstance())
        addNoteViewModel = ViewModelProvider(this, factory).get(AddNoteViewModel::class.java)

        val bundle = intent.extras
        if(bundle != null){
            val noteId = bundle.getString("note_id")
            isEdit = true
            binding.addNoteToolbarTitle.text = getString(R.string.edit_note)
            binding.addNoteBtn.text = getString(R.string.edit_note)
            fetchNoteData(noteId)
        }

        setUpListeners()
    }

    fun setUpListeners(){
        binding.addNoteBtn.setOnClickListener {
            if(validate()){
                if(isEdit){
                    val updateNote = Note(
                        note?.id ?: "",
                        binding.addNoteTitleEditText.text.toString(),
                        binding.addNoteContentEditText.text.toString(),
                        note?.timeStamp ?: 0
                    )
                    addNoteViewModel.updateNote(updateNote)
                }else {
                    addNoteViewModel.addNote(
                        binding.addNoteTitleEditText.text.toString(),
                        binding.addNoteContentEditText.text.toString()
                    )
                }
                finish()
            }
        }
    }

    fun validate() : Boolean{
        if(binding.addNoteTitleEditText.text.toString().trim().isEmpty() || binding.addNoteContentEditText.text.toString().trim().isEmpty()){
            if(binding.addNoteTitleEditText.text.toString().trim().isEmpty()){
                binding.addNoteTitleEditText.error = "Title is required"
            }
            if(binding.addNoteContentEditText.text.toString().trim().isEmpty()){
                binding.addNoteContentEditText.error = "Content is required"
            }
            return false
        }

        return true
    }

    fun fetchNoteData(noteId: String?) {
        if(noteId.isNullOrEmpty()){
            Toast.makeText(this,"Note not found", Toast.LENGTH_SHORT).show()
        }else {
            note = addNoteViewModel.getNoteById(noteId)
            if(note != null){
                binding.addNoteTitleEditText.setText(note?.title)
                binding.addNoteContentEditText.setText(note?.content)
            }
        }
    }
}