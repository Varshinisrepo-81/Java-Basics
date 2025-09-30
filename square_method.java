package main;
import java.util.*;
public class square_method {
	
	int square_num(int a) {
		return a*a;
	}
	public static void main(String[] args) {
		square_method obj = new square_method();
		System.out.println(obj.square_num(45));
	}

}
