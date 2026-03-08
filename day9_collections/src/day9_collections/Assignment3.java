package day9_collections;

import java.util.HashSet;
import java.util.Objects;
import java.util.*;

class Student  implements Comparable<Student> {
	private int id;
	private String name;
	private String city;
	private float per;
	
	
	public Student() {
		this.id = 1;
		this.name = "Raju";
		this.city = "Pune";
		this.per = 93f;
	}


	public Student(int id, String name, String city, float per) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.per = per;
	}
	
	public int hashCode() {
		return Objects.hash(city);
	}
		
	public boolean equals(Object obj) {
		boolean flag = false;
		if (obj instanceof Student) {
			Student s = (Student)obj;
			
			if(this.id == s.id && this.name.equals(s.name) && this.city.equals(city)) {
				flag = true;
			}
		}
		
		return flag;
	}
		
		

	
	
	public String toString() {
		return id+" "+name+" "+city+" "+per;
		
	}


	@Override
	public int compareTo(Student o) {
		return this.id - o.id;
	}
	
	
	
}


public class Assignment3 {
	
	public static void main(String []args) {
		
		HashSet<Student> set = new HashSet<>();
		
		set.add(new Student());
		set.add(new Student(2,"virat","mumbai",80));
		set.add(new Student(3,"rohit","pune",50));
		set.add(new Student(4,"aman","kolhapur",30));

		
		System.out.println("Data : ");
		for (Student s:set) {
			System.out.println(s);
		}
		
		
		
	}
	
	

}
