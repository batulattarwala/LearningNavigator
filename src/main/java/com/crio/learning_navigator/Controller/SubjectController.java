package com.crio.learning_navigator.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.learning_navigator.Dto.SubjectRequest;
import com.crio.learning_navigator.Dto.SubjectResponse;
import com.crio.learning_navigator.Service.SubjectService;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    SubjectService subjectService;
   @PostMapping
    public ResponseEntity<SubjectResponse> createSubject(@RequestBody SubjectRequest subjectRequest)
    {
      SubjectResponse subjectResponse=subjectService.createSubject(subjectRequest); 
      return ResponseEntity.status(201).body(subjectResponse);
    }
    @GetMapping("/{subject_id}")
    public ResponseEntity<SubjectResponse>getSubject(@PathVariable("subject_id") int subjectId){
      Optional<SubjectResponse> subjectResponse=subjectService.getSubject(subjectId);
      if(subjectResponse.isEmpty()){
        return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(subjectResponse.get());
    }
    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects(){
      Optional<List<SubjectResponse>> subjecOptionalResponses=subjectService.getAllSubjects();
      if(subjecOptionalResponses.isEmpty()){
        return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(subjecOptionalResponses.get());
    }
}

