package risrchanish.Employee.database;

import java.sql.Connection;
import java.util.Scanner;

import risrchanish.Employee.database.connection.CreateConnection;
import risrchanish.Employee.database.dao.EmployeeDao;
import risrchanish.Employee.database.service.EmployeeService;
import risrchanish.Employee.database.service.impl.EmployeeServiceImpl;

public class App 
{
	
	public static void startApp(EmployeeService service) {
		System.out.println("Welcome to Employee JDBC App\n");
		
		Scanner sc = new Scanner(System.in); 
		boolean running = true;	
		
	    while (running) {
	        System.out.println("\n--- Employee Database Menu ---\n");
	        System.out.println("Enter 1 to add Employee");
	        System.out.println("Enter 2 to view Employees");
	        System.out.println("Enter 3 to update Employee");
	        System.out.println("Enter 4 delete Employee");
	        System.out.println("Enter 5 to Exit");
	        System.out.print("Choose an option: \n");

	        int choice = sc.nextInt();
	        sc.nextLine();
	        
	        switch (choice) 
	        {
	            case 1 -> 
	            {
	            	System.out.println("You chose to add employee into record\n");
	            	service.addCondition(sc);
	            } 
	            case 2 -> 
	            {
	            	System.out.println("You chose to view employee from the record\n");
	            	service.viewCondition();
	            }
	            case 3 -> 
	            {
	            	System.out.println("You chose to update employee from record");
	            	service.updateCondition(sc);
	            }
	            case 4 -> 
	            {
	            	System.out.println("You chose to delete employee from record\n");
	            	service.deleteCondition(sc);
	            }
	            case 5 -> 
	            {
	            	System.out.println("You chose to exit. Good Bye!");
	            	running = false;
	            }
	            default -> 
	            {
	            	System.out.println("Invalid choice.");
	            }
	        }
	    }
	}
	
    public static void main( String[] args )
    {
    	  Connection con = CreateConnection.establishConnection();
          EmployeeDao dao = new EmployeeDao(con);
          EmployeeService service = new EmployeeServiceImpl(dao);

          startApp(service);

    }
}
