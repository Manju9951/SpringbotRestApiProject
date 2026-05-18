package com.nit.SpringbotRestApiProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.SpringbotRestApiProject.entity.Student;
import com.nit.SpringbotRestApiProject.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	StudentService service;
	//1.fetch all student
	@GetMapping("/getAllStudents")
	public List<Student> fetchAllStudent()
	{
		return service.getAllStudent();
		
	}
	//2.fetchStudent
	@GetMapping("/getStudent/{id}")
	public Student getStudent(@PathVariable  int id) {
		return service.getStudent(id);
		
	}
	//3.save student
	@PostMapping("/saveStudent")
	public String saveStudent(@RequestBody Student s)
	{
       return service.saveStudent(s);
	}
	//4.update Student
	@PutMapping("/updateStudent/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student s)
	{
		return service.updateStudent(id, s);
	}
	//5.delete Student
	@DeleteMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable int id)
	{
		service.deleteStudent(id);
		return "deleted";
	}
	

}
