package com.edu.quick_notes_api.controller;
import com.edu.quick_notes_api.entity.Note;
import com.edu.quick_notes_api.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {
    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @PostMapping
    public Note createNote(@RequestBody Note note) {
        if (note.getTitle() == null || note.getTitle().trim().isEmpty()) {
            throw new RuntimeException("El titulo no puede estar vacio");
        }
        return noteRepository.save(note);
    }

    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable Long id) {
        return noteRepository.findById(id).get();
    }
}
