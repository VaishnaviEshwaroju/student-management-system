package com.example.student_management;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import java.util.*;

@RestController
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService ss){
        studentService = ss;
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student s){
        return studentService.addStudent(s);
    }

    @GetMapping("/students")
    public List<Student> retrieve(){
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public Optional<Student> getByid(@PathVariable Long id){
        return studentService.getStudentById(id);
    }
    
    @DeleteMapping("/students/{id}")
    public void delete(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

    @PutMapping("/students/{id}")
     public Student update(@RequestBody Student s,@PathVariable Long id){
        s.setId(id);
        return studentService.updateStudent(s,id);
    }

}
