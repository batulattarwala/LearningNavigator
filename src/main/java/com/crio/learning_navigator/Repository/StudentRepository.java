package com.crio.learning_navigator.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.crio.learning_navigator.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>
{
  
}

