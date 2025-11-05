package com.example.SmartTutor.service;

import com.example.SmartTutor.model.Progress;
import com.example.SmartTutor.model.users.Student;
import com.example.SmartTutor.repository.ProgressRepository;
import com.example.SmartTutor.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final StudentRepository studentRepository;

    public Progress saveProgress(Progress progress, String studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        progress.setStudent(student);
        progress.setLastUpdated(LocalDateTime.now());

        return progressRepository.save(progress);
    }

    public List<Progress> getProgressByStudent(String studentId) {
        return progressRepository.findByStudentId(studentId);
    }

    public Progress updateProgress(String id, Progress updatedProgress) {
        Progress existing = progressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Progress not found"));
        existing.setCompletedLessons(updatedProgress.getCompletedLessons());
        existing.setTotalLessons(updatedProgress.getTotalLessons());
        existing.setPercentage(updatedProgress.getPercentage());
        existing.setStatus(updatedProgress.getStatus());
        existing.setLastUpdated(LocalDateTime.now());
        return progressRepository.save(existing);
    }
}
