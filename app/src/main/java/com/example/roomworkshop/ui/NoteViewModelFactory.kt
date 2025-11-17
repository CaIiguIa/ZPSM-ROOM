package com.example.roomworkshop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.roomworkshop.repository.NoteRepository

/**
 * 🏭 VIEW MODEL FACTORY - gotowe
 *
 * Ten plik jest gotowy - nie musisz go edytować.
 * Factory pozwala na wstrzyknięcie Repository do ViewModelu.
 */
class NoteViewModelFactory(
    private val repository: NoteRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
