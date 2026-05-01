package com.example.Notes.API_HW_15.service;

import com.example.Notes.API_HW_15.entity.Note;
import com.example.Notes.API_HW_15.repository.NoteRepository; // ВОТ ЭТА СТРОКА РЕШАЕТ ОШИБКУ
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository; // Теперь компилятор найдет этот символ

    public List<Note> findAllByUserId(Long userId) {
        return noteRepository.findAllByUserId(userId);
    }

    public List<Note> searchNotes(Long userId, String search) {
        return noteRepository.findByUserIdAndTitleContainingIgnoreCaseOrContentContainingIgnoreCase(userId, search, search);
    }

    public List<Note> findAllPublic() {
        return noteRepository.findAllByIsPublicTrue();
    }
}
