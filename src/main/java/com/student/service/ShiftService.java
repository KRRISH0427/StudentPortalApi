package com.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.dao.ShiftRepo;
import com.student.dao.TeacherRepo;
import com.student.entity.Shift;

@Service
public class ShiftService {

	@Autowired
	ShiftRepo shiftRepo;

	@Autowired
	TeacherRepo teacherRepo;

	public Shift add(Shift shift) {
		Shift savedShift = shiftRepo.save(shift);
		return savedShift;
	}

	public Shift update(Shift shift) {
		if (shift.getId() < 0)
			throw new RuntimeException("User not exist");
		if (!shiftRepo.existsById(shift.getId()))
			throw new RuntimeException("User not exist");
		Shift savedShift = shiftRepo.save(shift);
		return savedShift;
	}

	public String deleteshift(int id) {
		if (id < 1)
			return "Id must be greater then 0";
		if (!shiftRepo.existsById(id))
			return "User not exist with id : " + id;

		shiftRepo.deleteById(id);

		shiftRepo.deleteAll();
		return "Delete succesfully";

	}

	public java.util.List<Shift> getAllShift() {
		return shiftRepo.findAll();
	}

	public Shift shiftbyid(int id) {
		if (id < 1)
			throw new RuntimeException("User not exist");
		if (!shiftRepo.existsById(id))
			throw new RuntimeException("User not exist");
		return shiftRepo.findById(id).get();

	}

}
