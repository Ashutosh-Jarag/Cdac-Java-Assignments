package day9_collections;

import java.util.*;

public class Assignment2 {
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<String> s1 =  new ArrayList<>();
		
//		System.out.print("Enter the number");
//		int n = sc.nextInt();
//		sc.nextLine();
		
		
		for(int i=0; i < 5;i++) {
			System.out.print("Enter the string at "+i+"=");
			String str = sc.nextLine();
			s1.add(str);
		}
		System.out.println("First Display Elemets : ");
		for(String s: s1) {
			System.out.println(s);
		}
		
//		//remove
//		System.out.print("Enter the element to remove");
//		int index = sc.nextInt();
//		
//		if (index>=0 && index <= s1.size() ) {
//			s1.remove(index);			
//		}else {
//			System.out.println("INvlaide");
//		}
//		
//		//display
//		System.out.println("Last Display = ");
//		for(String s: s1) {
//			System.out.println(s);
//		}
		
		System.out.println("size of"+s1.size());
		
		System.out.println("Print using iterator");
		Iterator i1 = s1.iterator();
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}
		
		
		System.out.println("Last to First");
		
		System.out.println("using list iterator :");
		
		ListIterator<String> i2 = s1.listIterator();
		while(i2.hasNext()) {
			i2.next();
		}
		while(i2.hasPrevious()) {
			System.out.println(i2.previous());
			
		}
		
		
		System.out.println("Sort");
		Collections.sort(s1);
		System.out.println("Sorted"+ s1);
		
		
		
		System.out.println("Reversed");
		Collections.reverse(s1);
		System.out.println("Reversed"+ s1);
		
		
		System.out.println("Enter to search:");
		String Search = sc.nextLine();
		if(s1.contains(Search)) {
			System.out.println("Your element "+Search+ "at index "+s1.indexOf(Search));
		}else {
			System.out.println("Invalid");
		}
		
		
		sc.close();	
		
	}

}
