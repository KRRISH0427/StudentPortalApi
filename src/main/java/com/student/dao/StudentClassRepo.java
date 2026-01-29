package com.student.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StudentClass;

public interface StudentClassRepo extends JpaRepository<StudentClass,Integer>{

}
