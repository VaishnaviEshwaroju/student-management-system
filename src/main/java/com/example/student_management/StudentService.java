package com.example.student_management;

import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public StudentService(StudentRepository sr){
        studentRepository = sr;
    }

    public Student addStudent(Student s){
       return studentRepository.save(s);
    }

    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }

    public Student updateStudent(Student s , Long id){
        if(studentRepository.existsById(id)){
        return studentRepository.save(s);
        }
        else{
            throw new RuntimeException("Student not found");
        }
    }

    public List<Student> getAllStudents(){
          return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id){
        return studentRepository.findById(id);
    }
}
