package com.example.SmartTutor.service;

import com.example.SmartTutor.model.GradeSubjects;
import com.example.SmartTutor.model.Lesson;
import com.example.SmartTutor.model.Subject;
import com.example.SmartTutor.repository.GradeSubjectsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final GradeSubjectsRepository gradeSubjectsRepository;

    // ✅ Get all subjects for a grade
    public GradeSubjects getSubjectsByGrade(String grade) {
        return gradeSubjectsRepository.findByGrade(grade)
                .orElseThrow(() -> new RuntimeException("No subjects found for grade: " + grade));
    }

    // ✅ Add one lesson to a subject
    public GradeSubjects addLesson(String grade, String subjectName, Lesson lesson) {
        GradeSubjects gradeSubjects = getSubjectsByGrade(grade);

        Subject subject = gradeSubjects.getSubjects().stream()
                .filter(s -> s.getName().equalsIgnoreCase(subjectName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Subject not found: " + subjectName));

        if (subject.getLessons() == null) {
            subject.setLessons(new ArrayList<>());
        }

        // Auto-generate ID if missing
        if (lesson.getLessonId() == null || lesson.getLessonId().isBlank()) {
            lesson.setLessonId(UUID.randomUUID().toString());
        }

        // Prevent duplicates
        boolean exists = subject.getLessons().stream()
                .anyMatch(existing -> existing.getLessonId().equalsIgnoreCase(lesson.getLessonId()));

        if (exists) {
            throw new RuntimeException("Lesson with ID " + lesson.getLessonId() + " already exists.");
        }

        subject.getLessons().add(lesson);

        return gradeSubjectsRepository.save(gradeSubjects);
    }

    // ✅ Add multiple lessons to a subject
    public GradeSubjects addMultipleLessons(String grade, String subjectName, List<Lesson> lessons) {
        GradeSubjects gradeSubjects = getSubjectsByGrade(grade);

        Subject subject = gradeSubjects.getSubjects().stream()
                .filter(s -> s.getName().equalsIgnoreCase(subjectName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Subject not found: " + subjectName));

        if (subject.getLessons() == null) {
            subject.setLessons(new ArrayList<>());
        }

        for (Lesson lesson : lessons) {
            if (lesson.getLessonId() == null || lesson.getLessonId().isBlank()) {
                lesson.setLessonId(UUID.randomUUID().toString());
            }

            boolean exists = subject.getLessons().stream()
                    .anyMatch(existing -> existing.getLessonId().equalsIgnoreCase(lesson.getLessonId()));

            if (!exists) {
                subject.getLessons().add(lesson);
            }
        }

        return gradeSubjectsRepository.save(gradeSubjects);
    }

    // ✅ Update an existing lesson
    public GradeSubjects updateLesson(String grade, String subjectName, Lesson updatedLesson) {
        GradeSubjects gradeSubjects = getSubjectsByGrade(grade);

        Subject subject = gradeSubjects.getSubjects().stream()
                .filter(s -> s.getName().equalsIgnoreCase(subjectName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Subject not found: " + subjectName));

        if (subject.getLessons() == null || subject.getLessons().isEmpty()) {
            throw new RuntimeException("No lessons found for subject: " + subjectName);
        }

        boolean updated = false;
        for (int i = 0; i < subject.getLessons().size(); i++) {
            if (subject.getLessons().get(i).getLessonId().equalsIgnoreCase(updatedLesson.getLessonId())) {
                subject.getLessons().set(i, updatedLesson);
                updated = true;
                break;
            }
        }

        if (!updated) {
            throw new RuntimeException("Lesson not found with ID: " + updatedLesson.getLessonId());
        }

        return gradeSubjectsRepository.save(gradeSubjects);
    }

    // ✅ Delete a lesson from a subject
    public GradeSubjects deleteLesson(String grade, String subjectName, String lessonId) {
        GradeSubjects gradeSubjects = getSubjectsByGrade(grade);

        Subject subject = gradeSubjects.getSubjects().stream()
                .filter(s -> s.getName().equalsIgnoreCase(subjectName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Subject not found: " + subjectName));

        if (subject.getLessons() == null) {
            throw new RuntimeException("No lessons to delete in subject: " + subjectName);
        }

        boolean removed = subject.getLessons().removeIf(
                lesson -> lesson.getLessonId().equalsIgnoreCase(lessonId)
        );

        if (!removed) {
            throw new RuntimeException("Lesson not found with ID: " + lessonId);
        }

        return gradeSubjectsRepository.save(gradeSubjects);
    }
}
