package Comparer;

import data.*;

public class NameComparer implements Comparer{
	
	public int compare(Object o1, Object o2) {
		Student s1 = new Student();
		Student s2 = new Student ();
		
		return s1.getName().compareTo(s2.getName());
	}

}
