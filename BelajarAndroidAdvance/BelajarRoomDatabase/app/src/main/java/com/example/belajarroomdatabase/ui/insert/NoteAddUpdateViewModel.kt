package com.example.belajarroomdatabase.ui.insert

import android.app.Application
import androidx.lifecycle.ViewModel
import com.example.belajarroomdatabase.database.Note
import com.example.belajarroomdatabase.repository.NoteRepository

class NoteAddUpdateViewModel(application: Application) : ViewModel() {
    private val mNoteRepository: NoteRepository =
        NoteRepository(application)
    suspend fun insert(note: Note) {
        mNoteRepository.insert(note)
    }
    suspend fun update(note: Note) {
        mNoteRepository.update(note)
    }
    suspend fun delete(note: Note) {
        mNoteRepository.delete(note)
    }
}