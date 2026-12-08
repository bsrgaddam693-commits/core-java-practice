package com.oops.inheritance;

public class Account {
	private long accountNumber;
	private double balance;
	private String name;
 
	public Account(long accountNumber,double balance,String name) {
		super();
		this.accountNumber=accountNumber;
		this.balance = balance;
		this.name = name;	
	}
	
	public void setAccountNumber(long AccountNumber) {
		this.accountNumber = accountNumber;
	}

	public long getAccountNumbner() {
		return accountNumber;
	}

	public void setBalance(double Balance) {
		if (balance > 0) {
			this.balance = balance;
		} else {
			System.out.println("Invalid mount");
		}
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	void setName(String Name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
	
	}

