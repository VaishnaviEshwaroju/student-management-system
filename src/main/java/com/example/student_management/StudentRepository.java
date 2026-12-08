package com.example.student_management;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository provides built-in database operations

public interface StudentRepository extends JpaRepository<Student,Long>{

}

// public class StudentRepository {
    
// }
