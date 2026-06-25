package com.utm.studentmgmt.controller;

import com.utm.studentmgmt.model.Student;
import com.utm.studentmgmt.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * RESTful web-services.
 * Exposes TWO student functionalities as JSON endpoints:
 *   - GET  /api/students       -> retrieve all students (list functionality)
 *   - POST /api/students       -> create a new student (add functionality)
 *
 * Bonus endpoints (GET by id, PUT, DELETE) are included to make
 * the API consistent and easy to test with Postman/curl.
 */
@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    private final StudentService service;

    public StudentRestController(StudentService service) {
        this.service = service;
    }

    // REST 1: GET all students (JSON)
    @GetMapping
    public List<Student> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // REST 2: POST create student (JSON)
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
        Student saved = service.save(student);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id,
                                          @Valid @RequestBody Student student) {
        return service.findById(id)
                .map(existing -> {
                    student.setId(id);
                    return ResponseEntity.ok(service.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
