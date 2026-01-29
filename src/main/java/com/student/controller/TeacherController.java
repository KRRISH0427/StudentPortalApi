package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.entity.Teacher;
import com.student.service.TeacherService;

@RestController
public class TeacherController {

	@Autowired
	private TeacherService teacherService;

	@PostMapping("teacher_register")
	public Teacher register(@RequestBody Teacher teacher) {
		Teacher savedTeacher = teacherService.register(teacher);
		return savedTeacher;
	}

	@PutMapping("update_teacher")
	public Teacher update(@RequestBody Teacher teacher) {
		return teacherService.update_teacher(teacher);
	}

	@DeleteMapping("delete_teacher")
	public String delete(@RequestParam int id) {
		return teacherService.delete_teacher(id);
	}

	@GetMapping("all_teacher")
	public List<Teacher> allTeacher() {
		return teacherService.allteacher();
	}

	@GetMapping("teacher_by_id/{id}")
	public Teacher teacherbyid(@PathVariable int id) {
		return teacherService.teacherbyid(id);
	}

}
