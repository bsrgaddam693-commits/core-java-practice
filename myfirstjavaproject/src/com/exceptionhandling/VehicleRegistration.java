package com.exceptionhandling;

import java.util.Scanner;

public class VehicleRegistration {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		try {
			System.out.println("Enter Customer Age:");
			int customerAge=sc.nextInt();
			sc.nextLine();
		    if(customerAge<18) {
		    	throw new InvalidAgeForRegistratonException("InvalidAgeForRegistratonException:Age not enough for registration");
		    }
			
			System.out.println("Enter License Number:");
			String licenseNumber=sc.nextLine();
			if(licenseNumber.length()<8) {
			throw new InvalidLicenseNumberException("InvalidLicenseNumberException:License number is invalid!!"); 
			}
			
			System.out.println("Test Qualified or not:");
			boolean isDriveTestQualified=sc.nextBoolean();
			if(!isDriveTestQualified) {
				throw new DrivingTestNotQualifiedException("DrivingTestNotQualifiedException:Driving test not qualified");
			}
			
			System.out.println("Enter Amount:");
			double amount=sc.nextDouble();
			if(amount<1500) {
				throw new InsufficientAmountException("InsufficientAmountException:Insuffiecient Amount");
			}
			
			System.out.println("Registration Sucessfull");
		}
		catch(InvalidAgeForRegistratonException e) {
			System.out.println(e.getMessage());
		}
       catch(InvalidLicenseNumberException e) {
    	   System.out.println(e.getMessage());
       }
		catch(DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
		}
		catch(InsufficientAmountException e) {
			System.out.println(e.getMessage());
		}
		finally {
			sc.close();
		}
	}

}
