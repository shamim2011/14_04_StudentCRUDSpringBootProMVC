package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	StudentService sserv;
	
	@GetMapping("/map-Student")
	public String mapStudent() {
		return "createStudent";
	}
	@GetMapping("/map-delete")
	public String mapDelete() {
		return "deleteStudent"; 
	}
	@GetMapping("/map-update")
	public String mapUpdate() {
		return "updateStudent"; 
	}
	@PostMapping("/addStudent")
	public String addStudent(@ModelAttribute Student s) {
		String msg = sserv.addStudent(s);
		return msg;
	}
	@GetMapping("/readStudent")
	public String fetchAllStudent(Model model) {
		// Fetching the data from service
		List<Student> Stdvalues = sserv.fetchAllStudent();
		// Put the data into the model
		model.addAttribute("students", Stdvalues);
		// Send the data to html file
		return "viewAllStudent"; 
	}
	@PostMapping("/updateStudent")   // This will work, but HTML forms only support GET and POST by default.
	public String updateStudent(@ModelAttribute Student s) {
	    String msg = sserv.updateStudent(s);
	    return msg;
	}
	@PostMapping("/deleteStudent") 
	public String deleteStudent(@RequestParam String roll) {
		String msg = sserv.deleteStudent(roll);
		return msg;
	}
}
