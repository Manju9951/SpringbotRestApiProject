package com.nit.SpringbotRestApiProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.SpringbotRestApiProject.entity.Student;
import com.nit.SpringbotRestApiProject.repository.StudentRepo;

@Service
public class StudentServiceImp implements StudentService{
	@Autowired
	StudentRepo repo;

	@Override
	public List<Student> getAllStudent() {
		List<Student>students=repo.findAll();
		return students;
	}

	@Override
	public Student getStudent(int id) {
		Student s = repo.findById(id).get();
		return s;
	}

	@Override
	public  String  saveStudent(Student s) {
		repo.save(s);
		return "Student save details "+s.getId();
	}

	@Override
	public Student updateStudent(int id, Student s) {
		Student s1 = repo.findById(id).get();
		s1.setName(s1.getName());
		s1.setBranch(s1.getBranch());
		s1.setMob_num(s1.getMob_num());
		repo.save(s1);
		return s1;
	}

	@Override
	public void deleteStudent(int id) {
		Student s = repo.findById(id).get();
		repo.delete(s);
		
	}
	

}
