package data;

public class SavingsAccount extends Account {
	
	static double interestRate = 0.05;

	public SavingsAccount(int accno, String name, double balance) {
		super(accno, name, balance);
		
	}

	public void display() {
		super.display();
		System.out.println("Interest Rate : " + interestRate);
	}

	@Override
	public void withdraw(double amt) {
		if(balance - amt >= 1000) {
			balance -=amt;
			System.out.println("Success");
		}
		else {
			System.out.println("Minimum balnace should be 1000");
		}
		
	}
	
	@Override
	public double calBalance() {
		return balance + (balance * interestRate);
				
	}
}
