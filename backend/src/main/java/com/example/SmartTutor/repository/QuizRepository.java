package com.example.SmartTutor.repository;

import com.example.SmartTutor.model.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface QuizRepository extends MongoRepository<Quiz, String> {
    List<Quiz> findByLessonId(String lessonId);
    List<Quiz> findByGrade(String grade);
}
