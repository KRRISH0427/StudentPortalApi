package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.dao.TeacherRepo;
import com.student.entity.Teacher;

@Service

public class TeacherService {

	@Autowired
	TeacherRepo teacherRepo;

	public Teacher register(Teacher teacher) {
		Teacher savedTeacher = teacherRepo.save(teacher);
		return savedTeacher;
	}

	public Teacher update_teacher(Teacher teacher) {
		if (teacher.getId() < 1)
			throw new RuntimeException("User not exist");
		if (!teacherRepo.existsById(teacher.getId()))
			throw new RuntimeException("User not exist");
		Teacher savedTeacher = teacherRepo.save(teacher);
		return savedTeacher;
	}

	public String delete_teacher(int id) {
		if (id < 1)
			return "Id must be greater then 0 ";
		if (!teacherRepo.existsById(id))
			return "User not exist with id" + id;
		teacherRepo.deleteById(id);
		return "Delete successfully";
	}

	public List<Teacher> allteacher() {
		return teacherRepo.findAll();
	}

	public Teacher teacherbyid(int id) {
		if (id < 1)
			throw new RuntimeException("User not exist");
		if (!teacherRepo.existsById(id))
			throw new RuntimeException("User not exist");
		return teacherRepo.findById(id).get();
	}

}
