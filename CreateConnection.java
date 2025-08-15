package risrchanish.Employee.database.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// This class is for establishing the connection with employee database

public class CreateConnection {

	private static final String url = "jdbc:mysql://localhost:3306/employeedb";
	private static final String username = "root";
	private static final String password = "anish123";
	
	public static Connection establishConnection()
	{
		try
		{
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Connection established");
			return con;
			
		}catch(SQLException e)
		{
			throw new RuntimeException("Connection fail "+ e);
		}
	}
}
