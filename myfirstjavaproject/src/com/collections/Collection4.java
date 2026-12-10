package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection4 {

	public static void main(String[] args) {

		Collection<Integer> List = new ArrayList<>();

		List.add(10);
		List.add(20);
		List.add(30);
		List.add(49);
		List.add(50);
		List.add(60);
		List.add(77);
		List.add(80);
		List.add(90);
		List.add(100);

		int evennumber = 0;
		int oddnumber = 0;

		for (int num : List) {
			if (num % 2 == 0) {
				evennumber++;
			} else if (num % 2 != 0) {
				oddnumber++;
			}
		}
		System.out.println("Even number count:" + evennumber);
		System.out.println("Odd number count:" + oddnumber);

	}

}
