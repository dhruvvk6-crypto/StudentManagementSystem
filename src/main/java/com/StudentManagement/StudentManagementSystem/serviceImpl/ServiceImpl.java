package com.StudentManagement.StudentManagementSystem.serviceImpl;

import com.StudentManagement.StudentManagementSystem.entity.Student;
import com.StudentManagement.StudentManagementSystem.repository.StudentRepository;
import com.StudentManagement.StudentManagementSystem.service.StudenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImpl implements StudenService {
    @Autowired
  private   StudentRepository studentRepository;
    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student getById(int id) {
        return studentRepository.findById(id).get();
    }

    @Override
    public void deleteById(int id) {
        studentRepository.deleteById(id);
    }
}
