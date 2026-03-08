package data;

public class Main {
	
	public static void main(String[] args) {
		Employee[] e1 = new Employee[3];
		
		e1[0] = new SalesManager(5000,1000);
		e1[1] = new Programmer(5000,1000);
		e1[2] = new Admin(5000,1000);
		
		for(Employee e : e1) {
			System.out.println("Salary : " + e.calculateSalary());		
		}
		
		
		//Employee[] e2 = new Employee[3];
		
		Employee e2 = new SalesManager(5000,5000);
		
		if(e2 instanceof SalesManager) {
			SalesManager sm = (SalesManager) e2;
			System.out.println(sm.showCommision());
		}
	}

}
