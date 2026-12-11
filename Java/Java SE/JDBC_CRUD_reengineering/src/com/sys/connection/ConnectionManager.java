package com.sys.connection;
import java.sql.Connection;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import com.sys.util.PropertiesUtil;

public class ConnectionManager {
	

	public static Connection getConnection(DbProperties dbProperties)  {
		
		Connection con = null;
		
		try {
			Class.forName(dbProperties.getDbDriver());
			con = DriverManager.getConnection(
			dbProperties.getDbUrl(),
			dbProperties.getDbUser(),
			dbProperties.getDbPass()
			);
		} catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return con;
	
	}
	
	//Metodo che restituisce un oggetto prepared statement inizializzato con l'operazione di CRUD specifica che gli 
	//viene passato in input
	public static PreparedStatement getPreparedStatemnet(Connection con, String sql) {
		PreparedStatement ps = null;
		
		
		try {
			ps = con.prepareStatement(sql);
		
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		
		return ps;
		
		
	}
	
	
	// Restituisce un ResultSet contenente  tutti i dati letti dal db in base alla query sql passata in uinput al metodo
	
	public static ResultSet getResultSet(Connection con , String sql) {
		Statement st = null;
		ResultSet rs = null;
		
		
		
		try {
			
			st = con.createStatement();
			rs = st.executeQuery(sql);
			
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		
		return rs;
	}
}
