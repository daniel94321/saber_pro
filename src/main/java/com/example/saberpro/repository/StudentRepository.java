package com.example.saberpro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.saberpro.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}
