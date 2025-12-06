package BankApp;

public class Creadit extends Valid {
   int camount;
   
   public Creadit() {
	
   }

   public Creadit(int camount) {

	this.camount = camount;
   }
   
   public void camount() {
	   
	   if(pin==userPin) {
		   
		   amount=amount+camount;
		   System.out.println("Amount added: "+camount);
		   System.out.println("Current amount: "+amount);
		   
	   }else {
		   System.out.println("Enter valid pin..");
	   }
	   
   }
   
}
