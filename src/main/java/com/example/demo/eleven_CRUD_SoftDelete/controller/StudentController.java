package com.example.demo.eleven_CRUD_SoftDelete.controller;
import com.example.demo.eleven_CRUD_SoftDelete.model.Student;
import com.example.demo.eleven_CRUD_SoftDelete.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // Create
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student saved = studentService.createStudent(student);
        return ResponseEntity.status(201).body(saved);
    }

    // Read
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
        Student student = studentService.getStudentById(id);
        return ResponseEntity.status(200).body(student);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student update = studentService.updateStudent(id, student);
        return ResponseEntity.status(201).body(update);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
