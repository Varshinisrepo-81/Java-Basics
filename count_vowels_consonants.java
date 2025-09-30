package main;
import java.util.*;
public class count_vowels_consonants {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		str.toLowerCase();
		
		int count=0;
		int sum=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a'&&ch<='z')
			{
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			
				count++;
			}}
			else {
				sum++;
			}
		}
		System.out.println("No of consonants: "+sum);
		System.out.println("No of vowels: "+count);
	}

}
