package com.student.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.Teacher;

public interface TeacherRepo extends JpaRepository<Teacher,Integer> {

}
