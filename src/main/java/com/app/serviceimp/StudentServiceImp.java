package com.app.serviceimp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Student;
import com.app.repository.StudentRepository;
import com.app.service.StudentServiceI;

@Service
public class StudentServiceImp implements StudentServiceI{

	@Autowired
	StudentRepository StudentRepository;
	
	@Override
	public Student savedata(Student s) {
		StudentRepository.save(s);
		return null;
	}

	@Override
	public List<Student> getdata() {
		return (List<Student>) StudentRepository.findAll();

	}

	@Override
	public void delete(int id) {
		StudentRepository.deleteById(id);
		
	}

	@Override
	public Student getsingledata(int id) {
				return StudentRepository.findById(id).get();

	}

	@Override
	public Student logincheck(String username, String password) {
		Student byUsernameAndPassword = StudentRepository.findByUsernameAndPassword(username, password);
		return byUsernameAndPassword ;
	}
                                                                                                                                            
	
	
}
