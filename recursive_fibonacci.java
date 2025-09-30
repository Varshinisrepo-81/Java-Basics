package main;
import java.util.Scanner;
public class recursive_fibonacci{
	public static int fib(int n) {
		if(n==0) {
			return 0;
		}
		else if(n==1) {
			return 1;
		}
		
		else {
			return (n-2)+fib(n-1);
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	recursive_fibonacci obj=new recursive_fibonacci();
	System.out.println(obj.fib(n));
}
}
