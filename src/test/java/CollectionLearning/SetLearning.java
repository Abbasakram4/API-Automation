package CollectionLearning;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class SetLearning {
	
	// Set [Interface]
	// Set will not allow duplicates to be saved 
	// If you add duplicates also it will not throe erro r
	// instead it will be excluded 
	// No index based 
	// you cannot traditona for loop [ no index based]
	// there wil be no get method in set 
	// no insertion order 
	
		// Hashset [class]
	
	// Set will not allow duplicates to be saved 
		// If you add duplicates also it will not throe erro r
		// instead it will be excluded 
		// No index based 
		// you cannot traditona for loop [ no index based]
		// there wil be no get method in set 
		// no insertion order 
	
	public static void hashsetlearning()
	{
		HashSet<String> names = new HashSet<String>();
		
		names.add("Mohamed");
		names.add("Soumya");
		names.add("ragavi");
		names.add("navin");
		names.add("Nivaan");
		names.add("Jones");
		names.add("Sampath");
		names.add("Sampath");
		
		System.out.println(names.size());
		
		names.remove("Sampath");
		
		System.out.println(names.size());
		
		names.add("Sampath");
		
		for(String a : names)
		{
			System.out.println(a);
		}
		
	}
	
		// linkedhashset [class]
	
	// Set will not allow duplicates to be saved 
			// If you add duplicates also it will not throe erro r
			// instead it will be excluded 
			// No index based 
			// you cannot traditona for loop [ no index based]
			// there wil be no get method in set 
			//  insertion order is maintained

	public static void linkedhashsetlearning()
	{
		LinkedHashSet<String> names = new LinkedHashSet<String>();
		
		names.add("Mohamed");
		names.add("Soumya");
		names.add("ragavi");
		names.add("navin");
		names.add("Nivaan");
		names.add("Jones");
		names.add("Sampath");
		names.add("Sampath");
		
		System.out.println(names.size());
		
		names.remove("Sampath");
		
		System.out.println(names.size());
		
		names.add("Sampath");
		
		for(String a : names)
		{
			System.out.println(a);
		}
		
	}
	
	
	
	public static void main(String[] args) {
		SetLearning.hashsetlearning();
		
		System.out.println("**********");
		SetLearning.linkedhashsetlearning();

	}

}
