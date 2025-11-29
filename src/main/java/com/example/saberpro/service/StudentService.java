package com.example.saberpro.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.saberpro.model.Student;
import com.example.saberpro.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }
    public List<Student> findAll() { return repo.findAll(); }
    public Student save(Student s) { return repo.save(s); }
    public Student findById(Long id) { return repo.findById(id).orElse(null); }
    public void delete(Long id) { repo.deleteById(id); }
}
