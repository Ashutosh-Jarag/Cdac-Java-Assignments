package entities;

public class Person {
	private String name;
	private int age;
	
	
	public Person(String name, int age) {
		
		boolean flag = true;
		
		if(name.length() < 3 || name.length() <= 7)
			flag = false;
		
	}
	
	

}
