package data;

public abstract class Account {
	private int accno;
	private String name;
	protected double balance;
	
	
	public Account(int accno, String name, double balance ) {
		this.accno =accno;
		this.name = name;
		this.balance=balance;
	}
	
	public void display() {
		System.out.println("Name : "+ name + "\naccno : "+ accno +"\nbalance : " + balance);
	}
	
	
	
	public abstract void withdraw(double amt);

	public double calBalance() {
		return balance;
	}
	
}
