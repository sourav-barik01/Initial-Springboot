package com.example.demo.twelve_DTO_and_Validations.mapper;

import com.example.demo.twelve_DTO_and_Validations.dto.StudentRequestDTO;
import com.example.demo.twelve_DTO_and_Validations.dto.StudentResponseDTO;
import com.example.demo.twelve_DTO_and_Validations.model.Student;

public class StudentMapperConversion {
    public Student toEntity(StudentRequestDTO dto){
        Student student = new Student();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setCourse(dto.getCourse());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setEmail(dto.getEmail());
        student.setDeleted(false);   // always false on creation — client can never set this
        return student;
    }

    public StudentResponseDTO toResponseDto(Student student){
        StudentResponseDTO responseDTO = new StudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setPhoneNumber(student.getCourse());
        responseDTO.setPhoneNumber(student.getPhoneNumber());
        return responseDTO;
    }
}
