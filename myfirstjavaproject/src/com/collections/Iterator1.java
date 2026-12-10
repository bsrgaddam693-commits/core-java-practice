package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iterator1 {

	public static void main(String[] args) {
		
		Collection<String>names=new ArrayList<>();
		
		names.add("Finch");
		names.add("Warner");
		names.add("Watson");
		names.add("Smith");
		names.add("Clark");
		
		Iterator<String> itr=names.iterator();
		while(itr.hasNext()) {
		System.out.println(itr.next());
		
	}
	}

}
