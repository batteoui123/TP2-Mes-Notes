package com.example.mynotes.data;

import com.example.mynotes.model.Note;
import java.util.ArrayList;
import java.util.List;

public class NoteRepository {
    private static NoteRepository instance;
    private List<Note> notes;

    private NoteRepository() {
        notes = new ArrayList<>();
        // Sample data
        notes.add(new Note("Sample Note", "This is a description", "2023-10-27", "High"));
    }

    public static synchronized NoteRepository getInstance() {
        if (instance == null) {
            instance = new NoteRepository();
        }
        return instance;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void addNote(Note note) {
        notes.add(note);
    }
}
