package com.tka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>{

	
}
