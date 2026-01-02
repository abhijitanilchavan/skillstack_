package com.app.repository;

import org.springframework.data.repository.CrudRepository;

import com.app.model.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {
 
	public Student findByUsernameAndPassword(String username,String password);
	
}
