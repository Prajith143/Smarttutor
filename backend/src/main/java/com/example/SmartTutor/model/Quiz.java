package com.example.SmartTutor.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "quizzes")
public class Quiz {
    @Id
    private String quizId;     // Unique quiz ID, e.g., "PHY_L1_Q1"
    private String grade;      // e.g., "GRADE_10"
    private String lessonId;   // e.g., "PHY_L1"
    private String title;      // e.g., "Physics Fundamentals Quiz"
    private String type;       // e.g., "MCQ" or "True/False"
    private int rewardCoins;   // Reward coins for completing quiz
    private List<Question> questions; // List of quiz questions
}
