package com.sys.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.sys.dto.StudentDTO;

public interface StudentDAO {
	
	public void addStudent(Connection con, String sql, StudentDTO studentDTO);
	public void updateStudent(Connection con, String sql, StudentDTO studentDTO, int id);
	public ArrayList<StudentDTO> findStudents(Connection con, String sql);
	public void removeStudent(Connection con, String sql, int id);
	
}
	
	
	
