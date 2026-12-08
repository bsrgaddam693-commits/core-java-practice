package com.exceptionhandling;

public class ExceptionHandlingdemo3 {

	public static void main(String[] args) {
		
		int[]arr=new int[4];
		
		try {
			arr[0]=10;
			arr[1]=20;
			arr[2]=30;
			arr[3]=40;
			arr[4]=50;
			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
for(int a:arr) {
	System.out.println(a);
	
}

	}

}
