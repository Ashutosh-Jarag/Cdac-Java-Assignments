package Comparer;

import data.*;
import data.Student;

public class RollComparer implements Comparer{

	@Override
	public int compare(Object o1, Object o2) {
		
		Student s1 = new Student();
		Student s2 = new Student();
		return s1.getRollNo() - s2.getRollNo();
	}

}
