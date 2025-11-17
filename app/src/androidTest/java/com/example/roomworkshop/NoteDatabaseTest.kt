package com.example.roomworkshop

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.roomworkshop.data.database.AppDatabase
import com.example.roomworkshop.data.entity.Note
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*

/**
 * 🧪 TESTY JEDNOSTKOWE (opcjonalne)
 *
 * Ten plik pokazuje jak testować Room Database.
 * Możesz go uruchomić aby sprawdzić czy Twoje rozwiązanie działa.
 */
@RunWith(AndroidJUnit4::class)
class NoteDatabaseTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var database: AppDatabase

    @Before
    fun setup() {
        // Tworzymy bazę danych w pamięci (tylko do testów)
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndGetNote() = runBlocking {
        // Given
        val note = Note(text = "Test notatka")

        // When
        database.noteDao().insert(note)
        val notes = database.noteDao().getAllNotes().first()

        // Then
        assertEquals(1, notes.size)
        assertEquals("Test notatka", notes[0].text)
    }

    @Test
    fun deleteNote() = runBlocking {
        // Given
        val note = Note(id = 1, text = "Test notatka")
        database.noteDao().insert(note)

        // When
        database.noteDao().delete(note)
        val notes = database.noteDao().getAllNotes().first()

        // Then
        assertEquals(0, notes.size)
    }
}
