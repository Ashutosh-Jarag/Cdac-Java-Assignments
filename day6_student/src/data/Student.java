package data;

public class Student {
	private int  rollno;
	private String name;
	private double marks;
	
	
	
	public Student() {
		super();
	}



	public Student(int rollno, String name, double marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}
	
	
	public int getRollNo() {
		return rollno;
		
	}
	
	public String getName() {
		return name;
	}
	
	public double getMarks() {
		return marks;
	}
	
	public void display() {
		System.out.println("Roll No : " + rollno + "Name : "+name + "\n Marks : "+marks);
	}

}






