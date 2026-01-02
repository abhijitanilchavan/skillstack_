package com.app.service;

import java.util.List;

import com.app.model.Student;

public interface StudentServiceI {
	public Student savedata(Student s);
	public List<Student> getdata();
	public void delete(int id);
	public Student getsingledata(int id);
    public Student logincheck(String username,String password);
}
