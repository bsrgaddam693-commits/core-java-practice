package com.array;

public class Kth_Largest {

	public static void main(String[] args) {
		int[] a = { 7, 4, 5, 6, 8, 2 };
		int k = 3;
		
		boolean[] visited=new boolean[a.length];
		int largest=0;
		
		for(int i=0;i<=k;i++) {
			
			int max=Integer.MIN_VALUE;
			int index=-1;
			
			for(int j=0;j<a.length;j++) {
				if(a[j]>max && visited[i]==false){
					
					max=a[j];
					index=j;
				}
			}
			largest=max;
			visited[index]=true;
		}
		
		
		System.out.println(k+"rd largest element:"+largest);		

	}

}
