package com.exceptionhandling;

import java.util.Scanner;

public class HospitalPortal {
	
	static void registerPatient(int id,String reason,double amount)throws InvalidPatientIdException, InvalidReasonException,
	InvalidAmountException{
		
		if(id<=0) {
			throw new InvalidPatientIdException("Invalid Patient Id");
		}
		if(reason==null||reason.trim().isEmpty()) {
			throw new InvalidReasonException("Reason cant be null");
		}
		if(amount<=0) {
			throw new InvalidAmountException("Amount cant be zero");
		}
	

System.out.println("Patient registered Sucessfully");
System.out.println("Patient Id:"+id);
System.out.println("Reason:"+reason);
System.out.println("Amount to Pay:"+amount);

	}


	public static void main(String[] args) {
		
		
			Scanner sc=new Scanner(System.in);
try {
			System.out.println("Enter a Patient id:");
			int id=sc.nextInt();
			sc.nextLine();
			if(id<=0) {
				throw new InvalidPatientIdException("Invalid Patient Id");
			}
			
			
			System.out.println("Enter Reason for Sickness:");
			String reason=sc.nextLine();
			if(reason==null ||reason.trim().isEmpty()) {
				throw new InvalidReasonException("Reason cant be null");
			}
			
			
			System.out.println("ENter amount to pay:");
			double amount=sc.nextDouble();
			if(amount<=0) {
				throw new InvalidAmountException("Amount cant be zero");
			}
			
			
			
			registerPatient(id,reason,amount);
		}
		catch(InvalidPatientIdException e) {
			System.out.println("InvalidPatientIdException:"+e.getMessage());
		}
        catch(InvalidReasonException e) {
        	System.out.println("InvalidReasonException:"+e.getMessage());
        }
		catch(InvalidAmountException e) {
			System.out.println("InvalidAmountException:"+e.getMessage());
		}finally {
		sc.close();
	}

}
}