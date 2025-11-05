package com.example.SmartTutor.controller;

import com.example.SmartTutor.model.GradeSubjects;
import com.example.SmartTutor.model.Lesson;
import com.example.SmartTutor.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {
    private final SubjectService subjectService;

    // ✅ Get subjects by grade
    @GetMapping("/{grade}")
    public ResponseEntity<GradeSubjects> getSubjectsByGrade(@PathVariable String grade) {
        return ResponseEntity.ok(subjectService.getSubjectsByGrade(grade));
    }

    // ✅ Add a lesson to a subject (no subtopic)
    @PostMapping("/{grade}/{subjectName}/lessons")
    public ResponseEntity<GradeSubjects> addLesson(
            @PathVariable String grade,
            @PathVariable String subjectName,
            @RequestBody Lesson lesson
    ) {
        return ResponseEntity.ok(subjectService.addLesson(grade, subjectName, lesson));
    }

    // ✅ Update a lesson in a subject (no subtopic)
    @PutMapping("/{grade}/{subjectName}/lessons/{lessonId}")
    public ResponseEntity<GradeSubjects> updateLesson(
            @PathVariable String grade,
            @PathVariable String subjectName,
            @PathVariable String lessonId,
            @RequestBody Lesson updatedLesson
    ) {
        updatedLesson.setLessonId(lessonId);
        return ResponseEntity.ok(subjectService.updateLesson(grade, subjectName, updatedLesson));
    }
    // ✅ Add multiple lessons to a subject
    @PostMapping("/{grade}/{subjectName}/lessons/batch")
    public ResponseEntity<GradeSubjects> addMultipleLessons(
            @PathVariable String grade,
            @PathVariable String subjectName,
            @RequestBody List<Lesson> lessons
    ) {
        return ResponseEntity.ok(subjectService.addMultipleLessons(grade, subjectName, lessons));
    }


    // ✅ Optional: Get a single lesson by ID
    @GetMapping("/{grade}/{subjectName}/lessons/{lessonId}")
    public ResponseEntity<Lesson> getLesson(
            @PathVariable String grade,
            @PathVariable String subjectName,
            @PathVariable String lessonId
    ) {
        GradeSubjects gradeSubjects = subjectService.getSubjectsByGrade(grade);

        Lesson lesson = gradeSubjects.getSubjects().stream()
                .filter(s -> s.getName().equalsIgnoreCase(subjectName))
                .flatMap(s -> s.getLessons().stream())
                .filter(l -> l.getLessonId().equalsIgnoreCase(lessonId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));

        return ResponseEntity.ok(lesson);
    }
}
