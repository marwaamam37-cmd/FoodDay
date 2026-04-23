package com.example.belajarroomdatabase.ui.main

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.belajarroomdatabase.database.Note
import com.example.belajarroomdatabase.repository.NoteRepository

class MainViewModel(application: Application) : ViewModel() {
    private val mNoteRepository: NoteRepository =
        NoteRepository(application)
    fun getAllNotes(): LiveData<List<Note>> =
        mNoteRepository.getAllNotes()
}