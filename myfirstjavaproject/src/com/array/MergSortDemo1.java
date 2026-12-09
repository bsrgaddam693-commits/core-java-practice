package com.array;

import java.util.Arrays;

public class MergSortDemo1 {
	static void divide(int[] arr) {

		if (arr.length == 1) {
			return;
		}

		int[] left = new int[arr.length / 2];
		int[] right = new int[arr.length - left.length];

		int i;

		for (i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}
		for (int j = 0; j < right.length; j++) {
			right[j] = arr[i++];
		}

		divide(left);
		System.out.println("LEFT:" + Arrays.toString(left));

		divide(right);
		System.out.println("RIGHT:" + Arrays.toString(right));

		mergsort(left, right, arr);
	}

	static void mergsort(int[] left, int[] right, int[] arr) {

		int i = 0;
		int j = 0;
		int k = 0;

		while (i < left.length && j < right.length) {

			if (left[i] < right[j]) {
				arr[k++] = left[i++];
			} else {
				arr[k++] = right[j++];
			}
		}
		while (i < left.length) {
			arr[k++] = left[i++];
		}
		while (j < right.length) {
			arr[k++] = right[j++];
		}
	}

	public static void main(String[] args) {
		System.out.println("Main method strated");
		int[] arr = { 6, 5, 4, 3 };
		divide(arr);
		System.out.println("After sorting:" + Arrays.toString(arr));
	}

}
