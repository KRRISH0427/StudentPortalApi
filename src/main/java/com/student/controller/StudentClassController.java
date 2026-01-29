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

import com.student.entity.StudentClass;
import com.student.service.StudentClassService;

@RestController
public class StudentClassController {

	@Autowired
	private StudentClassService studentClassService;

	@PostMapping("add_class")
	public StudentClass addStudent(@RequestBody StudentClass studentClass) {
		StudentClass savedStudentClass = studentClassService.addclass(studentClass);
		return savedStudentClass;
	}

	@PutMapping("update_class")
	public StudentClass updateStudent(@RequestBody StudentClass studentclass) {
		return studentClassService.update_class(studentclass);
	}

	@DeleteMapping("delete_class")
	public String deleteStudent(@RequestParam int id) {
		return studentClassService.delete_class(id);
	}

	@GetMapping("all_class")
	public List<StudentClass> allClass() {
		return studentClassService.all_class();

	}

	@GetMapping("class_by/{id}")
	public StudentClass classsById(@PathVariable int id) {
		return studentClassService.studentclassbyid(id);

	}

}
