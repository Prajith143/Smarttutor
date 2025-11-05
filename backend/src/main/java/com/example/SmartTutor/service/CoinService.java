package com.example.SmartTutor.service;

import com.example.SmartTutor.model.users.Student;
import com.example.SmartTutor.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CoinService {

    @Autowired
    private StudentRepository studentRepository;

    // Earn coins (e.g., for completing quizzes, lessons, etc.)
    public String addCoins(String studentId, int amount) {
        Optional<Student> studentOpt = studentRepository.findByStudentId(studentId);
        if (studentOpt.isEmpty()) {
            return "Student not found";
        }

        Student student = studentOpt.get();
        student.addCoins(amount);
        studentRepository.save(student);
        return "Added " + amount + " coins. Total: " + student.getCoins();
    }

    // Spend coins to unlock content
    public String spendCoins(String studentId, int amount, String lessonId) {
        Optional<Student> studentOpt = studentRepository.findByStudentId(studentId);
        if (studentOpt.isEmpty()) {
            return "Student not found";
        }

        Student student = studentOpt.get();
        if (student.spendCoins(amount)) {
            student.unlockLesson(lessonId);
            studentRepository.save(student);
            return "Unlocked lesson: " + lessonId + " by spending " + amount + " coins.";
        } else {
            return "Not enough coins!";
        }
    }

    // Mark lesson as completed and reward coins
    public String completeLesson(String studentId, String lessonId, int rewardCoins) {
        Optional<Student> studentOpt = studentRepository.findByStudentId(studentId);
        if (studentOpt.isEmpty()) {
            return "Student not found";
        }

        Student student = studentOpt.get();
        student.completeLesson(lessonId);
        student.addCoins(rewardCoins);
        studentRepository.save(student);
        return "Lesson completed: " + lessonId + ". Earned " + rewardCoins + " coins!";
    }

    // Fetch student coin info
    public Optional<Student> getStudent(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }
}
