package com.oops.inheritance;

public class Laptop extends Brand{
	
	public int ram;
	public String processor;
	
	public void setRam(int ram) {
		this.ram=ram;
	}
    
	public int getRam() {
		return ram;
	}
	
	public void setProcessor(String processor) {
		this.processor=processor;
	}
	public String getProcessor() {
		return processor;
	}
	
	public void RunIde() {
		System.out.println("Laptop running in IDE");
		
	}
	public void compilecode() {
		System.out.println("Laptop is Compiling Java Code");
		
	}
	@Override
	public void displayDetails() {
		System.out.println("-------- Laptop Details -----------------");
		System.out.println("Brand:"+getBrand()); 
		System.out.println("Price:"+getPrice());
		System.out.println("Ram:" + ram + "Gb");
		System.out.println("Processor:"+ processor);
		
	}
}
