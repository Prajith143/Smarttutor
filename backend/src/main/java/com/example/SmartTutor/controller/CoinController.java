package com.example.SmartTutor.controller;

import com.example.SmartTutor.model.users.Student;
import com.example.SmartTutor.service.CoinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/coins")
public class CoinController {

    @Autowired
    private CoinService coinService;

    @PostMapping("/earn")
    public String earnCoins(@RequestParam String studentId, @RequestParam int amount) {
        return coinService.addCoins(studentId, amount);
    }

    @PostMapping("/spend")
    public String spendCoins(@RequestParam String studentId, @RequestParam int amount, @RequestParam String lessonId) {
        return coinService.spendCoins(studentId, amount, lessonId);
    }

    @PostMapping("/complete")
    public String completeLesson(@RequestParam String studentId, @RequestParam String lessonId, @RequestParam int rewardCoins) {
        return coinService.completeLesson(studentId, lessonId, rewardCoins);
    }

    @GetMapping("/student")
    public Optional<Student> getStudent(@RequestParam String studentId) {
        return coinService.getStudent(studentId);
    }
}
