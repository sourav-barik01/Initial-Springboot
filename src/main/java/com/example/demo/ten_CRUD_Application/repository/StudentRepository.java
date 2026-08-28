package com.example.demo.ten_CRUD_Application.repository;

import com.example.demo.ten_CRUD_Application.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
