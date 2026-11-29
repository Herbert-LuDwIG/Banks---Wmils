package bank;

public class NorekinuKarte {
	 private String number;
	 private String owner;
	 private String cvc;
	 private double balance;
	
	 public NorekinuKarte(String number, String owner, String cvc, double balance) {
	    this.number = number;
	    this.owner = owner;
	    this.cvc = cvc;
	    this.balance = balance;
	 }
	 
	 public double getBalance() {
		 return balance;
	 }
	 
	 public String getNumber() {
		    return number;
		}
}
