package com.example.demo.eleven_CRUD_SoftDelete.repository;

import com.example.demo.eleven_CRUD_SoftDelete.model.Student;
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
