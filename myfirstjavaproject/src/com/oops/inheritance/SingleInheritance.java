package com.oops.inheritance;

class Sports {
	void play() {
		System.out.println("Playing Sports are Healthy");
	}
}

class Cricket extends Sports {
	void crick() {
		System.out.println("Cricket makes man happy");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
		Cricket c=new Cricket();
		c.play();
		c.crick();

	}

}
