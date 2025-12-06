package BankApp;

public class Withdrawl extends Creadit {
  int Wamount;
  
  public Withdrawl() {
	// TODO Auto-generated constructor stub
  }

  public Withdrawl(int camount, int Wamount) {
	super(camount);
	this.Wamount = Wamount;
  }
  
  public void wamount() {
	  
	  if(Wamount<=amount) {
		  
		  amount=amount-Wamount;
		  System.out.println("Withdraw amount: "+Wamount);
		  System.out.println("Current balance:"+amount);
	  }else {
		  System.out.println("Enter valid amount...");
	  }
  }
  
}
