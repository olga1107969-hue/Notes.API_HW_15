package com.example.Notes.API_HW_15.controller;

import com.example.Notes.API_HW_15.entity.Note;
import com.example.Notes.API_HW_15.entity.User;
import com.example.Notes.API_HW_15.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// homework 15 change
@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteRepository noteRepository;

    @GetMapping
    public List<Note> getNotes(@RequestParam(required = false) String search, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        if (search != null && !search.isEmpty()) {
            return noteRepository.findByUserIdAndTitleContainingIgnoreCaseOrContentContainingIgnoreCase(user.getId(), search, search);
        }
        return noteRepository.findAllByUserId(user.getId());
    }

    @GetMapping("/public")
    public List<Note> getPublicNotes() {
        return noteRepository.findAllByIsPublicTrue();
    }

    @PostMapping
    public Note createNote(@RequestBody Note note, Authentication authentication) {
        note.setUser((User) authentication.getPrincipal());
        return noteRepository.save(note);
    }
}