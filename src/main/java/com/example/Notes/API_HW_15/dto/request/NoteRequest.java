package com.example.Notes.API_HW_15.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequest {
    @NotBlank
    private String title;
    private String content;
}
