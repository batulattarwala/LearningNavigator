package com.crio.learning_navigator.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

public class SubjectRequest {
    @Setter
    @Getter
    @JsonProperty("subjectName")
  private String name;  
}
