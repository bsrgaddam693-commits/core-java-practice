package com.oops.abstraction;

public class Cheetah implements Animal {

	@Override
	public void sound() {
		System.out.println(" Cheetah Sounds like a terror");
		
	}

	@Override
	public void eat() {
		System.out.println("Cheetah eats what it hunt");
		
	}

	@Override
	public void walk() {
		
		System.out.println("It walks with authority");
	}
		
		@Override
		public void sleep() {
			System.out.println("Cheetah dont sleep at nights ");
		}
		
	}


