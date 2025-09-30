package main;
import java.util.*;
public class method4 {

	// method with parameter and with return value
	
	int add(int a,int b) {
		return a+b;
	}
	
	public static void main(String[] args) {
		method4 obj=new method4();
		System.out.println(obj.add(5,3));
	}
}
