package com.example.demo.twelve_DTO_and_Validations.service;

import com.example.demo.twelve_DTO_and_Validations.dto.StudentRequestDTO;
import com.example.demo.twelve_DTO_and_Validations.dto.StudentResponseDTO;
import com.example.demo.twelve_DTO_and_Validations.exceptions.StudentNotFoundException;
import com.example.demo.twelve_DTO_and_Validations.mapper.StudentMapperConversion;
import com.example.demo.twelve_DTO_and_Validations.model.Student;
import com.example.demo.twelve_DTO_and_Validations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapperConversion studentMapperConversion;
    public StudentService(StudentMapperConversion studentMapperConversion, StudentRepository studentRepository){
        this.studentMapperConversion = studentMapperConversion;
        this.studentRepository = studentRepository;
    }

    // Create
    public StudentResponseDTO createStudent(StudentRequestDTO dto){
        Student student = studentMapperConversion.toEntity(dto);
        Student saved = studentRepository.save(student);
        return studentMapperConversion.toResponseDto(saved);
    }

    // Read
    public List<StudentResponseDTO> getAllStudents(){
        return studentRepository.findByIsDeletedFalse()
                .stream()
                .map(studentMapperConversion::toResponseDto)
                .toList();    // changed from findAll();
    }

    public StudentResponseDTO getStudentById(Long id){
        Student student = studentRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return studentMapperConversion.toResponseDto(student);
    }

    // Update
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto){
        Student existing = studentRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        existing.setName(dto.getName());
        existing.setAge(dto.getAge());
        existing.setCourse(dto.getCourse());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setEmail(dto.getEmail());
        Student updated = studentRepository.save(existing);
        return studentMapperConversion.toResponseDto(updated);
    }

    // Delete
    public void deleteStudent(Long id){
        Student existing = studentRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        existing.setDeleted(true);
        studentRepository.save(existing);
    }
}
