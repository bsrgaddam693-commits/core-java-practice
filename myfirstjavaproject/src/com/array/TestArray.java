package com.array;

import java.util.Scanner;

public class TestArray {
	public static void main(String[] args) {
		int[] a = { 7, 4, 5, 6, 8, 2 };
		int k = 3;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {

				if (a[i] < a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;

				}
			}

		}
         System.out.println("Kth largest number:"+a[k-1]);
	}

}
