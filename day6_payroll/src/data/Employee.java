package data;

abstract class Employee {
	
	protected double basicSalary;
	
	public Employee(double basicSalary) {
		this.basicSalary = basicSalary;
	}
	
	public abstract double calculateSalary(); 

}
