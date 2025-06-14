package com.crio.learning_navigator.Dto;

import java.util.List;

import lombok.Data;
@Data
public class StudentResponseDto {
    private int id;
    private String name;
    private List<SubjectResponse> enrolledSubjects;
    private List<ExamDto> enrolledExams;
    // getters and setters
}
