package com.oops.abstraction;

public abstract class Payment {
	
	//abstract method
	public abstract void makePayment();
	
	//concrete method
	public void displayPayment() {
		System.out.println("Welcome to Payment System");
	}

}
