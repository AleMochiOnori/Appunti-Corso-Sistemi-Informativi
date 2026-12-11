package com.sys.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.sys.connection.ConnectionManager;
import com.sys.dto.StudentDTO;

public class Student_DAOImpl implements StudentDAO {
	@Override
	public void addStudent(Connection con, String sql, StudentDTO studentDTO) {
		PreparedStatement ps = null;
		ps = ConnectionManager.getPreparedStatemnet(con, sql);
		try {
			ps.setString(1, studentDTO.getFirstName());
			ps.setString(2, studentDTO.getLastName());
			ps.setInt(3, studentDTO.getAge());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void updateStudent(Connection con, String sql, StudentDTO studentDTO, int id) {
		PreparedStatement ps = null;

		// "UPDATE student set first_name=?, last_name=?, age=?, where id=?
		ps = ConnectionManager.getPreparedStatemnet(con, sql);
		try {
			ps.setInt(4, studentDTO.getId());
			ps.setString(1, studentDTO.getFirstName());
			ps.setString(2, studentDTO.getLastName());
			ps.setInt(3, studentDTO.getAge());
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void removeStudent(Connection con, String sql, int id) {
		PreparedStatement ps = null;

		// "DELETE from student where id=?
		try {
			ps = ConnectionManager.getPreparedStatemnet(con, sql);
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public ArrayList<StudentDTO> findStudents(Connection con, String sql) {
		StudentDTO studentDTO = null;
		
		ResultSet rs = null;
		
		ArrayList<StudentDTO> studentiDTO = new ArrayList<>();
		try {
			rs = ConnectionManager.getResultSet(con, sql);
			while(rs.next()) {
				/*Per ogni oggetto recuperato dal ResultSet inseriamo il suo contenuto all'interno di un oggetto StudentDTO(Che garantisce serializzazione
				 * e infine inseriamo gli oggetti StudentDTO in un ArrayList
				 * 
				 */
				studentDTO = new StudentDTO(rs.getInt("id"),rs.getString("first_name"),rs.getString("last_name"),rs.getInt("age"));
				studentiDTO.add(studentDTO);
			};
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return studentiDTO;
	}

}
