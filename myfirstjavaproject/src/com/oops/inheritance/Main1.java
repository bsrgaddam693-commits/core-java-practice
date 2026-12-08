package com.oops.inheritance;

class Vehicle1{
	int speed=50;
	
	void display() {
		System.out.println("Vehicle Speed is:"+speed);
	}
}
class Car1 extends Vehicle1{
	int speed=100;
	@Override
	 void display() {
		 System.out.println("Car Speed is :"+speed);
	 }
}

public class Main1 {

	public static void main(String[] args) {
		
     Vehicle1 v=new Car1();
     System.out.println("Vehicle speed is:"+v.speed);
     v.display();
	}

}
