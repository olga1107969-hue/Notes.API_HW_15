package com.example.Notes.API_HW_15.repository; // Должно быть именно так

import com.example.Notes.API_HW_15.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUserIdAndTitleContainingIgnoreCaseOrContentContainingIgnoreCase(Long userId, String title, String content);
    List<Note> findAllByIsPublicTrue();
    List<Note> findAllByUserId(Long userId);
}