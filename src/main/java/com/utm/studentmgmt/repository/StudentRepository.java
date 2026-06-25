package com.utm.studentmgmt.repository;

import com.utm.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByNameContainingIgnoreCaseOrMatricNoContainingIgnoreCase(String name, String matricNo);
}
