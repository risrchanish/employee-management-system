package risrchanish.Employee.database.service.impl;

import java.util.List;
import java.util.Scanner;

import risrchanish.Employee.database.dao.EmployeeDao;
import risrchanish.Employee.database.entity.Employee;
import risrchanish.Employee.database.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService{
	
	private EmployeeDao dao;

	Scanner sc = new Scanner(System.in);
	
	public EmployeeServiceImpl(EmployeeDao dao)
	{
		this.dao = dao;
	}
	
	@Override
	public void addCondition(Scanner sc) {
		
		System.out.print("Enter employee name: \n");
	    String name = sc.next();
	    
	    System.out.print("Enter address: \n");
	    String address = sc.next();

	    System.out.print("Enter salary: \n");
	    double salary = sc.nextDouble();

	    System.out.print("Enter department: \n");
	    String department = sc.next();

	    if (name.isEmpty() || department.isEmpty()) {
	        System.out.println("Name and department cannot be empty.");
	        return;
	    }

	    
	    if (salary < 20000) {
	        System.out.println("Salary must be at least 20,000.");
	        return;
	    }
	    
	    dao.addEmployee(new Employee(name, address, department, salary));
	    System.out.println("Employee added successfully.");

		
	}


	// Adding some checks while viewing the employee data

	@Override
	public void viewCondition() {
		
		List<Employee> empList = dao.getAllEmployees();
		if(empList.isEmpty())
		{
			System.out.println("No record found");
		}
		else
		{
			empList.forEach(emp -> System.out.println(emp));
		}
		
	}

	
	// putting some update condition
	@Override
	public void updateCondition(Scanner sc) {
		
		int id = -1;
		while(true)
		{
			System.out.print("Enter employee ID to update: ");
		    String idInput = sc.nextLine().trim();
		    
		    try
		    {
		    	id = Integer.parseInt(idInput);
		    	break;
		    }catch(NumberFormatException e)
		    {
		    	System.out.println("Invalid Id, enter a valid integer "+e.getMessage());
		    }

		}
		
	    Employee existing = dao.getEmployeeById(id);
	    if (existing == null) {
	        System.out.println("Employee not found.");
	        return;
	    }

	    System.out.print("Enter new name: \n");
	    String name = sc.nextLine().trim();
	    System.out.print("Enter new address: \n");
	    String address = sc.nextLine().trim();
	    System.out.print("Enter new department: \n");
	    String department = sc.nextLine().trim();
	    double salary = 0.0;
	    while(true)
	    {
	    	System.out.print("Enter new salary: \n");
	    	String salaryInput = sc.nextLine().trim();
	    	try
	    	{
	    		salary = Double.parseDouble(salaryInput);
	    		break;
	    	}catch(NumberFormatException e)
	    	{
	    	System.out.println("Invalid salary. Please enter a valid number");
	    	}
	    }

	    Employee updated = new Employee(name, address, department, salary);
	    if (dao.updateEmployee(id, updated)) {
	        System.out.println("Employee updated successfully.");
	    } else {
	        System.out.println("Update failed.");
	    }

	}

	// delete condition
	@Override
	public void deleteCondition(Scanner sc) {
		
		System.out.println("Enter employee id to delete");
		int id = sc.nextInt();
		
		if(dao.deleteEmployee(id))
		{
			System.out.println("record deleted sucessfully!");
		}
		else
		{
			System.out.println("Failed to delete");
		}
		
	}

	
	
	
}
