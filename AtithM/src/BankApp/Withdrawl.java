package BankApp;

public class Withdrawl extends credit{
     int Wamount;
     
     public Withdrawl() {
		// TODO Auto-generated constructor stub
	}

	 public Withdrawl(int credits ,int wamount) {
		super(credits);
		Wamount = wamount;
	 }
	 
	 public void Wamount() {
		 
		 if(Wamount<=amount) {
		 amount=amount-Wamount;
		 
		 System.out.println("Withdraw "+Wamount +"amount successfully");
		 System.out.println("Current balance is"+amount);
	     }else {
	    	 System.out.println("Insufficient balance Enter  Valid amount");
	     }
		 
		 
	 }
}
