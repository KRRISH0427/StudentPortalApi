package com.student.controller;

import org.springframework.web.bind.annotation.RestController;

import com.student.entity.Student;
import com.student.service.StudentService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
//@RequestMapping(path = "student")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@PostMapping("register")
	public Student register(@RequestBody Student student) {
		Student savedStudent = studentService.register(student);
		return savedStudent;
	}

	@PutMapping("update_student")
	public Student update(@RequestBody Student student) {
		return studentService.update(student);
	}

	@DeleteMapping("delete_student")
	public String deletestudent(@RequestParam int id) {
		return studentService.deletestudent(id);
	}

	@GetMapping("all_student")
	public List<Student> allstudent() {
		return studentService.allstudent();
	}

	@GetMapping("student_by_id/{id}")
	public Student studentbyid(@PathVariable int id) {
		return studentService.studentbyid(id);
	}
	
	@GetMapping("sid/{id}")
	public String sid(@Valid @Min(value = 1, message = "id must be greater than 0") @PathVariable int id) {
		return "Hello : "+id;
	}
}
