package com.oops.inheritance;

import java.util.Scanner;

public class LoanImpl {

	Scanner sc = new Scanner(System.in);
	
	boolean isadhaarvalid() {
		boolean isValid=false;
		System.out.println("Enter your Adhaar  no:");
		String adhaar=sc.next();
		isValid=adhaar.matches("[2-9]{1}[0-9]{2-12}");
		return isValid;
	}
	
	boolean ispanvalid() {
		boolean isValid=false;
		System.out.println("Enter your PAN no:");
		String pan=sc.next();
		isValid=pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]{1}");
		return isValid;
	}
     boolean isphonevalid() {
    	 boolean isValid=false;
    	 System.out.println("Enter your Phonr No:");
    	 String phone=sc.next();
    	 isValid=phone.matches("[6-9]{1}[0-9]{9}");
    	 return isValid;
     }
     
     double getROI(int cibil, double baseROI) {

    	    double roi = baseROI;

    	    if(cibil >= 800) {
    	        System.out.println("Strong credit profile - Excellent");
    	    }
    	    else if(cibil >= 770) {
    	        System.out.println("Very Good Credit Profile");
    	        roi = roi + 0.5;
    	    }
    	    else if(cibil > 700) {
    	        System.out.println("Good Credit Profile");
    	        roi = roi + 1.0;
    	    }
    	    else if(cibil > 600) {
    	        System.out.println("Average Credit Profile");
    	        roi = roi + 2.0;
    	    }
    	    else {
    	        System.out.println("Poor Credit Profile");
    	        roi = roi + 3.0;
    	    }

    	    return roi;
    	}
     
   int getCibilScore() {
	   
	   System.out.println("Enter Cibil Score:");
	   int cibil=sc.nextInt();
	   return cibil;
   }
	   
	   int getage() {
		   
		   System.out.println("Enter your age:");
		   int age=sc.nextInt();
		   return age;
	   }
	   
	   double getCustomerSalary() {
		   System.out.println("Enter your Salary:");
		   double salary=sc.nextDouble();
		   return salary;
		   
	   }
    	 
     }

	


