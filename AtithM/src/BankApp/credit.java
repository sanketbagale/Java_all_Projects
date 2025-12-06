package BankApp;

import java.util.Scanner;

public class credit extends Entiry {
   
	Scanner sc=new Scanner(System.in);
	
	int credits;
	
	
	
	public credit() {
		// TODO Auto-generated constructor stub
	}



	public credit(int credits) {
		
		this.credits = credits;
	}
	
	public void showCredit() {
		if(AcNo==userAcNo) {
			
			
			amount=amount+credits;
		}
		
		System.out.println("Amount "+ credits +"added sucessfully");
		System.out.println("Current amount is :"+amount);
	}
	
}
