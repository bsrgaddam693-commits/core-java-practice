package com.collections;

import java. util.Collection;
import java.util.Iterator;
import java.util.ArrayList;



public class UpCasting {

	public static void main(String[] args) {
		
		Collection<Integer> c1=new ArrayList<>();
		
		c1.add(10);
		c1.add(20);
		c1.add(25);
		c1.add(40);
		c1.add(55);
		
		int evencount=0;
		int oddcount=0;
		
		Iterator<Integer>itr=c1.iterator();
		
		while(itr.hasNext()) {
			int x=itr.next();
			if(x%2==0) {
				evencount++;
			}
			else {
				oddcount++;
			}
		}
		System.out.println("Count of even number:"+evencount);
		System.out.println("Count of odd number:"+oddcount);
	}

}
