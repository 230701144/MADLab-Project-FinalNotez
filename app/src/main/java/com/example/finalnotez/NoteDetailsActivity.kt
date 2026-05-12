package com.example.finalnotez

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.finalnotez.databinding.ActivityNoteDetailsBinding
import com.example.finalnotez.models.Note
import com.example.finalnotez.models.NotesRepository

class NoteDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoteDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val note = intent.getSerializableExtra("note") as? Note

        note?.let { currentNote ->
            binding.tvDetailTitle.text = currentNote.title
            binding.tvDetailContent.text = currentNote.content
            binding.tvDetailCategory.text = currentNote.category
            binding.tvDetailDate.text = currentNote.date
            
            updateFavoriteIcon(currentNote.isFavorite)

            binding.btnFavorite.setOnClickListener {
                currentNote.isFavorite = !currentNote.isFavorite
                NotesRepository.updateNote(currentNote)
                updateFavoriteIcon(currentNote.isFavorite)
                val msg = if (currentNote.isFavorite) "Added to Favorites" else "Removed from Favorites"
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }

            binding.btnDelete.setOnClickListener {
                NotesRepository.deleteNote(currentNote.id)
                Toast.makeText(this, "Note Deleted", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnEdit.setOnClickListener {
            Toast.makeText(this, "Edit feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        binding.btnShare.setOnClickListener {
            Toast.makeText(this, "Sharing feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateFavoriteIcon(isFavorite: Boolean) {
        if (isFavorite) {
            binding.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            binding.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off)
        }
    }
}
