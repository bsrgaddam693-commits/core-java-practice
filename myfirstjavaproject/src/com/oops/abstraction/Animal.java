package com.oops.abstraction;

public interface Animal {

	public static final String ORG_NAME = "VCUBE";

	public abstract void sound();

	public abstract void eat();

	public abstract void walk();

	default void sleep() {
		System.out.println("Most of the Animals sleep time is night");
		hello();
	}
		static void breath() {
			System.out.println("All  animals Must breath ");
			hello();
		}
		
		private static void hello() {
			System.out.println("Hello");
			System.out.println("Hello");
			System.out.println("Hello");
		}

}
