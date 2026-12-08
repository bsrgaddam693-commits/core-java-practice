package com.oops.inheritance;

public class Vcube {
	
	public static void main(String[] args) {
		
		Laptop l=new Laptop();
		
		l.setBrand("Samsung");
		l.setPrice(32000);
		
		l.setRam(16);
		l.setProcessor("Intel I5");
		
		Mobile m=new Mobile();
		
		m.setBrand("Samsung");
        m.setPrice(25000);
        m.setCamera("50 MP");
        m.setBattery(5000);
		
       Brand b1=l;
        Brand b2=m;
        
        b1.displayDetails();
        b2.displayDetails();
        
        l.RunIde();
        l.compilecode();
        
        m.methodCall();
        m.takePhoto();
		
		

	}

}
