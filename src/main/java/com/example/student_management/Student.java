package com.example.student_management;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int marks;
    private int attend;

    public Student(){

    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getMarks(){
        return marks;
    }
    public int getAttend(){
        return attend;
    }

    public void setId(Long u){
        id = u;
    }
    public void setName(String s){
        name = s;
    }
    public void setMarks(int u){
        marks = u;
    }
    public void setAttend(int u){
        attend = u;
    }
}
