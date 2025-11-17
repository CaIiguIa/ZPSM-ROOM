package com.example.roomworkshop.data.dao

import androidx.room.*
import com.example.roomworkshop.data.entity.Note
import kotlinx.coroutines.flow.Flow
import io.reactivex.rxjava3.core.Flowable

/**
 * ZADANIE 1 - DAO (Data Access Object)
 *
 * DAO definiuje metody dostępu do bazy danych.
 * Uzupełnij brakujące adnotacje i sygnatury metod.
 */
@Dao
interface NoteDao {

    /**
     * TODO: Dodaj metodę do pobrania wszystkich notatek jako Flow
     * Metoda powinna zwracać Flow<List<Note>>
     * Użyj adnotacji @Query z zapytaniem SQL: "SELECT * FROM notes ORDER BY timestamp DESC"
     */
    // TODO: Uzupełnij metodę getAllNotes()


    /**
     * TODO: Dodaj metodę do wstawienia notatki
     * Użyj adnotacji @Insert
     * Metoda powinna być suspend fun i przyjmować parametr Note
     */
    // TODO: Uzupełnij metodę insert()


    /**
     * TODO: Dodaj metodę do usunięcia notatki
     * Użyj adnotacji @Delete
     * Metoda powinna być suspend fun i przyjmować parametr Note
     */
    // TODO: Uzupełnij metodę delete()


    /**
     * BONUS (RxJava): Opcjonalnie - dodaj metodę zwracającą RxJava Flowable
     * @Query("SELECT * FROM notes ORDER BY timestamp DESC")
     * fun getAllNotesRx(): Flowable<List<Note>>
     */
}