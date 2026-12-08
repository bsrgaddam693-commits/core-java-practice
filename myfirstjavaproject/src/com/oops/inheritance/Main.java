package com.oops.inheritance;

public class Main {

	public static void main(String[] args) {
		Adress a=new Adress("hyderabad");
		Student s1=new Student("Virat",a);
		
		//shawllow copy
		Student s2=s1;
		
		// Modifying address through copied object
		s2.adress.city="Bangalore";
		
		System.out.println("Orginal Student:");
		System.out.println("Name:"+s1.name);
		System.out.println("Adress:"+s1.adress.city);
		
		System.out.println("--------------------------------");
		
		System.out.println("Copied Student:");
		System.out.println("Name:"+s2.name);
		System.out.println("Adress:"+s2.adress.city);
		

	}

}
