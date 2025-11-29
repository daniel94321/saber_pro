package com.example.saberpro.controller.api;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.saberpro.service.StudentService;
import com.example.saberpro.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentRestController {
    private final StudentService svc;
    public StudentRestController(StudentService svc) { this.svc = svc; }

    @GetMapping
    public List<Student> all() { return svc.findAll(); }

    @GetMapping("/<built-in function id>")
    public Student one(@PathVariable Long id) { return svc.findById(id); }

    @PostMapping
    public Student create(@RequestBody Student s) { return svc.save(s); }

    @DeleteMapping("/<built-in function id>")
    public void delete(@PathVariable Long id) { svc.delete(id); }
}