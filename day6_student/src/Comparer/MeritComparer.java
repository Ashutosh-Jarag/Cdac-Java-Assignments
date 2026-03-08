package Comparer;


import data.*;
public class MeritComparer implements Comparer{

	@Override
	public int compare(Object o1, Object o2) {
		Student s1 =  new Student();
		Student s2 = new Student();
		
		
		return Double.compare(s2.getMarks(), s1.getMarks());
	}
	

}
