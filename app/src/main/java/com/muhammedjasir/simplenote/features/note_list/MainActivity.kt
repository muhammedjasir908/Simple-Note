package com.muhammedjasir.simplenote.features.note_list

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.muhammedjasir.simplenote.features.note_list.adapter.NoteAdapter
import com.muhammedjasir.simplenote.features.add_or_edit_note.AddNoteActivity
import com.muhammedjasir.simplenote.R
import com.muhammedjasir.simplenote.data.repository.NoteRepository
import com.muhammedjasir.simplenote.databinding.ActivityMainBinding
import com.muhammedjasir.simplenote.utils.MainViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var noteAdapter: NoteAdapter

    private lateinit var viewmodel: MainViewModel

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val factory = MainViewModelFactory(NoteRepository.Companion.getInstance())
        viewmodel = ViewModelProvider(this, factory).get(MainViewModel::class.java)

        setUpRecyclerView()

        viewmodel.allNotes.observe(this, Observer { notes ->
            notes?.let {
                noteAdapter.submitList(it)
                Log.d(TAG, "Notes List Updated")
                Log.d(TAG, "Current NoteList Size: ${it.size}")
                setEmptyView(it.isEmpty())
            }
        })

        setUpListeners()
    }

    fun setUpRecyclerView() {
        noteAdapter = NoteAdapter()
        binding.noteListRecyclerview.apply {
            adapter = noteAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
            setHasFixedSize(true)
        }
    }

    fun setUpListeners() {

        binding.noteListAddNoteBtn.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            startActivity(intent)
        }

        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                if (direction == ItemTouchHelper.LEFT) {
                    val position = viewHolder.adapterPosition
                    val noteToDelete = noteAdapter.currentList[position]
                    viewmodel.deleteNote(noteToDelete)
                } else {
                    val position = viewHolder.adapterPosition
                    val noteToEdit = noteAdapter.currentList[position]
                    val intent = Intent()
                    val bundle = Bundle()
                    bundle.putString("note_id", noteToEdit.id)
                    intent.putExtras(bundle)
                    intent.setClass(this@MainActivity, AddNoteActivity::class.java)
                    startActivity(intent)
                }
            }
        })
        itemTouchHelper.attachToRecyclerView(binding.noteListRecyclerview)

    }

    fun setEmptyView(isEmpty: Boolean){
        if(isEmpty){
            binding.noteListEmptyText.visibility = View.VISIBLE
            binding.noteListRecyclerview.visibility = View.GONE
        }else{
            binding.noteListEmptyText.visibility = View.GONE
            binding.noteListRecyclerview.visibility = View.VISIBLE
        }
    }
}