package com.collections;

import java.util.Collection;
import java.util.ArrayList;

public class AddallMethod {

	public static void main(String[] args) {
		
		Collection <String> boys=new ArrayList<>();
		
		boys.add("Virat");
		boys.add("Rohit");
		boys.add("gill");
		
		Collection <String> girls=new ArrayList<>();
		girls.add("Smriti");
		girls.add("Harman");
		girls.add("Shreyanka");
		
		Collection <String> players=new ArrayList<>();
		
		players.addAll(boys);
		players.addAll(girls);
		
		System.out.println(players);
	}

}
