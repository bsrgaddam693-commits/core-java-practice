package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection7 {

	public static void main(String[] args) {
		Collection<String>names=new ArrayList<>();
		
		names.add("Starc");
		
		if(names.isEmpty()) {
			names.add("Rahul");
			names.add("Axar");
			names.add("pant");
					
		}
		System.out.println(names);

	}

}
