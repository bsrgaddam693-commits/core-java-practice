package com.collections;

import java.util.ArrayList;
import java.util.List;

public class List1 {

	public static void main(String[] args) {

		List<String> bo = new ArrayList<>();

		bo.add("Rohit Sharma");
		bo.add("Shubaman Gill");
		bo.add("Virat Kohli");
		bo.add("Shreyas Iyer");
		bo.add("KL rahul");

		bo.add(3, "Axar patel");
		bo.add(4, "Hardik Pandya");
		System.out.println(bo);
	}

}
