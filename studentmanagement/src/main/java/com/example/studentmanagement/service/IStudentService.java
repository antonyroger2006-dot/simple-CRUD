package com.example.studentmanagement.service;

import java.util.List;

import com.example.studentmanagement.entity.Student;

public interface IStudentService {

     Student createStudent(Student student);

     List<Student> getStudents();

     Student getStudentById(Integer id);

     Student updatestudent(int id, Student student);

     void Deletestudent(int id);
}