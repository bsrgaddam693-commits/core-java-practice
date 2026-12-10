package com.oops.inheritance;

public class CarLoan extends LoanImpl {
	
	public void CarLoandocInfo() {
		System.out.println("All documents verified!");
	}

	public static void main(String[] args) {
		CarLoan l1=new CarLoan();
		
		double salary=l1.getCustomerSalary();
		int age=l1.getage();
		int cibil=l1.getCibilScore();
		
		 if(salary >= 100000 && age >= 25 && age <= 60
	                && cibil >= 650 && cibil <= 900) {

	            System.out.println("Congratulations!! You are Eligible for Car Loan");

	            double roi = l1.getROI(cibil, 8.5);

	            System.out.println("Your Rate Of Interest is : " + roi);
	        }
	        else {
	            System.out.println("You are Not eligible for Car loan!!");
	            System.out.println("Sorry for inconvenience! Your loan got rejected!");
	        }

	}

}
