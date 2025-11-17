package com.example.roomworkshop

import org.junit.Test
import org.junit.Assert.*
import com.example.roomworkshop.data.entity.Note

/**
 * 🧪 TESTY JEDNOSTKOWE
 *
 * Proste testy jednostkowe do sprawdzenia logiki aplikacji.
 */
class NoteUnitTest {

    @Test
    fun note_creation_isCorrect() {
        val note = Note(text = "Test notatka")

        assertEquals("Test notatka", note.text)
        assertEquals(0, note.id)
        assertTrue(note.timestamp > 0)
    }

    @Test
    fun note_withId_isCorrect() {
        val note = Note(id = 5, text = "Test notatka", timestamp = 12345L)

        assertEquals(5, note.id)
        assertEquals("Test notatka", note.text)
        assertEquals(12345L, note.timestamp)
    }
}
