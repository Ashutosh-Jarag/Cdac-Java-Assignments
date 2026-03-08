package data;

public class Admin extends Employee {
	private double allowance;

	public Admin(double basicSalary, double allowance) {
		super(basicSalary);
		this.allowance = allowance;
	}

	@Override
	public double calculateSalary() {

		return basicSalary+allowance;
	}
	
	public double showAllownace() {
		return allowance;
	}

}
