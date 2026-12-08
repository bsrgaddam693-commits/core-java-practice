package com.exceptionhandling;

public class ExceptionHandlingdemo4 {

	public static void main(String[] args) {
		
		try {	
		int a=10;
		int b=2;
		int c=a/b;
		
		String str="Virat Kohli";
		
		System.out.println(str.charAt(c));
		
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}

	}

}
