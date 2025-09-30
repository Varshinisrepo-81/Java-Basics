package main;
import java.util.*;
public class max_num_with_method{
	
	
	//method with parameter & method with return value
	int max_num(int a,int b) {
		return (a>b)?a:b;
	}
	public static void main(String[] args) {
		max_num_with_method obj = new max_num_with_method();
		System.out.println(obj.max_num(45,90));
	}

}
idle
