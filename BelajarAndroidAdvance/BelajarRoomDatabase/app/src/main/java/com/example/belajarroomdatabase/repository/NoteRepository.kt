package com.example.belajarroomdatabase.repository

import android.app.Application
import com.example.belajarroomdatabase.database.Note
import com.example.belajarroomdatabase.database.NoteDao
import com.example.belajarroomdatabase.database.NoteRoomDatabase

class NoteRepository(application: Application) {
    private val mNoteDao: NoteDao
    init {
        val db = NoteRoomDatabase.getDatabase(application)
        mNoteDao = db.noteDao()
    }
    fun getAllNotes() = mNoteDao.getAllNotes()
    suspend fun insert(note: Note) = mNoteDao.insert(note)
    suspend fun update(note: Note) = mNoteDao.update(note)
    suspend fun delete(note: Note) = mNoteDao.delete(note)
}