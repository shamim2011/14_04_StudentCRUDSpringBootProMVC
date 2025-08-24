package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{
	@Autowired
	StudentRepository srepo;

	@Override
	public String addStudent(Student s) {
		srepo.save(s);
		return "createStudentSuccess";
	}

	@Override
	public List<Student> fetchAllStudent() {
		List<Student> sObj = srepo.findAll();
		return sObj;
	}

	@Override
	public String updateStudent(Student s) {
	    if (srepo.existsById(s.getRoll())) {
	        Student existing = srepo.findById(s.getRoll()).get();
	        existing.setName(s.getName());   // update name
	        existing.setMarks(s.getMarks()); // update marks
	        srepo.save(existing);            // save updated student
	        return "updateSuccess";
	    } else {
	        return "Student not found!";
	    }
	}

	@Override 
	public String deleteStudent(String roll) {
		if (srepo.existsById(roll)) {
            srepo.deleteById(roll);
            return "deleteStudSuccess";
        }
        return "Student not found!";
		
	}
	
	
}
