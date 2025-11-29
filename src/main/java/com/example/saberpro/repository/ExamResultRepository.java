package com.example.saberpro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.saberpro.model.ExamResult;
import com.example.saberpro.model.Student;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {
    List<ExamResult> findByStudent(Student student);
}
