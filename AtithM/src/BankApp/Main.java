package BankApp;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	 Scanner sc=new Scanner(System.in);	
	 
	 System.out.println("Enter choice ");
	 System.out.println("1.credit");
	 System.out.println("2.Withrawl");
	 int choice =sc.nextInt();
	 
	 switch(choice) {
	 
	 case 1:{
		 
		 System.out.println("Enter a Credit amount");
		 int a=sc.nextInt();
		 Withdrawl w=new Withdrawl(a,0);
		 w.validAcNo();
		 w.showCredit();
		 break;
	        }
	 
	 case 2:{
		 System.out.println("Enter a Withdraw amount");
		 int b=sc.nextInt();
		 Withdrawl w=new Withdrawl(0,b);
		 w.validAcNo();
		 w.Wamount();
		 break;
		 
	 }
	 default:{
		 System.out.println("...Enter valid input...");
	 }
	 }
	 
	 
      
      
      
      
     
     
     
      
	}

}
