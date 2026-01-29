package com.student.dto;

public class StudentClassDto {
	
	private int id;
	private String address;
	private String name;
	
	private ClassDto classes;
	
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
	public ClassDto getClasses() {
		return classes;
	}
	public void setClasses(ClassDto classes) {
		this.classes = classes;
	}

}
