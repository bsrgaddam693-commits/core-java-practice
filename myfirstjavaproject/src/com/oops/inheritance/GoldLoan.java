package com.oops.inheritance;

public class GoldLoan extends LoanImpl {

	public void GoldLoandocInfo() {
		System.out.println("All documents verified!");
	}
	public static void main(String[] args) {
GoldLoan g1=new GoldLoan();
		
		double salary=g1.getCustomerSalary();
		int age=g1.getage();
		int cibil=g1.getCibilScore();
		
		 if(salary >= 150000 && age >= 26 && age <= 60
	                && cibil >= 650 && cibil <= 900) {

	            System.out.println("Congratulations!! You are Eligible for Gold Loan");

	            double roi = g1.getROI(cibil, 9.5);

	            System.out.println("Your Rate Of Interest is : " + roi);
	        }
	        else {
	            System.out.println("You are Not eligible for Gold loan!!");
	            System.out.println("Sorry for inconvenience! Your loan got rejected!");
	        }

	}
		

	}

