package com.oops.inheritance;

class Sports1{
	void play() {
		System.out.println("Playing Sports Body healthy");
	}
}

class Cricket1 extends Sports1{
	void crick() {
		System.out.println("Playing Cricket Makes Man Happy");
	}
	
}
class Ipl extends Cricket1{
	void ipl() {
		System.out.println("IPL is talent schout for India");
	}
}
public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		Ipl ipl=new Ipl();
		ipl.play();
		ipl.crick();
		ipl.ipl();
		

	}

}
