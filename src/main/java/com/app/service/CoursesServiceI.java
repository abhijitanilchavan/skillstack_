package com.app.service;

import java.util.List;

import com.app.model.Courses;

public interface CoursesServiceI {
	public void savecourses(Courses c);
    public List<Courses> courses();
    public Courses singlecourse(int id);
    public void deletecourse(int id);
}
