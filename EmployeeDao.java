package risrchanish.Employee.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import risrchanish.Employee.database.entity.Employee;


// Dao class


public class EmployeeDao {

	private final Connection con;
	
	public EmployeeDao(Connection con)
	{
		this.con = con;
	}
	
	// adding an employee
	public boolean addEmployee(Employee emp)
	{
		String query = "insert into employee(name, address, department, salary) values(?, ?, ?, ?)";
		
		try(PreparedStatement ps = con.prepareStatement(query))
		{
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getAddress());
			ps.setString(3, emp.getDepartment());
			ps.setDouble(4, emp.getSalary());
			
			if(ps.executeUpdate() > 0)
			{
				return true;
			}
			
		}catch(SQLException e)
		{
			System.out.println(e.getMessage());
			
		}
		return false;
	}
	
	
	// Fetching all employee
	
	public List<Employee> getAllEmployees()
	{
		List<Employee> empList = new ArrayList<>();
		
		String query = "select * from employee";
		
		try(PreparedStatement ps = con.prepareStatement(query))
		{
			ResultSet rs = ps.executeQuery();
			
			while(rs.next())
			{
				Employee emp = new Employee(
									rs.getInt("id"),
									rs.getString("name"),
									rs.getString("address"),
									rs.getString("department"),
									rs.getDouble("salary")	
									);			
				empList.add(emp);									
			}		
			
		}catch(SQLException e)
		{
			System.out.println("error: "+e.getMessage());
		}
		
		return empList;
	}
	
	
	// read by id
	
	
	 public Employee getEmployeeById(int id) {
	        String query = "select * from employee where id = ?";
	        try (PreparedStatement ps = con.prepareStatement(query)) {
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                return new Employee(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getString("address"),
	                    rs.getString("department"),
	                    rs.getDouble("salary")
	                );
	            }
	        } catch (SQLException e) {
	            System.err.println("Error fetching employee by ID: " + e.getMessage());
	        }
	        return null;
	    }

	
	// Update employee
	 
	 public boolean updateEmployee(int id, Employee emp) {
	        String query = "update employee set name = ?, address = ?, department = ?, salary = ? where id = ?";
	        try (PreparedStatement ps = con.prepareStatement(query)) {
	            ps.setString(1, emp.getName());
	            ps.setString(2, emp.getAddress());
	            ps.setString(3, emp.getDepartment());
	            ps.setDouble(4, emp.getSalary());
	            ps.setInt(5, id);
	        	if(ps.executeUpdate() > 0)
				{
					return true;
				}
				
			}catch(SQLException e)
			{
				System.out.println("Error: "+e.getMessage());
				
			}
			return false;
	    }

	
	 
	 // Delete a record
	 
	 public boolean deleteEmployee(int id) 
	 {
		 String query = "delete from employee where id = ?";
	     try (PreparedStatement ps = con.prepareStatement(query)) 
	     {
	    	 ps.setInt(1, id);
	         
	    	 return ps.executeUpdate() > 0;
	         
	     } catch (SQLException e) 
	     {
	          System.err.println("Error: " + e.getMessage());
	          return false;
	      }
	 }

	 // get by name
	 
	 public Employee getEmployeeByName(String name)
	 {
		 for (Employee emp : getAllEmployees()) { 
		        if (emp.getName().equalsIgnoreCase(name)) {
		            return emp;
		        }
		    }
		    return null; 

	 }
	 
}
