package com.example.SmartTutor.service;

import com.example.SmartTutor.model.Quiz;
import com.example.SmartTutor.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;

    // ✅ Create quiz (each quiz is a separate doc)
    public Quiz addQuiz(Quiz quiz) {
        if (quiz.getQuizId() == null || quiz.getQuizId().isBlank()) {
            quiz.setQuizId(UUID.randomUUID().toString());
        }
        return quizRepository.save(quiz);
    }

    // ✅ Get all quizzes for a grade
    public List<Quiz> getQuizzesByGrade(String grade) {
        return quizRepository.findByGrade(grade);
    }
    public List<Quiz> getQuizzesByLesson(String lessonId) {
        return quizRepository.findByLessonId(lessonId);
    }

    // ✅ Get quiz by ID
    public Quiz getQuizById(String quizId) {
        return quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found: " + quizId));
    }

    // ✅ Update quiz
    public Quiz updateQuiz(String quizId, Quiz updatedQuiz) {
        Quiz existing = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found: " + quizId));

        updatedQuiz.setQuizId(existing.getQuizId());
        return quizRepository.save(updatedQuiz);
    }

    // ✅ Delete quiz
    public void deleteQuiz(String quizId) {
        quizRepository.deleteById(quizId);
    }
}
