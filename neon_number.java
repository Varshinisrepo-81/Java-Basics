package main;
import java.util.*;
public class neon_number {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int squared_num=num*num;
		int sum=0;
		while(squared_num>0) {
			int digit=squared_num%10;
			sum=sum+digit;
			squared_num=squared_num/10;
		}
		if(num==sum) {
			System.out.println("The given number is a Neon number");
		}
		else {
			System.out.println("Not a neon number");
		}
	}

}
