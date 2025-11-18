package com.example.roomworkshop.data.dao

import androidx.room.*
import com.example.roomworkshop.data.entity.Note
import kotlinx.coroutines.flow.Flow
import io.reactivex.rxjava3.core.Flowable

/**
 * ROZWIĄZANIE ZADANIA 1 - DAO (Data Access Object)
 */
@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert
    suspend fun insert(note: Note) // suspend ponieważ operacja nie jest natychmiastowa

    @Delete
    suspend fun delete(note: Note)




    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotesRx(): Flowable<List<Note>>

    @Query("SELECT COUNT(*) FROM notes")
    suspend fun getNotesCount(): Int

    @Query("DELETE FROM notes")
    suspend fun deleteAll()

    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): Note?
}
