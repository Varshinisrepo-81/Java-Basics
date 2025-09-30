package main;
import java.util.*;
public class recursive_sum {
	public static int sum_num(int n) {
		if(n==1) {
			return 1;
		}
		else {
			return n+sum_num(n-1);
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		recursive_sum obj= new recursive_sum();
		System.out.println(obj.sum_num(n));
	}
}
