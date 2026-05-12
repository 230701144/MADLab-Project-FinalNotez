package com.example.finalnotez.models

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

object NotesRepository {
    private val db = FirebaseFirestore.getInstance()
    private val notesCollection = db.collection("notes")

    fun getNotes(onResult: (List<Note>) -> Unit) {
        notesCollection.orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    onResult(emptyList())
                    return@addSnapshotListener
                }
                val notes = value?.toObjects(Note::class.java) ?: emptyList()
                onResult(notes)
            }
    }

    fun addNote(note: Note) {
        val docRef = notesCollection.document()
        val noteWithId = note.copy(id = docRef.id)
        docRef.set(noteWithId)
    }

    fun getFavoriteNotes(onResult: (List<Note>) -> Unit) {
        notesCollection.whereEqualTo("isFavorite", true)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    onResult(emptyList())
                    return@addSnapshotListener
                }
                val notes = value?.toObjects(Note::class.java) ?: emptyList()
                onResult(notes)
            }
    }
    
    fun deleteNote(noteId: String) {
        notesCollection.document(noteId).delete()
    }

    fun updateNote(note: Note) {
        if (note.id.isNotEmpty()) {
            notesCollection.document(note.id).set(note)
        }
    }
}
