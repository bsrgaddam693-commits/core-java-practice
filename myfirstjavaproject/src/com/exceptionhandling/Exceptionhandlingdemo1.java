package com.exceptionhandling;

import java.util.Scanner;

public class Exceptionhandlingdemo1 {

	public static void main(String[] args) {
		
		
			
		
		Scanner sc=new Scanner(System.in);
		try {
			
		
		System.out.println("Enter 1st number:");
		
		String s1=sc.next();
		
		System.out.println("Enter 2nd number:"); 
		
		String s2=sc.next();
		
		int a=Integer.parseInt(s1);
		
		int b=Integer.parseInt(s2);
		
		int result=a/b;
		
		System.out.println("Division result:"+result);
		
		int []array= {10,25,22,6,18};
		System.out.println("Enter Array index no:");
		
		int index=Integer.parseInt(sc.next());
		
		System.out.println("Array elements:"+array[index]); 
		
		}
		catch(ArithmeticException e) {
			System.out.println("Error:Cannot divide by zero");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Error:Invalid array index");
		}
		
		catch(NumberFormatException e) {
			System.out.println("Error:Please enter valid numbers");
		}
		finally {
			sc.close();
		}

	}

}
