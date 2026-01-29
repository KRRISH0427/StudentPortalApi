package com.student.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.student.entity.Attandance;

public interface AttandanceRepo extends JpaRepository<Attandance,Integer>{

	@Query(value="SELECT * FROM attandance WHERE student_id=?1", nativeQuery = true)
	List<Attandance> findByStudent(int id);
	
	@Modifying
	@Transactional
	@Query(value="DELETE FROM attandance WHERE student_id=?1", nativeQuery = true)
	void deleteByStudent(int id);

}
