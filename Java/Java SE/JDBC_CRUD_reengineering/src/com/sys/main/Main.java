package com.sys.main;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import com.sys.connection.ConnectionManager;
import com.sys.connection.DbProperties;
import com.sys.dao.StudentDAO;
import com.sys.dao.Student_DAOImpl;
import com.sys.dto.StudentDTO;
import com.sys.util.PropertiesUtil;
public class Main {

	public static void main(String[] args) throws SQLException {
		
	

		PropertiesUtil propUtil = new PropertiesUtil();
		Properties dbPropertiesFile = propUtil.getProperties("db.properties");
		
		String dbDriver =  dbPropertiesFile.getProperty("db.driver");
		String dbUrl =  dbPropertiesFile.getProperty("db.url");
		String dbUser =  dbPropertiesFile.getProperty("db.user");
		String dbPassword =  dbPropertiesFile.getProperty("db.password");
		
		
		// Chiedere apertura connessione 
		
		DbProperties dbProperties = new DbProperties(dbDriver,dbUrl,dbUser,dbPassword);
		Connection con = ConnectionManager.getConnection(dbProperties);
		
		
		
		//load del fiel sql.properties 
		Properties sqlPropertiesFile = propUtil.getProperties("sql.properties");
		
		String sqlInsert = sqlPropertiesFile.getProperty("sql.add.student");
		String sqlUpdate = sqlPropertiesFile.getProperty("sql.update.student");
		String sqlDelete = sqlPropertiesFile.getProperty("sql.remove.student");
		String sqlRead = sqlPropertiesFile.getProperty("sql.find.student");
		
		
		
		StudentDTO studentDTOInsert = new StudentDTO("Giada", "Sestito", 23);
		
		StudentDAO studentDAO = new Student_DAOImpl();
		
		//Test Insert
		studentDAO.addStudent(con,sqlInsert, studentDTOInsert);
		
		StudentDTO studentDTOUpdate = new StudentDTO("Giada", "Sestito", 23);
		
		// Test update 
		studentDAO.updateStudent(con, sqlUpdate, studentDTOUpdate , 3);
		
		
		//Test delete
		studentDAO.removeStudent(con, sqlDelete, 3);
		
		// Test read 
		studentDAO.findStudents(con, sqlRead).forEach(x -> System.out.println(x.toString()));
		
		con.close();
		
		}
		
	
		
		// valorizzazione oggetto con i parametri estrapolati dal file db.properties
		//tale oggetto verrà passato in input al metodo getConnection che userà i parametri 
		//in esso contenuti per valorizzare una Connection e restituirà prontaq all'uso
		
		
		
		
	

}
