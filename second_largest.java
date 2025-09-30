package main;

import java.util.Arrays;

public class second_largest {
	public static void main(String[] args) {
		
		int[] arr= {1,7,9,4,10,8};
		int n=arr.length;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			System.out.print(arr[i]+" ");
		}
		System.out.println("Second largest "+arr[n-2]);
		
	}
}
