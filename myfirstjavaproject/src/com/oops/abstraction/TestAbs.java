package com.oops.abstraction;

public abstract class TestAbs implements TestIn1 {

	final static int a=10;
	int x=00;
	
	
	{
		// instance block
		System.out.println("Instance blocks called");
	}

	static {
		// static block
		System.out.println("Static blocks called"); 
		
	}

	TestAbs() {
		System.out.println("No-arg constructor called");
	}

	abstract void welcome();

	void method6() {
		System.out.println("Concreate methods from TestAbs");
	}

	@Override
	public void method1() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method3() {
		System.out.println("Method 3 called from TestAbs");

	}

	@Override
	public void method4() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method5() {
		// TODO Auto-generated method stub

	}
}