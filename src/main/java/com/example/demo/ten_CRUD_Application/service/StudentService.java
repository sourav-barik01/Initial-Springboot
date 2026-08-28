package com.example.demo.ten_CRUD_Application.service;

import com.example.demo.ten_CRUD_Application.model.Student;
import com.example.demo.ten_CRUD_Application.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // Create
    public Student createStudent(Student student){
        return studentRepository.save(student);
    }

    // Read
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Update
    public Student updateStudent(Long id, Student student){
        Student existing = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        existing.setEmail(student.getEmail());
        existing.setName(student.getEmail());
        existing.setRoll(student.getRoll());
        return studentRepository.save(existing);
    }

    // Delete
    public void deleteStudent(Long id){
        if(!studentRepository.existsById(id)){
            throw new RuntimeException("Student not found with id: " + id);
        } else {
            studentRepository.deleteById(id);
        }
    }
}
