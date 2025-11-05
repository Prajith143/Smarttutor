package com.example.SmartTutor.controller;

import com.example.SmartTutor.model.Quiz;
import com.example.SmartTutor.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    // ✅ Create a new quiz
    @PostMapping
    public ResponseEntity<Quiz> createQuiz(@RequestBody Quiz quiz) {
        return ResponseEntity.ok(quizService.addQuiz(quiz));
    }

    // ✅ Get all quizzes for a specific grade
    @GetMapping("/grade/{grade}")
    public ResponseEntity<List<Quiz>> getQuizzesByGrade(@PathVariable String grade) {
        return ResponseEntity.ok(quizService.getQuizzesByGrade(grade));
    }

    // ✅ Get all quizzes for a specific lesson (if you want this too)
    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<List<Quiz>> getQuizzesByLesson(@PathVariable String lessonId) {
        return ResponseEntity.ok(quizService.getQuizzesByLesson(lessonId));
    }

    // ✅ Get a single quiz by ID
    @GetMapping("/{quizId}")
    public ResponseEntity<Quiz> getQuiz(@PathVariable String quizId) {
        return ResponseEntity.ok(quizService.getQuizById(quizId));
    }

    // ✅ Update quiz by ID
    @PutMapping("/{quizId}")
    public ResponseEntity<Quiz> updateQuiz(@PathVariable String quizId, @RequestBody Quiz quiz) {
        return ResponseEntity.ok(quizService.updateQuiz(quizId, quiz));
    }

    // ✅ Delete quiz by ID
    @DeleteMapping("/{quizId}")
    public ResponseEntity<Void> deleteQuiz(@PathVariable String quizId) {
        quizService.deleteQuiz(quizId);
        return ResponseEntity.noContent().build();
    }
}
