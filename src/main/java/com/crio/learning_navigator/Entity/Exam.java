package com.crio.learning_navigator.Entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.hibernate.annotations.ManyToAny;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table
@Data
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int examId; //(Unique Identifier)
@ManyToOne
private Subject subject; //Subject for the Exam
@ManyToMany(mappedBy="exams")
private Set<Student>students;
public Exam(){
    students=new HashSet<>();
}
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Exam exam = (Exam) o;
    return examId == exam.examId;
}

@Override
public int hashCode() {
    return Objects.hash(examId);
}
}
