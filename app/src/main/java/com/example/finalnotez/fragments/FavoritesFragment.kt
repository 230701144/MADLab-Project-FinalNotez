package com.example.finalnotez.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.finalnotez.NoteDetailsActivity
import com.example.finalnotez.adapters.NotesAdapter
import com.example.finalnotez.databinding.FragmentFavoritesBinding
import com.example.finalnotez.models.NotesRepository

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: NotesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = NotesAdapter(emptyList()) { note ->
            val intent = Intent(requireContext(), NoteDetailsActivity::class.java)
            intent.putExtra("note", note)
            startActivity(intent)
        }

        binding.rvFavoriteNotes.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvFavoriteNotes.adapter = adapter

        // Observe favorite notes from Firestore
        NotesRepository.getFavoriteNotes { notes ->
            adapter.updateNotes(notes)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
