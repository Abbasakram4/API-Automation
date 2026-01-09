package CollectionLearning;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListLearning {
	
	// List [Interface]
	
	// List is Index based 
	// list we can add duplicates 
	// List can be user defined 
	// We can add any data type which we want 
	// we can increase the size at anywhere at anytime 
	// we can remove the data anyhere and anytime 
	
	// Arraylist [class]
	
	// List is Index based 
		// List can be user defined 
		// We can add any data type which we want 
		// we can increase the size at anywhere at anytime 
		// we can remove the data anyhere and anytime 
	
	public static void arraylistlearing()
	{
		ArrayList<String> names = new ArrayList<String>();
		names.add("Mohamed");
		names.add("Soumya");
		System.out.println(names.size());
		
		names.add("ragavi");
		names.add("navin");
		
		System.out.println(names.size());
		
		names.remove(3);
		System.out.println(names.size());
		
		System.out.println(names.get(2));
		
		for(String a : names)
		{
			System.out.println(a);
		}
		
		ArrayList<String> names1 = new ArrayList<String>();
		System.out.println(names1.size());
		names1.addAll(names);
		System.out.println(names1.size());
		
		ArrayList<Object> anydata = new ArrayList<Object>();

		anydata.add("SASAS");
		anydata.add(1212);
		anydata.add('q');
		anydata.add(true);
		
		for(Object a : anydata)
		{
			System.out.println(a);
		}
		
	}
	
	// linked list [class]

	// there wil be no visible change 
	// there will be pyshical change 
	// linked list use data structure concept 
	// to retrive the data 
	// it will be mili secnd faster than array list 
	
	
	public static void linkedlistlearing()
	{
		LinkedList<String> names = new LinkedList<String>();
		names.add("Mohamed");
		names.add("Soumya");
		System.out.println(names.size());
		
		names.add("ragavi");
		names.add("navin");
		
		System.out.println(names.size());
		
		names.remove(3);
		System.out.println(names.size());
		
		System.out.println(names.get(2));
		
		for(String a : names)
		{
			System.out.println(a);
		}
		
		LinkedList<String> names1 = new LinkedList<String>();
		System.out.println(names1.size());
		names1.addAll(names);
		System.out.println(names1.size());
		
		LinkedList<Object> anydata = new LinkedList<Object>();

		anydata.add("SASAS");
		anydata.add(1212);
		anydata.add('q');
		anydata.add(true);
		
		for(Object a : anydata)
		{
			System.out.println(a);
		}
		
	}
	public static void main(String[] args) {
		
		ListLearning.arraylistlearing();
		ListLearning.linkedlistlearing();
	}

}
