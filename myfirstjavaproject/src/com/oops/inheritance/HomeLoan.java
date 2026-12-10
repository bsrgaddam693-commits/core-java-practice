package com.oops.inheritance;

public class HomeLoan extends LoanImpl {

	public void homeloandocinfo() {
		System.out.println("All documents verified!");
	}
	public static void main(String[] args) {
		
		HomeLoan h1=new HomeLoan();
		 double salary = h1.getCustomerSalary();
	        int age = h1.getage();
	        int cibil = h1.getCibilScore();

	        if(salary >= 1200000 && age >= 25 && age <= 60
	                && cibil >= 650 && cibil <= 900) {

	            System.out.println("Congratulations!! You are Eligible for Home Loan");

	            double roi = h1.getROI(cibil, 8.0);

	            System.out.println("Your Rate Of Interest is : " + roi);
	        }
	        else {
	            System.out.println("You are Not eligible for Home loan!!");
	            System.out.println("Sorry for inconvenience! Your loan got rejected!");
	        }
		

	}

}
