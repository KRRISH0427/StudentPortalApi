package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.dao.AttandanceRepo;
import com.student.entity.Attandance;

@Service
public class AttendanceService {

	@Autowired
	AttandanceRepo attandanceRepo;

	public Attandance entry(Attandance attandance) {
		Attandance savedAttandance = attandanceRepo.save(attandance);
		return savedAttandance;

	}

	public Attandance update_att(Attandance attandance) {
		if (attandance.getId() < 1)
			throw new RuntimeException("User not exist");
		if (!attandanceRepo.existsById((int) attandance.getId()))
			throw new RuntimeException("User not exist");
		return attandance;
	}

	public String delete_attendance(int id) {
		if (id < 1)
			return "Id must be greater then 0 ";
		if (!attandanceRepo.existsById(id))
			return "User not exist with id" + id;
		attandanceRepo.deleteById(id);
		return "Delete successfully";
	}

	public List<Attandance> all_attendance() {
		return attandanceRepo.findAll();
	}

	public Attandance attandancebyid(int id) {
		if (id < 1)
			throw new RuntimeException("User not exist");
		if (!attandanceRepo.existsById(id))
			throw new RuntimeException("User not exist");
		return attandanceRepo.findById(id).get();
	}

}
