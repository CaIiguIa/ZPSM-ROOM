package com.example.roomworkshop.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.roomworkshop.R
import com.example.roomworkshop.data.database.AppDatabase
import com.example.roomworkshop.databinding.ActivityMainBinding
import com.example.roomworkshop.repository.NoteRepository

/**
 * 📱 MAIN ACTIVITY - gotowa implementacja UI
 *
 * Ten plik jest gotowy - nie musisz go edytować.
 * Pokazuje jak łączyć ViewModel z UI.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: NoteViewModel
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupDatabase()
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }

    private fun setupDatabase() {
        val database = AppDatabase.getDatabase(this)
        val repository = NoteRepository(database.noteDao())

        viewModel = ViewModelProvider(
            this,
            NoteViewModelFactory(repository)
        )[NoteViewModel::class.java]
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter { note ->
            viewModel.deleteNote(note)
        }

        binding.recyclerViewNotes.apply {
            adapter = noteAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun setupObservers() {
        viewModel.notes.observe(this) { notes ->
            noteAdapter.submitList(notes)

            // Pokaż wiadomość gdy lista jest pusta
            if (notes.isEmpty()) {
                binding.textViewEmpty.visibility = android.view.View.VISIBLE
                binding.recyclerViewNotes.visibility = android.view.View.GONE
            } else {
                binding.textViewEmpty.visibility = android.view.View.GONE
                binding.recyclerViewNotes.visibility = android.view.View.VISIBLE
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) {
                android.view.View.VISIBLE
            } else {
                android.view.View.GONE
            }
        }
    }

    private fun setupClickListeners() {
        binding.buttonAdd.setOnClickListener {
            val text = binding.editTextNote.text.toString()

            if (text.isBlank()) {
                Toast.makeText(this, R.string.enter_text_error, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addNote(text)
            binding.editTextNote.text?.clear()
        }
    }
}
