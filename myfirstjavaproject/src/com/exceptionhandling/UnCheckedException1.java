package com.exceptionhandling;

import java.util.Scanner;

public class UnCheckedException1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a first number:");
		int a=sc.nextInt();
		
		System.out.println("Enter a second number:");
		int b=sc.nextInt();
		try {
		System.out.println(a/b);
		}
		catch(ArithmeticException e) {
			System.out.println("Catch 1 called");
			e.printStackTrace();
		}
	//	}catch(InputMismatchException e) {
	//		System.out.println("Catch IME");
	//		e.printStackTrace();
	//	}
		
		
		System.out.println("Hello !!");
		System.out.println("Hello Good morning !!");
		System.out.println("hello good evening");
		
		

	}

}