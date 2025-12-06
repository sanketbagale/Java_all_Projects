package BankApp;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		//Creadit c=new Creadit(1000);
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your choice->");
		System.out.println("1.Credit amount: ");
		System.out.println("2.Withdrawl amount: ");
		
		int choice=sc.nextInt();
		
		switch(choice) {
		
		case 1:{
			System.out.println("Enter amount to credit:");
			int a=sc.nextInt();
			Withdrawl w=new Withdrawl(a,0);
			w.validPin();
			w.camount();
			break;
		 }
		case 2:{
			System.out.println("Enter amount to withdrawl:");
			int b=sc.nextInt();
			Withdrawl w=new Withdrawl(0,b);
			w.validPin();
			w.wamount();
			break;
		 }
		
		default:{
			System.out.println("!!Invalid input!!");
		}
		}
		
		

	}

}
