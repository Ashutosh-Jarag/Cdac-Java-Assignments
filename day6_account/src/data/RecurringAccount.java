package data;

public class RecurringAccount extends Account {
	
	private double installment_amt;
	private double noOfInstallments;

	public RecurringAccount(int accno, String name, double balance, double installment_amt) {
		super(accno, name, balance);
		this.installment_amt=installment_amt;
		this.noOfInstallments=noOfInstallments;
		
	}

	@Override
	public void withdraw(double amt) {
		System.out.println("not allowed");
		
	}

}
