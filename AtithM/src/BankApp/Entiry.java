package BankApp;

import java.util.Scanner;

public class Entiry {
   
	int AcNo=101;
	int userAcNo;
	int amount=50000;
	Scanner sc=new Scanner(System.in);
	

	
	 public void validAcNo() {
		System.out.println("Enter your account no:");
		userAcNo=sc.nextInt();
	}
	
}
