package com.oops;

public class Employee {
	
	private int id;
	private String name;
	private double salary;
	private String password;
	
	public void setId(int id) {
		this.id=id;
	}
	public int getid() {
		return id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	
	public void setSalary(double salary) {
		this.salary=salary;
	}
	public double getsalary() {
		return salary;
	}
	
	public void setPassword(String password) {
		this.password=password;
	}
	public String getpassword() {
		return password;
	}

	public static void main(String[] args) {
		Employee e=new Employee();
		
		e.setId(101);
		e.setName("Rakesh");
		e.setSalary(50000);
	
		e.setPassword("Java123");
		
		System.out.println("Employee Id:"+e.getid());
		System.out.println("Employee Name:"+e.getname());
		System.out.println("Employee Old Salary:"+e.getsalary());
		System.out.println("Employee password:"+e.getpassword());

		e.setSalary(75000);
		System.out.println("Employee New Salary:"+e.getsalary());
		

	}

}
