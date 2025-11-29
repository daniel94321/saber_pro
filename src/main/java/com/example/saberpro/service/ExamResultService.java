package com.example.saberpro.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.saberpro.model.ExamResult;
import com.example.saberpro.repository.ExamResultRepository;

@Service
public class ExamResultService {
    private final ExamResultRepository repo;
    public ExamResultService(ExamResultRepository repo) {
        this.repo = repo;
    }
    public List<ExamResult> findAll() { return repo.findAll(); }
    public ExamResult save(ExamResult e) { return repo.save(e); }
    public ExamResult findById(Long id) { return repo.findById(id).orElse(null); }
    public void delete(Long id) { repo.deleteById(id); }
}
