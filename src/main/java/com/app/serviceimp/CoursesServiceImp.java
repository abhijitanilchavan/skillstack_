package com.app.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Courses;
import com.app.repository.CoursesRepository;
import com.app.service.CoursesServiceI;

@Service
public class CoursesServiceImp implements CoursesServiceI {

	@Autowired
	CoursesRepository CoursesRepository;
	
	
	@Override
	public void savecourses(Courses c) {
		CoursesRepository.save(c);
		
		
	}


	@Override
	public List<Courses> courses() {
		
		return (List<Courses>) CoursesRepository.findAll();
	}


	@Override
	public Courses singlecourse(int id) {
		
		return CoursesRepository.findById(id).get();
	}


	@Override
	public void deletecourse(int id) {
		CoursesRepository.deleteById(id);
		
	}


	

}
