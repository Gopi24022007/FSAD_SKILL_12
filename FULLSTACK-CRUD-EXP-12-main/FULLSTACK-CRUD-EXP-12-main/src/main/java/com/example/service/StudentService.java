package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Student;
import com.example.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    // CREATE
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // READ
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // UPDATE
    public Student updateStudent(Long id, Student student) {

        Student s = repo.findById(id).orElse(null);

        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setCourse(student.getCourse());

        return repo.save(s);
    }

    // DELETE
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}