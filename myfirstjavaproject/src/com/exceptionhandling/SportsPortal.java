package com.exceptionhandling;

import java.util.Scanner;

public class SportsPortal {

	static void registerPlayer(int playerid,String Sportname,double Registartionfee) throws InvalidPlayerIdException,InvalidSportNameException,InvalidRegistrationFeeException{
		
		if(playerid<=0) {
			throw new InvalidPlayerIdException("Player id cant be zero");
		}
		if(Sportname==null||Sportname.trim().isEmpty()){
			throw new InvalidSportNameException("Sport Name can not be null or empty");
			
			
		}
		if(Registartionfee<=0) {
			throw new InvalidRegistrationFeeException("Registration fee cant be zero or negative");
		}
		System.out.println("Player Registered Sucessfully"); 
		System.out.println("Player id:"+playerid);
		System.out.println("Sport Name:"+Sportname);
		System.out.println("Registation Fee:"+Registartionfee);
		
		
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter a Player id:");
			int playerid=sc.nextInt();
			sc.nextLine();
			if(playerid<=0) {
				throw new InvalidPlayerIdException("Player id cant be zero");
			}
			
			System.out.println("Enter a Sport Name:");
			String Sportname=sc.nextLine();
			if(Sportname==null||Sportname.trim().isEmpty()){
				throw new InvalidSportNameException("Sport Name can not be null or empty");
			}
			
			System.out.println("Enter amount to Pay:");
			double Registartionfee=sc.nextDouble();
			if(Registartionfee<=0) {
				throw new InvalidRegistrationFeeException("Registration fee cant be zero or negative");
			}
			registerPlayer(playerid,Sportname,Registartionfee);
		}
			
			catch(InvalidPlayerIdException e) {
				System.out.println("InvalidPlayerIdException:"+e.getMessage());
				
			}
			catch(InvalidSportNameException e) {
				System.out.println("InvalidSportNameException:"+e.getMessage());
			}
			catch(InvalidRegistrationFeeException e) {
				System.out.println("InvalidRegistrationFeeException:"+e.getMessage());
			}
		finally {
		sc.close();
		}
	}
}

