package day9_collections;

import java.util.*;

public class assignment1 {
	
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
		
		//remove
		System.out.print("Enter the element to remove");
		int index = sc.nextInt();
		
		if (index>=0 && index <= s1.size() ) {
			s1.remove(index);			
		}else {
			System.out.println("INvlaide");
		}
		
		//display
		System.out.println("Last Display = ");
		for(String s: s1) {
			System.out.println(s);
		}
		sc.close();	
		
	}

}
