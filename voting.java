package main;
import java.util.Scanner;
public class voting {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("Eligible to vote");
			if(age>=19&&age<25) {
				System.out.println("Adult vote");
			}
			else if(age>=25&&age<=59)
			{
				System.out.println("Senior vote");
			}
			else if(age>=60)
			{
				System.out.println("Senior Citizen vote");
			}
		}
		else {
			System.out.println("Not eligible to vote");
		}
		
		
	}
	
}
