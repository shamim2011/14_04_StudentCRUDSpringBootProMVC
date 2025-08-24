package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentService {

	public String addStudent(Student s);
	
	public List<Student> fetchAllStudent();
	
	public String updateStudent(Student s);
	 
	public String deleteStudent(String roll);
}
