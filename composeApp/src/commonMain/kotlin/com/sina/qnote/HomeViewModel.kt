package com.sina.qnote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sina.qnote.data.db.NoteDatabase
import com.sina.qnote.model.Note
import kotlinx.coroutines.launch

class HomeViewModel(noteDatabase: NoteDatabase) : ViewModel() {
    private val dao = noteDatabase.noteDao()

    private val _notes = dao.getNotes()
    val notes = _notes


    fun addNote(note: Note) {
        viewModelScope.launch {
            dao.insertNote(note)
        }

    }
}