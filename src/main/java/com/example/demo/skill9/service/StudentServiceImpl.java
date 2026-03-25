package com.example.demo.skill9.service;

import org.springframework.stereotype.Service;

import com.example.demo.skill9.exception.StudentNotFoundException;
import com.example.demo.skill9.model.Student;

@Service
public class StudentServiceImpl implements StudentService {

    @Override
    public Student getStudent(int id) {

        if (id == 1) {
            return new Student(1, "Brahmani", "CSE");
        } else if (id == 2) {
            return new Student(2, "Anjali", "CSE");
        } else {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
    }
}