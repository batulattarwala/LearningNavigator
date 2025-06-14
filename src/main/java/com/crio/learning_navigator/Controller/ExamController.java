package com.crio.learning_navigator.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.learning_navigator.Dto.ExamDto;
import com.crio.learning_navigator.Service.ExamService;

@RestController

public class ExamController {
    @Autowired
    ExamService examService;
    @PostMapping("/exams/subjects/{subject_id}")
    public ResponseEntity<ExamDto>createExam(@PathVariable("subject_id")  int subject_id){
         Optional<ExamDto> optexamDto=examService.createExam(subject_id);
         if(optexamDto.isEmpty()){
            return ResponseEntity.notFound().build();
         }
         return ResponseEntity.status(201).body(optexamDto.get());
    }
    @GetMapping("/exams/{exam_id}")
    public ResponseEntity<ExamDto> getExam(@PathVariable int exam_id){
    Optional<ExamDto> optexamDto=examService.getExam(exam_id);
    if(optexamDto.isEmpty()){
        return ResponseEntity.notFound().build();

    }
    return ResponseEntity.ok(optexamDto.get());
    }
    @GetMapping("/exams")
    public ResponseEntity<List<ExamDto>>getAllExams()
    {
        List<ExamDto> examDtos=examService.getAllExams();
        if(examDtos.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(examDtos);
    }

}
