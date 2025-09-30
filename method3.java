package main;
import java.util.*;
public class method3 {

	// method without parameter and with return value
	
	int add() {
		int a=8;
		int b=10;
		return a+b;
	}
	
	public static void main(String[] args) {
		method3 obj=new method3();
		System.out.println(obj.add());
	}
}
