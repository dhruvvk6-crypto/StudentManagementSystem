package com.StudentManagement.StudentManagementSystem.service;

import com.StudentManagement.StudentManagementSystem.entity.Student;

import java.util.List;

public interface StudenService {

    public List<Student>getAllStudents();

    public Student saveStudent(Student student);

    public Student getById(int id);
    public void deleteById(int id);

}
