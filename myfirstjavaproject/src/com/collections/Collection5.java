package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collection5 {
	public static void main(String[] args) {
		
		Collection<Integer> number = new ArrayList<>();
		
		number.add(10);
		number.add(11);
		number.add(20);
		number.add(19);
		number.add(100);
		number.add(170);
		number.add(199);
		number.add(19);
		number.add(39);
		number.add(77);
		number.add(200);
		
		int evencount=0;
		int oddcount=0;
		
		Iterator<Integer> itr = number.iterator();
		
		while(itr.hasNext()) {
			int x=itr.next();
			if(x%2==0) {
				evencount++;
			}else {
				oddcount++;
			}
		}
		System.out.println("Even number count:"+evencount);
		System.out.println("Odd number count:"+oddcount);
		
	}

}
