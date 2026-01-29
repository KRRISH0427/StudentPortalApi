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

import com.student.entity.Attandance;
import com.student.service.AttendanceService;

@RestController
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;
	
	
	@PostMapping("entery")
	public Attandance enteryAttendance(@RequestBody Attandance attendance) {
        Attandance savedAttandance=attendanceService.entry(attendance);
		return savedAttandance;
	}

	@PutMapping("update_att")
	public Attandance updateAttendance(@RequestBody Attandance attendance) {
    return attendanceService.update_att(attendance);
    
	}

	@DeleteMapping("delete_attendance")
	public String deleteAttendance(@RequestParam int id) {
     return attendanceService.delete_attendance(id);
		
	}

	@GetMapping("all_attendance")
	public List<Attandance> allAttendance() {
     return attendanceService.all_attendance();
		
	}

	@GetMapping("attendance_by/{id}")
	public Attandance attendanceById(@PathVariable int id) {
    return (Attandance) attendanceService.attandancebyid(id);
		
	}

}
