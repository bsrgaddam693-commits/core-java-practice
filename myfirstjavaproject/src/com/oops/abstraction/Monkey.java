package com.oops.abstraction;

public class Monkey implements Animal {

	@Override
	public void sound() {
		System.out.println("Monkey sounds like kich kich!!");
		
	}

	@Override
	public void eat() {
		System.out.println("Monkey is a vegetarian");
		
		
	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also jump");
		
		
	}

}
