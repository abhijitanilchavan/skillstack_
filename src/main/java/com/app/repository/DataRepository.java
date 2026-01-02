package com.app.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.app.model.Data;

public interface DataRepository extends CrudRepository<Data, Integer> {
	public List<Data> findByStudentName(String studentName);

}
