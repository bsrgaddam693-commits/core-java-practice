package com.oops.abstraction;

public class PaymentImpl {

	public static void main(String[] args) {
		
		System.out.println("----------------------------------------------");
		Payment p=new UpiPayment();
		p.displayPayment();
		p.makePayment();
		
		System.out.println("----------------------------------------------");
		
		Payment p1=new CreditCardPayment();
		p1.displayPayment();
		p1.makePayment();
		
		System.out.println("----------------------------------------------");
		
		Payment p2=new NetBankingPayment();
		p2.displayPayment();
		p2.makePayment();
		
		System.out.println("----------------------------------------------");

	}

}
