package com.example.roomworkshop.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 📝 ENTITY - reprezentuje tabelę w bazie danych
 *
 * To jest gotowa definicja Entity dla tabeli Note.
 * Każde pole tej klasy stanie się kolumną w tabeli SQLite.
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val text: String,

    val timestamp: Long = System.currentTimeMillis()
)
