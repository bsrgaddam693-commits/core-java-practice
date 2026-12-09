package arrays;

import java.util.Arrays;

public class TestBubbole {

	public static void main(String[] args) {
		int[]arr= {9,5,7,2};
		
		System.out.println("Beforesorting:"+Arrays.toString(arr));
		
		int temp=0;
		int count1=0;
		int count2=0;
		
		for(int i=0;i<arr.length-1;i++) {
			count1++;
			for(int j=0;j<arr.length-1-i;j++) {
				count2++;
				if(arr[j]>arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
			
		}
		System.out.println(count1);
		System.out.println(count2);
		System.out.println("Beforesorting:"+Arrays.toString(arr));

	}

}
