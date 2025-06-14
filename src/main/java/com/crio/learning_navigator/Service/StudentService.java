package com.crio.learning_navigator.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crio.learning_navigator.Dto.ExamDto;
import com.crio.learning_navigator.Dto.StudentDto;
import com.crio.learning_navigator.Dto.StudentResponseDto;
import com.crio.learning_navigator.Dto.SubjectResponse;
import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.StudentRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;

@Service
public class StudentService {
@Autowired
StudentRepository studentRepository;
@Autowired
SubjectRepository subjectRepository;
@Autowired
ExamRepository examRepository;
    public StudentResponseDto createStudent(StudentDto studentDto) {
        // TODO Auto-generated method stub
        Student student=new Student();
        student.setName(studentDto.getName());
        studentRepository.save(student);
        StudentResponseDto studentResponseDto=new StudentResponseDto();
        studentResponseDto.setId(student.getId());
        studentResponseDto.setName((student.getName()));
studentResponseDto.setEnrolledSubjects(student.getSubjects().stream().map(subject -> {
        SubjectResponse sr = new SubjectResponse();
        sr.setId(subject.getId());
        sr.setSubjectName(subject.getSubjectName());
        return sr;
    }).collect(Collectors.toList()));
    studentResponseDto.setEnrolledExams(student.getExams().stream().map(exam -> {
        ExamDto ed = new ExamDto();
        ed.setId(exam.getExamId());
        ed.setExamName(exam.getSubject().getSubjectName() + " EXAM");
        return ed;
    }).collect(Collectors.toList()));
    return studentResponseDto;
}


/*public StudentResponseDto createStudent(StudentDto studentDto) {
    Student student = new Student();
    student.setName(studentDto.getName());
    studentRepository.save(student);
    
    StudentResponseDto response = new StudentResponseDto();
    response.setId(student.getId());
    response.setName(student.getName());
    response.setEnrolledSubjects(new ArrayList<>());
    response.setEnrolledExams(new ArrayList<>());
    return response;
}*/


    public Optional<StudentResponseDto> enrollInSubject(int studentId, int subjectId) {
        // TODO Auto-generated method stub
        Optional<Student> optStudent=studentRepository.findById(studentId);
        Optional<Subject >optSubject=subjectRepository.findById(subjectId);
        if(optStudent.isEmpty()|| optSubject.isEmpty()){
            return Optional.empty();
        }
        Student student=optStudent.get();
        Subject subject=optSubject.get();
        System.out.println("Fetched subject from DB: id=" + subject.getId() + ", name=" + subject.getSubjectName());
        if(!student.getSubjects().contains(subject)){
            
            student.getSubjects().add(subject);
            subject.getStudents().add(student);
            Student s=studentRepository.saveAndFlush(student);
            System.out.print(("Hello"));
            Subject su=subjectRepository.saveAndFlush(subject);
            StudentResponseDto studentResponseDto=mapToStudentResponseDto(s);
        return Optional.of(studentResponseDto);
        }else{
            //return Optional.ofNullable(null);
            //return Optional.of(new StudentResponseDto()); 
            // or a special marker object
            throw new DuplicateEnrollmentException("Duplicates");
        }
    }
    public Optional<StudentResponseDto> enrollInExam(int studentId, int examId) {
        // TODO Auto-generated method stub
        Optional<Student>optStudent=studentRepository.findById(studentId);
        Optional<Exam>optExam=examRepository.findById(examId);
        if(optStudent.isEmpty()|| optExam.isEmpty()){
            return Optional.empty();
        }
        Student student=optStudent.get();
        Exam exam=optExam.get();
        if(!student.getSubjects().contains(exam.getSubject())){
            return Optional.empty();
        }
        if(!student.getExams().contains(exam))
        {
            student.getExams().add(exam);
            Student updatedStudent=studentRepository.save(student);
            StudentResponseDto studentResponseDto=mapToStudentResponseDto(updatedStudent);
            return Optional.of(studentResponseDto);
        }
       throw new DuplicateEnrollmentException("DuplicateEnrollment");
       //return Optional.of(new StudentResponseDto()); // or a special marker object
    }
    public Optional<StudentResponseDto> getStudent(int studentId) {
    Optional<Student> optStudent = studentRepository.findById(studentId);
    if (optStudent.isEmpty()) {
        return Optional.empty();
    }
    Student student = optStudent.get();
    StudentResponseDto dto = new StudentResponseDto();
    dto.setId(student.getId());
    dto.setName(student.getName());

    // Map subjects
    List<SubjectResponse> subjectDtos = student.getSubjects().stream().map(subject -> {
        SubjectResponse sd = new SubjectResponse();
        sd.setId(subject.getId());
        sd.setSubjectName(subject.getSubjectName());
        return sd;
    }).collect(Collectors.toList());
    dto.setEnrolledSubjects(subjectDtos);

    // Map exams
    List<ExamDto> examDtos = student.getExams().stream().map(exam -> {
        ExamDto ed = new ExamDto();
        ed.setId(exam.getExamId());
        if (exam.getSubject() != null) {
        ed.setExamName(exam.getSubject().getSubjectName() + " EXAM");
    } else {
        ed.setExamName("Unknown Subject EXAM");
    }
        //ed.setExamName(exam.getSubject().getSubjectName() + " EXAM");
        return ed;
    }).collect(Collectors.toList());
    dto.setEnrolledExams(examDtos);

    return Optional.of(dto);
}
    public Optional<List<StudentResponseDto>> getAllStudents() {
        // TODO Auto-generated method stub
        List<Student>student=studentRepository.findAll();
        //List<Student> student = studentRepository.findAllWithSubjectsAndExams();
        if(student.isEmpty()){
            return Optional.empty();
        }
        List<StudentResponseDto> studentResponseDtos= student.stream().map(s->{
            StudentResponseDto studentResponseDto=new StudentResponseDto();
            studentResponseDto.setId(s.getId());
            studentResponseDto.setName(s.getName());
            List<SubjectResponse> subjectResponses=s.getSubjects().stream().map(subject->{
                SubjectResponse subjectResponse=new SubjectResponse();
                 subjectResponse.setId(subject.getId());
        subjectResponse.setSubjectName(subject.getSubjectName());
        return subjectResponse;
    }).collect(Collectors.toList());
    studentResponseDto.setEnrolledSubjects(subjectResponses);

    List<ExamDto> examDtos = s.getExams().stream().map(exam -> {
        ExamDto ed = new ExamDto();
        ed.setId(exam.getExamId());
        ed.setExamName(exam.getSubject().getSubjectName() + " EXAM");
        return ed;
    }).collect(Collectors.toList());
    studentResponseDto.setEnrolledExams(examDtos);
            
return studentResponseDto;
        }).collect(Collectors.toList());
        return Optional.of(studentResponseDtos);
    }
    public StudentResponseDto mapToStudentResponseDto(Student student) {
    StudentResponseDto dto = new StudentResponseDto();
    dto.setId(student.getId());
    dto.setName(student.getName());
    dto.setEnrolledSubjects(student.getSubjects().stream().map(subject -> {
        SubjectResponse sr = new SubjectResponse();
        sr.setId(subject.getId());
        sr.setSubjectName(subject.getSubjectName());
        return sr;
    }).collect(Collectors.toList()));
    dto.setEnrolledExams(student.getExams().stream().map(exam -> {
        ExamDto ed = new ExamDto();
        ed.setId(exam.getExamId());
        ed.setExamName(exam.getSubject().getSubjectName() + " EXAM");
        return ed;
    }).collect(Collectors.toList()));
    return dto;
}
}
