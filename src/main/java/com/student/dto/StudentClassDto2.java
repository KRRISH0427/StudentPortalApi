package com.student.dto;

import java.util.List;

public class StudentClassDto2 {

	private int id;
	private String address;
	private String name;
	
	private List<ClassDto> classes;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<ClassDto> getClasses() {
		return classes;
	}
	public void setClasses(List<ClassDto> classes) {
		this.classes = classes;
	}
}
