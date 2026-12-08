package com.oops.abstraction;

public class Lion implements Animal{

	@Override
	public void sound() {
		System.out.println("Sounds like a Hunter");
		
	}

	@Override
	public void eat() {
		System.out.println("Lion eats fresh flesh");
		
		
	}

	@Override
	public void walk() {
		System.out.println("Walk with full confidence ");
		
		
	}
	
	

}
