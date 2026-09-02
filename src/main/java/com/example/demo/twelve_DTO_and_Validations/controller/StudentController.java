package com.example.demo.twelve_DTO_and_Validations.controller;
import com.example.demo.twelve_DTO_and_Validations.dto.StudentRequestDTO;
import com.example.demo.twelve_DTO_and_Validations.dto.StudentResponseDTO;
import com.example.demo.twelve_DTO_and_Validations.model.Student;
import com.example.demo.twelve_DTO_and_Validations.service.StudentService;
import jakarta.validation.Valid;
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
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO dto){
        StudentResponseDTO created = studentService.createStudent(dto);
        return ResponseEntity.status(201).body(created);
    }

    // Read
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
        List<StudentResponseDTO> students = studentService.getAllStudents();
        return ResponseEntity.status(200).body(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id){
        StudentResponseDTO student = studentService.getStudentById(id);
        return ResponseEntity.status(200).body(student);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id, @Valid @RequestBody StudentRequestDTO dto){
        StudentResponseDTO update = studentService.updateStudent(id, dto);
        return ResponseEntity.status(201).body(update);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
