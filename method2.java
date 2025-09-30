package main;
import java.util.*;
public class method2 {

	// method with parameter and without return value
	
	void add(int a,int b) {
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		method2 obj=new method2();
		obj.add(3,3);
	}
}
