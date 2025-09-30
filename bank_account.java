package main;
import java.util.*;
public class bank_account {
	int acc;
	int amount_current;
	bank_account(int n){
		
		acc=110;
		amount_current=n;
		System.out.println("Account no: "+acc);
		System.out.println("Initial amount: "+amount_current);
	}
	void deposit_method(int c) {
	    amount_current+=c;
		System.out.println("Current_Balance: "+amount_current);
	}
	void withdraw_method(int withdraw_amount) {
		if(amount_current>=withdraw_amount) {
			amount_current-=withdraw_amount;
			System.out.println("Balance after withdrawal: "+amount_current);
		}			
		else {
			
			System.out.println("Insufficient Balance can't proceed transaction");
		}
	}
	public static void main(String[] args) {
		bank_account obj=new bank_account(5000);
		obj.deposit_method(2000);
		obj.withdraw_method(5000);
		obj.withdraw_method(5000);
	}
}

