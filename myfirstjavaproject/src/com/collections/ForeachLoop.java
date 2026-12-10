package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ForeachLoop {

	public static void main(String[] args) {
		
		Collection<String>names=new ArrayList<>();
		
		names.add("Rahul");
		names.add("Pant");
		names.add("Axar");
		
		for(String name:names) {
			System.out.println(name);
		}
		
		
	}

}
