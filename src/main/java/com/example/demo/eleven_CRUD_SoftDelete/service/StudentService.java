package com.example.demo.eleven_CRUD_SoftDelete.service;

import com.example.demo.eleven_CRUD_SoftDelete.model.Student;
import com.example.demo.eleven_CRUD_SoftDelete.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){ this.studentRepository = studentRepository; }

    // Create
    public Student createStudent(Student student){
        student.setDeleted(false);   // explicit, defensive — even though entity defaults to false
        return studentRepository.save(student);
    }

    // Read
    public List<Student> getAllStudents(){
        return studentRepository.findByIsDeletedFalse();   // changed from findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Update
    public Student updateStudent(Long id, Student student){
        Student existing = getStudentById(id);    // already filters out deleted — can't "update" a deleted record
        existing.setEmail(student.getEmail());
        existing.setName(student.getEmail());
        existing.setRoll(student.getRoll());
        return studentRepository.save(existing);
    }

    // Delete
    public void deleteStudent(Long id){
        Student existing = getStudentById(id);   // throws if already deleted or doesn't exist
        existing.setDeleted(true);
        studentRepository.save(existing);         // UPDATE, not DELETE
    }
}
