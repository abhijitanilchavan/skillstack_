package com.app.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Data;
import com.app.repository.DataRepository;
import com.app.service.DataServiceI;

@Service
public class DataServiceImp implements DataServiceI {
	
	@Autowired
	DataRepository DataRepository;

	@Override
	public void savedata(Data d) {
		DataRepository.save(d);
		
	}

	@Override
	public List<Data> viewstudentcourse(String studentName) {
		List<Data> byStudentName = DataRepository.findByStudentName(studentName);
		return byStudentName;
	}

	@Override
	public List<Data> viewallpaidcoursesdetails() {
		
		return (List<Data>) DataRepository.findAll();
	}

	
}
