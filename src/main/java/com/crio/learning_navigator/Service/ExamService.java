package com.crio.learning_navigator.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crio.learning_navigator.Dto.ExamDto;
import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;

@Service
public class ExamService {
@Autowired
SubjectRepository subjectRepository;
@Autowired
ExamRepository examRepository;
    public Optional<ExamDto> createExam(int subject_id) {
        // TODO Auto-generated method stub
        Optional<Subject> optSubject=subjectRepository.findById(subject_id);
         Exam exam=new Exam();
         if(optSubject.isPresent()){
        exam.setSubject(optSubject.get());
        exam=examRepository.save(exam);
        ExamDto examDto=new ExamDto();
        examDto.setId(exam.getExamId());
        examDto.setExamName(exam.getSubject().getSubjectName()+" EXAM");
        return Optional.of(examDto);
         }
         return Optional.empty();

        
    }
    public Optional<ExamDto> getExam(int exam_id) {
        Optional<Exam>optExam=examRepository.findById(exam_id);
        if(optExam.isEmpty()){
            return Optional.empty();
        }
        Exam exam=optExam.get();
        ExamDto examDto=new ExamDto();
        examDto.setId(exam.getExamId());
        examDto.setExamName(exam.getSubject().getSubjectName()+" EXAM");
        return Optional.of(examDto);
        // TODO Auto-generated method stub
    }
    public List<ExamDto> getAllExams() {
        // TODO Auto-generated method stub
        List<Exam>exams=examRepository.findAll();
        if(exams.isEmpty()){
            return List.of();
        }
        return exams.stream().map(exam->{
            ExamDto examDto=new ExamDto();
            examDto.setId(exam.getExamId());
            examDto.setExamName(exam.getSubject().getSubjectName()+" EXAM");
            return examDto;
        }).collect(Collectors.toList());
        
    }
    
}
