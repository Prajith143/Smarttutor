package com.example.SmartTutor.model.users;

import com.example.SmartTutor.model.GradeSubjects;
import com.example.SmartTutor.model.Role;
import com.example.SmartTutor.model.User;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Student extends User {

    @Field("studentId")
    private String studentId;

    private String name;
    private String classLevel;
    private String parentPhoneNumber;
    private String parentId;
    private String schoolId;
    private String schoolName;

    private GradeSubjects gradeSubjects;

    // 🪙 Reward System Fields
    private int coins = 0; // total earned coins
    private int points = 0; // can still use points separately (e.g., leaderboard)

    private List<String> unlockedLessons = new ArrayList<>(); // lessonIds unlocked by student
    private List<String> completedLessons = new ArrayList<>(); // lessons completed
    private List<String> completedQuizzes = new ArrayList<>();

    public Student(String username, String email, String password,
                   String name, String classLevel, String parentId,
                   String schoolId, String schoolName) {
        super(username, email, password, Role.STUDENT);
        this.name = name;
        this.classLevel = classLevel;
        this.coins = 0;
        this.points = 0;
        this.parentId = parentId;
        this.schoolId = schoolId;
        this.schoolName = schoolName;
    }

    // Optional helper methods
    public void addCoins(int amount) {
        this.coins += amount;
    }

    public boolean spendCoins(int amount) {
        if (this.coins >= amount) {
            this.coins -= amount;
            return true;
        }
        return false;
    }


    public void unlockLesson(String lessonId) {
        if (!unlockedLessons.contains(lessonId)) {
            unlockedLessons.add(lessonId);
        }
    }

    public void completeLesson(String lessonId) {
        if (!completedLessons.contains(lessonId)) {
            completedLessons.add(lessonId);
        }
    }
}
