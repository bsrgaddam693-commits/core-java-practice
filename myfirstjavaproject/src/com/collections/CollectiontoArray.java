package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectiontoArray {

	public static void main(String[] args) {

		Collection<String> rm = new ArrayList<>();

		rm.add("Ronaldo");
		rm.add("Benzema");
		rm.add("Bale");
		rm.add("Modric");
		rm.add("Toni");

		Object[] obs = rm.toArray();
		for (Object o : obs) {
			System.out.println(o);
		}
		String[] str = rm.toArray(new String[rm.size()]);
		for (String s : str) {
			
		System.out.println(s);
	}

}
}
