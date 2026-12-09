package com.array;

public class TestMinMax {
	public static void main(String[]args) {
		
		int[] numbers= {7,4,3,1,18,45,33,9,99};
		
		int min=numbers[0];
		int max=numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]<min) {
				min=numbers[i];
			}
			else if(numbers[i]>max) {
				max=numbers[i];
				
				
			}
		}
		System.out.println(min);
		System.out.println(max);
		
	}

}
