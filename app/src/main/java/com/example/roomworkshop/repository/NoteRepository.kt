package com.example.roomworkshop.repository

import com.example.roomworkshop.data.dao.NoteDao
import com.example.roomworkshop.data.entity.Note
import kotlinx.coroutines.flow.Flow

/**
 * 📚 REPOSITORY - warstwa abstrakcji między UI a danymi
 *
 * Ten plik jest gotowy - nie musisz go edytować.
 * Repository ukrywa szczegóły implementacji przed ViewModelem.
 */
class NoteRepository(private val noteDao: NoteDao) {

    /**
     * Pobiera wszystkie notatki jako Flow
     */
    fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()

    /**
     * Dodaje nową notatkę
     */
    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    /**
     * Usuwa notatkę
     */
    suspend fun delete(note: Note) {
        noteDao.delete(note)
    }
}
