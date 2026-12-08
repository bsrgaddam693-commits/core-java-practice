package com.oops.inheritance;

 class Sport{
	void play() {
		System.out.println("Playing Sports Body healthy");
	}
}

class Cric extends Sport{
	void crick() {
		System.out.println("Playing Cricket Makes Man Happy");
	}
	
}
class Football extends Sport{
	void football() {
		System.out.println("Football is worlds famous sport");
	}
}
class Tennis extends Sport{
	void tennis() {
		System.out.println("Tennis is Individual Sport");
	}
}
public class HierachialInheritance {

	public static void main(String[] args) {
		
		Cric c=new Cric();
		c.play();
		c.crick();
		
		Football f=new Football();
		f.play();
		f.football();
		
		Tennis t=new Tennis();
		t.play();
		t.tennis();
		

	}

}
