package com.exceptionhandling;

import java.util.Scanner;

public class Exceptionhandlingdemo2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		
		System.out.println("Enter b number:");
		int b=sc.nextInt();
		
		String name="Java";
		
		try {
			System.out.println("try called");
			System.out.println(a/b);
			System.out.println(name.length());
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		catch(NullPointerException e) {
			System.out.println("Null POinter EXCEPTION ");
		}
		
		

	}

}
