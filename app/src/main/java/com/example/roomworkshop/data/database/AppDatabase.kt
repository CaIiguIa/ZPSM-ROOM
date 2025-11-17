package com.example.roomworkshop.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.roomworkshop.data.dao.NoteDao
import com.example.roomworkshop.data.entity.Note

/**
 * 🗃️ ZADANIE 1 - Database
 *
 * Klasa Database łączy wszystkie komponenty Room w całość.
 * Uzupełnij konfigurację bazy danych.
 */

/**
 * TODO: Dodaj adnotację @Database z parametrami:
 * - entities = [Note::class]
 * - version = 1
 * - exportSchema = false
 */
abstract class AppDatabase : RoomDatabase() {

    /**
     * TODO: Dodaj metodę abstrakcyjną noteDao() zwracającą NoteDao
     */
    // TODO: abstract fun noteDao(): NoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * TODO: Uzupełnij metodę getDatabase()
         * Powinna zwracać singleton instancji bazy danych
         *
         * Wskazówka: użyj Room.databaseBuilder() z parametrami:
         * - context.applicationContext
         * - AppDatabase::class.java
         * - "note_database"
         */
        fun getDatabase(context: Context): AppDatabase {
            // TODO: Zaimplementuj singleton pattern

            // TODO: Tymczasowo zwracamy null - usuń to po implementacji
            return null!!
        }
    }
}
