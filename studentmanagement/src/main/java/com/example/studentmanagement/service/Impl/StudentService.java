package com.example.studentmanagement.service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.IStudentService;

@Service
public class StudentService implements IStudentService {

    @Autowired
    private StudentRepository repository;

    @Override
    public Student createStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> getStudents() {
        return repository.findAll();
    }

    @Override
    public Student getStudentById(Integer id) {
        Optional<Student> student = repository.findById(id);
        return student.orElse(null);
    }

    @Override
    public Student updatestudent(int id, Student student) {

        Optional<Student> existingStudent = repository.findById(id);

        if (existingStudent.isPresent()) {

            Student updateStudent = existingStudent.get();

            updateStudent.setName(student.getName());
            updateStudent.setDepartment(student.getDepartment());

            return repository.save(updateStudent);
        }

        return null;
    }

    @Override
    public void Deletestudent(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }
}