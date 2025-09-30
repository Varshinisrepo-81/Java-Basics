package main;
import java.util.Scanner;
public class recursive_factorial {
	public static int fact(int n) {
		if(n==0||n==1) {
			return 1;
		}
		else {
			return n*fact(n-1);
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	recursive_factorial obj=new recursive_factorial();
	System.out.println(obj.fact(n));
}
}
