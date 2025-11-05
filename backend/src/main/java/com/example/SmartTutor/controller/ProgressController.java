package com.example.SmartTutor.controller;

import com.example.SmartTutor.model.Progress;
import com.example.SmartTutor.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    // Save Progress for a Student
    @PostMapping("/{studentId}")
    public Progress saveProgress(@PathVariable String studentId, @RequestBody Progress progress) {
        return progressService.saveProgress(progress, studentId);
    }

    // Get Progress by Student
    @GetMapping("/{studentId}")
    public List<Progress> getStudentProgress(@PathVariable String studentId) {
        return progressService.getProgressByStudent(studentId);
    }

    // Update Progress
    @PutMapping("/{id}")
    public Progress updateProgress(@PathVariable String id, @RequestBody Progress updatedProgress) {
        return progressService.updateProgress(id, updatedProgress);
    }
}
