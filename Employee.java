package risrchanish.Employee.database.entity;


// This is a POJO class

public class Employee {

	private int id;
	private String name;
	private String address;
	private String department;
	private double salary;
	
	// for fetching the data from database

	public Employee(int id,String name, String address, String department, double salary) {
		
		this.id = id;
		this.name = name;
		this.address = address;
		this.department = department;
		this.salary = salary;
	}

	
	
	// for inserting the data into database
	
	public Employee(String name, String address, String department, double salary) {
		
		this.name = name;
		this.address = address;
		this.department = department;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", address=" + address + ", department=" + department
				+ ", salary=" + salary + "]";
	}
	
	
	
	
}
