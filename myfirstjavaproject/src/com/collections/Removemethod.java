package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Removemethod {

	public static void main(String[] args) {
		
		Collection<String> rcb=new ArrayList<>();
		
		rcb.add("Virat");
		rcb.add("Salt");
		rcb.add("Padikkal");
		rcb.add("Patidar");
		
		Collection<String> mi=new ArrayList<>();
		
		mi.add("Rohit");
		mi.add("Dekock");
		mi.add("Surya");
		mi.add("Tilak");
		mi.add("Naman");
		
		Collection<String> ipl=new ArrayList<>();
		ipl.addAll(rcb);
		ipl.addAll(mi);
		
		mi.remove("Naman");
		
		
		
		ipl.removeAll(rcb);
		System.out.println(ipl);
		System.out.println(ipl.size());

	}

}
