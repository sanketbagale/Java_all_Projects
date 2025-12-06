package BankApp;

import java.util.Scanner;

public class Valid {
   
	int pin=101;
	int amount=50000;
	int userPin;
	Scanner sc=new Scanner(System.in);
	
	public void validPin() {
		System.out.println("Enter your pin:");
		 userPin=sc.nextInt();
	}
}
