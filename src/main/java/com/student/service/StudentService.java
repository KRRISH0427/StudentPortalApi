package com.student.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.student.entity.Student;
import com.student.dao.AttandanceRepo;
import com.student.dao.StudentRepo;

@Service
public class StudentService {

	@Autowired
	StudentRepo studentRepo;
	
	@Autowired
	AttandanceRepo attandanceRepo;
	
	public Student register(Student student) {
		Student savedStudent = studentRepo.save(student);
		return savedStudent;
	}

	public Student update(Student student) {
		if(student.getId() < 0)
			throw new RuntimeException("User not exist");
		if(!studentRepo.existsById(student.getId()))
			throw new RuntimeException("User not exist");
		Student savedStudent = studentRepo.save(student);
		return savedStudent;
	}
	public String deletestudent(int id) {
		if(id < 1)
			return "Id must be greater than 0";
		if(!studentRepo.existsById(id))
			return "User not exist with id : "+id;
	
		attandanceRepo.deleteByStudent(id);
		
		studentRepo.deleteById(id);
		return "Deleted successfully";
	}
	
	public StudentRepo getStudentRepo() {
		return studentRepo;
	}

	public void setStudentRepo(StudentRepo studentRepo) {
		this.studentRepo = studentRepo;
	}

	public AttandanceRepo getAttandanceRepo() {
		return attandanceRepo;
	}

	public void setAttandanceRepo(AttandanceRepo attandanceRepo) {
		this.attandanceRepo = attandanceRepo;
	}

	public List<Student> allstudent() {
		return studentRepo.findAll();
	}
	
	public Student studentbyid(int id) {
		if(id < 1)
			throw new RuntimeException("User not exist");
		if(!studentRepo.existsById(id))
			throw new RuntimeException("User not exist");
		return studentRepo.findById(id).get();
	}
}
