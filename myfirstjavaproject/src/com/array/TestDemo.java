package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class TestDemo {
	
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many time rotate");
		int r =sc.nextInt();
		
		int[]arr= {1,2,3,4,5,6,7,8};
		
        int start=0;
        int end=arr.length-1;
        
        rotationalArray(arr,r);
        
        System.out.println("After reverse:"+Arrays.toString(arr));
		
	}
	static void rotationalArray(int[]arr ,int r) {
		int start=0;
		int end=arr.length-1;
		reverseArray(arr,start,end);
		reverseArray(arr,start,r-1);
		reverseArray(arr,r,end);
		
	}

	private static void reverseArray(int[] arr, int start, int end) {
		int temp=0;
		
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		
	}

}
