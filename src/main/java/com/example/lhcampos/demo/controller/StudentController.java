package com.example.lhcampos.demo.controller;

import com.example.lhcampos.demo.model.Student;
import com.example.lhcampos.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        // Retorna 200 OK com o objeto criado
        return ResponseEntity.ok(service.registerStudent(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }
}
