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

import com.student.entity.Shift;
import com.student.service.ShiftService;




@RestController

public class ShiftController {
 
	@Autowired 
	private ShiftService shiftService;
	
	@PostMapping ("add_shift")
	public Shift add(@RequestBody Shift shift ) {
		Shift savedShift = shiftService.add(shift);
				return savedShift;
	}
	
	@PutMapping("update_shift")
	public Shift update(@RequestBody Shift shift) {
		return shiftService.update(shift);
	}
	
	@DeleteMapping("delete_shift")
	public String delete(@RequestParam int id) {
		return shiftService.deleteshift(id);
	}

	@GetMapping("all_Shift")
	public List<Shift> allShift(){
		return shiftService.getAllShift();
	}
	
	@GetMapping("shift_by_id/{id}")
	public Shift shiftbuid(@PathVariable int id) {
		return shiftService.shiftbyid(id);
	}
}
