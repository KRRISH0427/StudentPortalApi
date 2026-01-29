package com.student.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.student.entity.TransStudentClass;

public interface TransStrudentClassRepo extends JpaRepository<TransStudentClass,Integer>{

	@Query(value = "FROM TransStudentClass WHERE year=?1")
	List<TransStudentClass> findByYear(int year);

	@Query(value = "SELECT tsc.* FROM trans_student_class  AS tsc INNER JOIN student_class AS sc ON sc.id= tsc.class_id WHERE year=?1 AND sc.name = ?2", nativeQuery = true)
	List<TransStudentClass> findByYearAndCourse(int year, String course);

	//@Query(value = "FROM TransStudentClass WHERE year=?1") = JPQL
	//@Query(value = "SELECT * FROM trans_student_class WHERE year=?1", nativeQuery = true) = SQL Query
}
