package com.collections;

import java.util.ArrayList;
public class ArrayList1 {

	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<>();
		
		list.add(1);
		list.add(2);
		list.add(4);
		list.add(6);
		list.add(8);
		
		int min=list.get(0);
		int max=list.get(list.size()-1);
		
		ArrayList<Integer> missing=new ArrayList<>();
		
		for(int i=min;i<=max;i++) {
			if(!list.contains(i)) {
				missing.add(i);
			}
		}
		System.out.println("Given List:"+list);
		System.out.println("Missing Numbers:"+missing);
		

	}

}
