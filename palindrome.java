package main;

import java.util.Arrays;
public class palindrome {
	public static void main(String[] args) {
		int[] arr= {1,2,3,1};
		boolean b=true;
		for(int i=0;i<=arr.length/2;i++) {
			if(arr[i]!=arr[arr.length-i-1]) {
				b=false;
				break;
			}}
			if(b) {
				System.out.println("Palindrome");
			}
			else{
				System.out.println("Not Palindrome");
			}
			
		
		
	}

}
