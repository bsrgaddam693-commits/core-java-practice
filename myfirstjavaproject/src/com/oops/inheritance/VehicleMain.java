package com.oops.inheritance;

public class VehicleMain {

public static void main(String[]args) {
	
	Car c=new Car();
	
	c.name="BMW";
	c.speed=180;
	
	c.start();
	
	System.out.println("Speed:"+c.speed);
	
	c.sunroof();
	c.stop();
	
	System.out.println("----------------------------------------------");
	
	Bike b=new Bike();
	
	b.name="RoyalEnfield";
	b.speed=110;
	
	b.start();
	
	System.out.println("Speed:"+b.speed);
	
	b.doWheelie();
	b.stop();
	
	System.out.println("----------------------------------------------");
	
	Truck t=new Truck();
	
	t.name="TATA";
	t.speed=90;
	
	c.start();
	System.out.println("Speed:"+t.speed);
	
	t.loadcargo();
	t.stop();
	
}
	

}
