package com.example.demo.twelve_DTO_and_Validations.exceptions;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException(Long id){
        super("Student not found with id: " + id);
    }
}
