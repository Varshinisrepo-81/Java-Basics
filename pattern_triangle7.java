package main;
import java.util.*;
public class pattern_triangle7 {
	
	
	//inverted pascal's triangle
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = n; i >= 0; i--) {
            for (int j = 0; j <= n-i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k <= i; k++) {
                System.out.print("* ");
        	}
            System.out.println();
           }
        }
    }
