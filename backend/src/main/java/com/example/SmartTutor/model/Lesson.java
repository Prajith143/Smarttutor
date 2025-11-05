package com.example.SmartTutor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
    private String lessonId;
    private String title;
    private String description;
    private String videoUrl;
    private String content;
    private List<Resource> resources;
    private int order;
}
