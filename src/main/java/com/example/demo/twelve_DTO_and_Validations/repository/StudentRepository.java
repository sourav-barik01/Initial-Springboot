package com.example.demo.twelve_DTO_and_Validations.repository;

import com.example.demo.twelve_DTO_and_Validations.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Only fetch students that are NOT deleted
    List<Student> findByIsDeletedFalse();
    Optional<Student> findByIdAndIsDeletedFalse(Long id);
}
