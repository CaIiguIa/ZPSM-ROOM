package com.example.roomworkshop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.roomworkshop.data.entity.Note
import com.example.roomworkshop.repository.NoteRepository
import kotlinx.coroutines.launch

/**
 * ROZWIĄZANIE ZADANIA 2 - ViewModel + Flow
 */
class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _notes = MutableLiveData<List<Note>>()
    val notes: LiveData<List<Note>> = _notes

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        viewModelScope.launch {
            repository.getAllNotes().collect { notesList ->
                _notes.value = notesList
            }
        }
    }

    fun addNote(text: String) {
        if (text.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            repository.insert(Note(text = text))
            _isLoading.value = false
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }

    fun clearAllNotes() {
        viewModelScope.launch {
        }
    }
}
