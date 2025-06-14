package com.crio.learning_navigator.Entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table
@Data
public class Subject {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String subjectName;
@ManyToMany(mappedBy="subjects")
private Set<Student>students;
public Subject(){
    students=new HashSet<>();
}
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Subject subject = (Subject) o;
    return id == subject.id;
}

@Override
public int hashCode() {
    return Objects.hash(id);
}
}
