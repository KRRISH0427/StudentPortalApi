package com.student.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.dao.TransStrudentClassRepo;
import com.student.dto.ClassDto;
import com.student.dto.StudentClassDto;
import com.student.dto.StudentClassDto2;
import com.student.dto.StudentClassDto3;
import com.student.entity.TransStudentClass;

@Service
public class TransStudentClassService {

	@Autowired
	private TransStrudentClassRepo transStrudentClassRepo;

	public TransStudentClass save(TransStudentClass transStudentClass) {
		TransStudentClass transStudentClassSaved = transStrudentClassRepo.save(transStudentClass);
		return transStudentClassSaved;
	}

	public List<TransStudentClass> all() {
		return transStrudentClassRepo.findAll();
	}

	public List<StudentClassDto> allCustom() {
		List<TransStudentClass> transStudents = transStrudentClassRepo.findAll();
		if (transStudents.isEmpty())
			throw new RuntimeException("No record");

		List<StudentClassDto> studentClasses = new ArrayList<>();
		for (TransStudentClass tsc : transStudents) {
			StudentClassDto studentClassDto = new StudentClassDto();
			studentClassDto.setId(tsc.getStudent().getId());
			studentClassDto.setAddress(tsc.getStudent().getAddress());
			studentClassDto.setName(tsc.getStudent().getName());

			ClassDto classDto = new ClassDto();
			classDto.setName(tsc.getStudentClass().getName());
			classDto.setYear(tsc.getYear());

			studentClassDto.setClasses(classDto);
			studentClasses.add(studentClassDto);
		}

		return studentClasses;
	}

	public List<StudentClassDto2> allCustom2() {
		List<TransStudentClass> transStudents = transStrudentClassRepo.findAll();
		if (transStudents.isEmpty())
			throw new RuntimeException("No record");

		List<StudentClassDto2> students = new ArrayList<>();

		List<ClassDto> studentClasses = new ArrayList<>();
		StudentClassDto2 studentClassDto = null;
		for (TransStudentClass tsc : transStudents) {
			if (studentClassDto != null && studentClassDto.getId() == tsc.getStudent().getId()) {
				System.out.println("Duplicate student");
			} else {
				studentClassDto = new StudentClassDto2();
				studentClassDto.setId(tsc.getStudent().getId());
				studentClassDto.setAddress(tsc.getStudent().getAddress());
				studentClassDto.setName(tsc.getStudent().getName());
				students.add(studentClassDto);
			}

			ClassDto classDto = new ClassDto();
			classDto.setName(tsc.getStudentClass().getName());
			classDto.setYear(tsc.getYear());
			studentClasses.add(classDto);
			studentClassDto.setClasses(studentClasses);

		}

		return students;
	}

	public List<TransStudentClass> byyearCustom3(int year) {
		return transStrudentClassRepo.findByYear(year);
	}

	public List<TransStudentClass> byCourse(int year, String course) {
		return transStrudentClassRepo.findByYearAndCourse(year, course);
	}
}
