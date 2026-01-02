package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Courses;
import com.app.model.Data;
import com.app.model.Student;
import com.app.service.CoursesServiceI;
import com.app.service.DataServiceI;
import com.app.service.StudentServiceI;

@CrossOrigin("*")
@RestController
public class StudentController {
	
	@Autowired
	StudentServiceI StudentServiceI;
	
	
	@PostMapping("/savedata")
	public Student saveddata(@RequestBody Student s) {
		return StudentServiceI.savedata(s);
		
	}
	
	@GetMapping("/getdata")
	public List<Student> alldata(){
		List<Student> getdata = StudentServiceI.getdata();
		return getdata;
	}
	
	@DeleteMapping("/delete/{id}")
	public void deletes(@PathVariable("id") int id) {
		StudentServiceI.delete(id);
	}
	
	@GetMapping("/singledata/{id}")
	public Student singledata(@PathVariable("id") int id) {
		Student getsingledata = StudentServiceI.getsingledata(id);
		return getsingledata;
	}
	
	@GetMapping("/login/{username}/{password}")
	public Student login(@PathVariable("username") String username,@PathVariable("password") String password) {
		Student logincheck = StudentServiceI.logincheck(username, password);
		return logincheck;
	}
	
	@Autowired
	CoursesServiceI CoursesServiceI;
	
	@PostMapping("/savecourses")
	public void savedcourses(@RequestBody Courses c) {
		CoursesServiceI.savecourses(c);
	}
	
	@GetMapping("/courses")
	public List<Courses> allcourses(){
		List<Courses> courses = CoursesServiceI.courses();
		return courses;
	}
	
	@GetMapping("/cousebyid/{id}")
	public Courses searchcoursebyid(@PathVariable("id") int id) {
		return CoursesServiceI.singlecourse(id);
		
	}
	
	@DeleteMapping("/deletecourse/{id}")
	public void deletecourse(@PathVariable("id") int id) {
		CoursesServiceI.deletecourse(id);
	}
	
	@Autowired
	DataServiceI DataServiceI;
	
	@PostMapping("/saveinformation")
	public void savedatas(@RequestBody Data d) {
		DataServiceI.savedata(d);
		
	}
	@GetMapping("/bystname/{studentName}")
	public List<Data> viewpaidcourse(@PathVariable("studentName") String studentName) {
		 List<Data> viewstudentcourse = DataServiceI.viewstudentcourse(studentName);
		return viewstudentcourse;
	}

	@GetMapping("/allpaidcourses")
	public List<Data>  allpaidcourses(){
		List<Data> viewallpaidcoursesdetails = DataServiceI.viewallpaidcoursesdetails();
		return viewallpaidcoursesdetails;
	}
	

}
