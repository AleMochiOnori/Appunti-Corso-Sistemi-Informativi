package com.sys.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
	
	private static final String  dbDriver = "com.mysql.cj.jdbc.Driver" ; 
	private static final String dbUrl = "jdbc:mysql://localhost:3306/academy_db";
	private static final String dbUser = "root";
	private static final String dbPassword = "";
	// Nel values vanno inseriti dei placeholder 
	static  String sqlInsert = "INSERT INTO student (first_name,last_name,age)values(?,?,?)";
	static String sqlUpdate = "UPDATE student SET age=? WHERE id = ?";
	static String sqlDelete ="DELETE FROM student WHERE id = ?";
	static String sqlRead ="SELECT * FROM student";
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		
		
		//1 Apertura connessione 
		
		// 1.1 (driver di connessione)
	
			Class.forName(dbDriver);
		// 1.2 (url, username, password)
			
			// viene inserito nell'heap un oggetto collection
	
			Connection con = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
	
		
		//2. operazioni di CRUD 
			
		//2.1 (insert) Post 
			// API JDBC polimorfica in quanto consente di effettuare  l'operazione di CRUD specifica in ase allo script passato in inut
			PreparedStatement psInsert = con.prepareStatement(sqlInsert);
			
			psInsert.setString(1, "Giancarlo");
			psInsert.setString(2, "Franchi");
			psInsert.setInt(3, 25);
			
			
			// Sincronizza il codice con il database ( da non confondere con la chiamata update)
			// Per rendere eseguibile le operzioni di crud bisogna per forza usare executeUpdate su una reference di tipo PreparedStatement
			psInsert.executeUpdate();
			
  		//2.2 Update
			PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
			psUpdate.setInt(1,20);
			psUpdate.setInt(2,5);
			psUpdate.executeUpdate();
			
		//2.3 Delete
			PreparedStatement psDelete = con.prepareStatement(sqlDelete);
			psDelete.setInt(1,2);
			psDelete.executeUpdate();
			
			
		//2.4 Read
			
			// resultSet è una struttura dati dinamica 
			// ordinata e indicizzata (partono da 1)
			// che si autocompone dinamicamente a runtime con tante locazioni di memoria per quanti sono i record recuperati della query
			Statement stRead = con.createStatement();
			ResultSet rs = stRead.executeQuery(sqlRead);
			
			while(rs.next()) {
				System.out.println("Risulato lettura : " + " " + rs.getInt("id") + " " + rs.getString("first_name") 
				+ " " + rs.getString("last_name") + " " + rs.getInt("age"));
			}
			con.close();
	}
}
