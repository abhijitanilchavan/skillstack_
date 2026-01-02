package com.app.service;

import java.util.List;

import com.app.model.Data;

public interface DataServiceI {
	public void savedata(Data d);
	public List<Data> viewstudentcourse(String studentName);
	public List<Data> viewallpaidcoursesdetails();

}
