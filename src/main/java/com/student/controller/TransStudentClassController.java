package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.dto.StudentClassDto;
import com.student.dto.StudentClassDto2;
import com.student.entity.TransStudentClass;
import com.student.service.TransStudentClassService;

@RestController
@RequestMapping(path = "tr")
public class TransStudentClassController {

	@Autowired
	private TransStudentClassService transStudentClassService;

	@PostMapping("save")
	public TransStudentClass save(@RequestBody TransStudentClass transStudentClass) {
		return transStudentClassService.save(transStudentClass);
	}

	@GetMapping("all")
	public List<TransStudentClass> all() {
		return transStudentClassService.all();
	}

	@GetMapping("all/cus")
	public List<StudentClassDto> allCustom() {
		return transStudentClassService.allCustom();
	}

	@GetMapping("all/cus2")
	public List<StudentClassDto2> allCustom2() {
		return transStudentClassService.allCustom2();
	}

	@GetMapping("by/year/{year}")
	public List<TransStudentClass> byYear(@PathVariable int year) {
		return transStudentClassService.byyearCustom3(year);
	}

	@GetMapping("by/year/{year}/{course}")
	public List<TransStudentClass> byCourse(@PathVariable int year, @PathVariable String course) {
		return transStudentClassService.byCourse(year, course);
	}
}
