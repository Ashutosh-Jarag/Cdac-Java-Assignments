package day3;

class Account {
	private int accNo;
	private double balance;
	private static float interest;

	static {
		interest = 7.25f;
	}

	public Account(int accNo, double balance) {
		this.accNo = accNo;
		this.balance = balance;
	}

	public void Display() {
		System.out.println("Account Number = " + accNo);
		System.out.println("Balance = " + balance);
		System.out.println("Interest Value = " + interest);
	}

	public double simpleInterest() {
		return balance * (interest / 100);
	}

	public double checkBalance() {
		return balance + simpleInterest();
	}

	public static void ChangeInterest(float newInterest) {
		interest = newInterest;
	}

}

public class BankAccount {
	public static void main(String[] args) {

		/*
		 * Account a1 = new Account(123,10000);
		 * a1.Display();
		 * a1.simpleInterest();
		 * a1.checkBalance();
		 * Account.ChangeInterest(3.0f);
		 * a1.Display();
		 */
		Account a2 = new Account(12, 100000);

		System.out.println("---- Accounts Details ----");
		a2.Display();
		System.out.println("---- Interest ----");
		System.out.println("Interest: " + a2.simpleInterest());
		System.out.println("Balance after Interest: " + a2.checkBalance());

		System.out.println("---- Change Interest ---- ");
		System.out.println("After Interest Rate Change : ");
		Account.ChangeInterest(5.0f);
		a2.Display();
	}

}