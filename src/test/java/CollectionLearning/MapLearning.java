package CollectionLearning;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class MapLearning {
	// Map [Interface]
	// to store the pair of data we wil be using 
	// Map 
	
	// Key - acts like a set 
	// Values - acts like list 
	
	
	// Hashmap [class]

	// Key - acts like a set 
	// Values - acts like list 
	// insertion order is not maintianed
	
	public static void hashmaplearnig()
	{
		HashMap<String, Integer> stud = new HashMap<String, Integer>();
		stud.put("Tamil", 90);
		stud.put("English", 80);
		stud.put("Social", 89);
		stud.put("Science", 92);
		stud.put("Maths", 93);
		stud.put("Gegraphy", 91);
		stud.put("Chemistrt", 72);
		stud.put("Physics", 74);
		
		System.out.println(stud.size());
		
		System.out.println(stud.get("Physics"));
		
		for(String a : stud.keySet())
		{
			System.out.println(a+" "+stud.get(a));
		}
		
		stud.replace("Physics", 90);
		
		System.out.println(stud.get("Physics"));
		HashMap<String, Integer> stud1 = new HashMap<String, Integer>();
		System.out.println(stud1.size());
		
		stud1.putAll(stud);
		
		System.out.println(stud1.size());
	}
	
	
	// linkedhashmap [class]
	// Key - acts like a set 
		// Values - acts like list 
		// insertion order is  maintianed
	
	
	public static void linkedhashmaplearnig()
	{
		LinkedHashMap<String, Integer> stud = new LinkedHashMap<String, Integer>();
		stud.put("Tamil", 90);
		stud.put("English", 80);
		stud.put("Social", 89);
		stud.put("Science", 92);
		stud.put("Maths", 93);
		stud.put("Gegraphy", 91);
		stud.put("Chemistrt", 72);
		stud.put("Physics", 74);
		
		System.out.println(stud.size());
		
		System.out.println(stud.get("Physics"));
		
		for(String a : stud.keySet())
		{
			System.out.println(a+" "+stud.get(a));
		}
		
		stud.replace("Physics", 90);
		
		System.out.println(stud.get("Physics"));
		LinkedHashMap<String, Integer> stud1 = new LinkedHashMap<String, Integer>();
		System.out.println(stud1.size());
		
		stud1.putAll(stud);
		
		System.out.println(stud1.size());
	}
	

	public static void main(String[] args) {
		
		MapLearning.hashmaplearnig();
		
		System.out.println("*****************");
		
		MapLearning.linkedhashmaplearnig();

	}

}
