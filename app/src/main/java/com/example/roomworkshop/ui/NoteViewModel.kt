package com.example.roomworkshop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.roomworkshop.data.entity.Note
import com.example.roomworkshop.repository.NoteRepository
import kotlinx.coroutines.launch

/**
 * Zadanie 2 - ViewModel + Flow
 *
 * Połącz UI z Repository używając Kotlin Coroutines i Flow.
 * Uzupełnij brakującą logikę obserwacji danych.
 */
class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _notes = MutableLiveData<List<Note>>()
    val notes: LiveData<List<Note>> = _notes

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        /**
         * TODO: Uruchom obserwację danych z Repository
         *
         * Wskazówki
         * :
         * 1. Użyj viewModelScope.launch { }
         * 2. Wywołaj repository.getAllNotes()
         * 3. Kolekcjonuj Flow używając .collect { }
         * 4. Aktualizuj _notes.value = otrzymaneLista
         */

        // TODO: Zaimplementuj obserwację Flow
    }

    /**
     * TODO: Uzupełnij metodę dodawania notatki
     *
     * Wskazówki:
     * 1. Użyj viewModelScope.launch { }
     * 2. Ustaw _isLoading.value = true na początku
     * 3. Utwórz obiekt Note i wywołaj na nim repository.insert
     * 4. Ustaw _isLoading.value = false na końcu
     */
    fun addNote(text: String) {
        if (text.isBlank()) return
        // TODO: Zaimplementuj dodawanie notatki

    }

    /**
     * TODO: Uzupełnij metodę usuwania notatki
     */
    fun deleteNote(note: Note) {
        // TODO: Zaimplementuj usuwanie notatki
    }
}