package com.collections;

import java.util.ArrayList;
import java.util.List;

public class List2 {

	public static void main(String[] args) {

		List<Integer> jerseyNumbers = new ArrayList<>();

		jerseyNumbers.add(18);
		jerseyNumbers.add(45);
		jerseyNumbers.add(33);
		jerseyNumbers.add(77);

		jerseyNumbers.add(3, 7);
		System.out.println(jerseyNumbers);
		
	}

}
