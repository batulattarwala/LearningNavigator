package com.crio.learning_navigator.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crio.learning_navigator.Dto.SubjectRequest;
import com.crio.learning_navigator.Dto.SubjectResponse;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Repository.SubjectRepository;

@Service
public class SubjectService {
    @Autowired
SubjectRepository subjectRepository;
    public SubjectResponse createSubject(SubjectRequest subjectRequest) {
        // TODO Auto-generated method stub
        Subject subject=new Subject();
        subject.setSubjectName(subjectRequest.getName());
         SubjectResponse subjectResponse=new SubjectResponse();
         subject=subjectRepository.save(subject);
            subjectResponse.setId(subject.getId());
            subjectResponse.setSubjectName(subject.getSubjectName());
            return subjectResponse;
    }
    public Optional<SubjectResponse> getSubject(int subjectId) {
        // TODO Auto-generated method stub
       Optional<Subject> optSubject=subjectRepository.findById(subjectId);
       if(optSubject.isEmpty()){
        return Optional.empty();
       }
         Subject subject=optSubject.get();
         SubjectResponse subjectResponse=new SubjectResponse();
         subjectResponse.setId(subject.getId());
         subjectResponse.setSubjectName(subject.getSubjectName());
         return Optional.of(subjectResponse);
    }
    public Optional<List<SubjectResponse>> getAllSubjects() {
        // TODO Auto-generated method stub
        List<Subject> subjects=subjectRepository.findAll();
        if(subjects.isEmpty()){
            return Optional.empty();
        }
        List<SubjectResponse> subjectResponses= subjects.stream().map(subject->{
            SubjectResponse subjectResponse=new SubjectResponse();
            subjectResponse.setId(subject.getId());
            subjectResponse.setSubjectName(subject.getSubjectName());
            return subjectResponse;
        }).collect(Collectors.toList());
        return Optional.of(subjectResponses);
    }
    
}
