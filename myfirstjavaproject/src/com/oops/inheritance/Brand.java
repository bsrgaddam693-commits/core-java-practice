package com.oops.inheritance;

public class Brand {
	
	private String brand;
	private int price;
	
	public void setBrand(String brand) {
		this.brand=brand;
	}
     
	public String getBrand() {
		return brand;
	}
	
    public void setPrice(int price) {
    	this.price=price;
    }
    
    public int getPrice() {
    	return price;
    }
    
    public void displayDetails() {
    	System.out.println("Brand:"+brand);
    	System.out.println("Price:"+price);
    }
}
