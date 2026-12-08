package com.oops.inheritance;

public class Mobile extends Brand {

	private String camera;
	private int battery;
	
	public void setCamera(String camera) {
		this.camera=camera;
	}
	public String getCamera() {
		return camera;
	}
	
	public void setBattery(int battery) {
		this.battery=battery;
	}

	public void methodCall() {
		System.out.println("Mobile is making call");
	}
	public void takePhoto() {
		System.out.println("Mobile is taking photo");
	}
	@Override
	
	public void displayDetails() {
		System.out.println("--------- Mobile Details -----------------");
		System.out.println("Brand:"+getBrand());
		System.out.println("Price:"+getPrice());
		System.out.println("Camera:"+ camera);
		System.out.println("Battery: " + battery + " mAh");
	}
}
