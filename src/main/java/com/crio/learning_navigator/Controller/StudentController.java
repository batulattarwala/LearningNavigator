package com.crio.learning_navigator.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.learning_navigator.Dto.StudentDto;
import com.crio.learning_navigator.Dto.StudentResponseDto;
import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Service.DuplicateEnrollmentException;
import com.crio.learning_navigator.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;
    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody  StudentDto studentDto) {

        // Implement your logic here
        StudentResponseDto student=studentService.createStudent(studentDto);
        return ResponseEntity.status(201).body(student); // <-- 201 Created
    }
    @PostMapping("/{student_id}/subjects/{subject_id}")
    public ResponseEntity<?> enrollInSubject(@PathVariable("student_id") int studentId,@PathVariable("subject_id") int subjectId){
       try {
        Optional<StudentResponseDto>student=studentService.enrollInSubject(studentId,subjectId);
       
        if (student.isEmpty()) {
        return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(student.get());
       }catch(DuplicateEnrollmentException e)
       {
        return ResponseEntity.status(409).body(Map.of("message", "Student with id: " + studentId + " has already enrolled in subject"));
       }
    }

@PostMapping("/{student_id}/exams/{exam_id}")
public ResponseEntity<?> enrollInExam(@PathVariable("student_id")int studentId,@PathVariable("exam_id")int examId){
    try{
    Optional<StudentResponseDto> student=studentService.enrollInExam(studentId,examId);
     if ((student.isEmpty())){
       return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(student.get());
       }catch(DuplicateEnrollmentException e)
       {
        return ResponseEntity.status(409).body(Map.of("message", "Student with id: " + studentId + " has already enrolled for this particular exam with id: " + examId));
       }
    }  
@GetMapping("/{student_id}")
public ResponseEntity<StudentResponseDto> getStudent(@PathVariable("student_id")  int studentId){
    Optional<StudentResponseDto> student=studentService.getStudent(studentId);
if(student.isEmpty()){
    return ResponseEntity.notFound().build();
}
return ResponseEntity.ok(student.get());
}
@GetMapping
public ResponseEntity<List<StudentResponseDto>> getAllStudents()
{
    Optional<List<StudentResponseDto>>student=studentService.getAllStudents();
    if(student.isEmpty()){
        return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(student.get());
}
}
