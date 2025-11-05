package com.example.SmartTutor.model;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {
    private String q;                // Question text
    private List<String> options;    // List of options (can be null for True/False)
    private String answer;           // Correct answer
}
