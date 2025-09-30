package main;
import java.util.Scanner;
public class grade {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char a=sc.next().charAt(0);
		switch(a) {
		case 'O':{
			System.out.println("Out standing");
			break;
		}
		case 'A':{
			System.out.println("Excellent");
			break;
		}
		case 'B':{
			System.out.println("Very Good");
			break;
		}
		case 'C':{
			System.out.println("Good");
			break;
		}
		case 'D':{
			System.out.println("Satisified");
			break;
		}
		case 'U':{
			System.out.println("need improvement");
			break;
		}
		case 'R':{
			System.out.println("Poor/Arrear");
			break;
		}
	   default:{
			System.out.println("Invalid");
			break;
		}
		
	}
	}

}
