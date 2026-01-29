package com.student.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table (name="teacher")

public class Teacher {
	
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  
  private int id;
  private String name;
  private String address;
  private long mob;
  private String pin;
  private LocalDateTime startedAt;
  
  
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public long getMob() {
	return mob;
}
public void setMob(long mob) {
	this.mob = mob;
}
public String getPin() {
	return pin;
}
public void setPin(String pin) {
	this.pin = pin;
}
public LocalDateTime getStartedAt() {
	return startedAt;
}
public void setStartedAt(LocalDateTime startedAt) {
	this.startedAt = startedAt;
}
  
  
  
  
  

}
