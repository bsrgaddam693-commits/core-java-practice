package com.oops.abstraction;

public class TestAnimal {

	public static void main(String[] args) {

		System.out.println("Welcome to animal Park");
		
		System.out.println("==========Lion INFO============");
		
		Animal l = new Lion();
		l.eat();
		l.sound();
		l.walk();
		l.sleep();
		Animal.breath();
		
		System.out.println("==========Cheetah INFO============");
		
		Animal c = new Cheetah();
		c.eat();
		c.sound();
		c.walk();
		c.sleep();
		Animal.breath();
		
		System.out.println("==========Monkey INFO============");
		
		Animal m=new Monkey();
		m.eat();
		m.sound();
		m.walk();
		m.sleep();
		Animal.breath();
		
		
	}

}
