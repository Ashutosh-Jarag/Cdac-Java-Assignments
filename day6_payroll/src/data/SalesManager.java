package data;

public class SalesManager extends Employee {
	
	private double commisions;

	public SalesManager(double basicSalary, double commisions) {
		super(basicSalary);
		this.commisions = commisions;
	}

	@Override
	public double calculateSalary() {
		return basicSalary+commisions;
	}
	
	public double showCommision() {
		return commisions;
		
	}

}
