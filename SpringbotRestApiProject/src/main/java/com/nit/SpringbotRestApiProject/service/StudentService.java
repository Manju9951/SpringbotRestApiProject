package com.nit.SpringbotRestApiProject.service;

import java.util.List;

import com.nit.SpringbotRestApiProject.entity.Student;

public interface StudentService {
	
	public List<Student>  getAllStudent();
	public Student getStudent(int id);
	public String saveStudent(Student s);
	public Student updateStudent(int id, Student s);
	public void deleteStudent(int id);
	
	

}
