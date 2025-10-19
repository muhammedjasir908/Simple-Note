package com.muhammedjasir.simplenote.features.note_list.adapter

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.muhammedjasir.simplenote.data.model.Note
import com.muhammedjasir.simplenote.utils.NoteDiffCallBack
import com.muhammedjasir.simplenote.features.view_note.ViewNoteActivity
import com.muhammedjasir.simplenote.databinding.NoteItemLayoutBinding

class NoteAdapter() : ListAdapter<Note, NoteAdapter.ViewHolder>(NoteDiffCallBack()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = NoteItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentNote = getItem(position)
        holder.bind(currentNote)
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ViewNoteActivity::class.java)
            val bundle = Bundle()
            bundle.putString("note_id", currentNote.id)
            intent.putExtras(bundle)
            holder.itemView.context.startActivity(intent,bundle)
        }
    }

    inner class ViewHolder(private val binding: NoteItemLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note: Note) {
            binding.noteItemTitle.text = note.title
            binding.noteItemPreview.text = note.content
            binding.noteItemTimestamp.text = note.timeStamp.toString()
        }
    }

}