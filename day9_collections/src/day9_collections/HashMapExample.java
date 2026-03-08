package day9_collections;
import java.util.*;
import java.util.Map.Entry;


public class HashMapExample {
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
		map.put(12, "amey");
		map.put(13, "pratik");
		
		
		System.out.println(map);
		
		
		System.out.println(13);
		
		
		Set<Entry<Integer, String>> set = map.entrySet();
		Iterator<Entry<Integer, String>> it = set.iterator();
		while(it.hasNext()) {
			Entry<Integer, String> entry = it.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
		System.out.println("***************");
		for(Entry<Integer, String> entry : set) {
			System.out.println(entry);
		}
		
		
	}

}
