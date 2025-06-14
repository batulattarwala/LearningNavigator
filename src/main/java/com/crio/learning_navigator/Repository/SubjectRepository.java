package com.crio.learning_navigator.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crio.learning_navigator.Entity.Subject;
@Repository
public interface SubjectRepository extends JpaRepository<Subject,Integer>
{

}