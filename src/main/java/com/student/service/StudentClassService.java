package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.StudentClass;
import com.student.dao.StudentClassRepo;

@Service
public class StudentClassService {

	@Autowired
	StudentClassRepo studentClassRepo;

	public StudentClass addclass(StudentClass studentclass) {
		StudentClass savedStudentClass = studentClassRepo.save(studentclass);
		return savedStudentClass;
		
	}

	public StudentClass update_class(StudentClass studentclass) {
		if (studentclass.getId() < 1)
			throw new RuntimeException("User not exist");
		if (!studentClassRepo.existsById((int) studentclass.getId()))
			throw new RuntimeException("user not exist");
		return studentclass;

	}

	public String delete_class(int id) {
		if (id < 1)
			return "Id must be greater then 0 ";
		if (!studentClassRepo.existsById(id))
			return "User not exist with id" + id;
		studentClassRepo.existsById(id);
		return "Delete successfully";
	}

	public List<StudentClass> all_class() {
		return studentClassRepo.findAll();
	}

	public StudentClass studentclassbyid(int id) {
		if (id < 1)
			throw new RuntimeException("User not exist");
		if (!studentClassRepo.existsById(id))
			throw new RuntimeException("User not exist");
		return studentClassRepo.findById(id).get();
	}

}
