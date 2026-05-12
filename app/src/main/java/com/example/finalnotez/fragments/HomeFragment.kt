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
import com.example.finalnotez.databinding.FragmentHomeBinding
import com.example.finalnotez.models.NotesRepository

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: NotesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = NotesAdapter(emptyList()) { note ->
            val intent = Intent(requireContext(), NoteDetailsActivity::class.java)
            intent.putExtra("note", note)
            startActivity(intent)
        }

        binding.rvNotes.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvNotes.adapter = adapter

        // Observe data from Firestore
        NotesRepository.getNotes { notes ->
            adapter.updateNotes(notes)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
