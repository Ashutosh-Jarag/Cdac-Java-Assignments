package data;

public class Programmer extends Employee {
	
	private double overtimePay;
	
	public Programmer(double basicSalary, double overtimePay) {
		super(basicSalary);
		this.overtimePay = overtimePay;
	}



	@Override
	public double calculateSalary() {
		return basicSalary + overtimePay;
		
	}
	
	public double soeOvertimePay() {
		return overtimePay;
	}

}
