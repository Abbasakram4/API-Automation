package Base;

import java.util.ArrayList;

public class reversewords {
	public static void main(String[] args) {
		
		
		String text = "My name is navin and i am from bangalore";
		
		String[] a = text.split(" ");
		
		String p ;
	
		ArrayList<Character> c = new ArrayList<Character>();
		
		for(String e : a)
		{
			int i = e.length() -1 ;
			
			for(int q  =i  ; q>=0 ;q--)
			{
				char c1 = e.charAt(q);
				c.add(c1);
			}
			
		
		}
 
System.out.println(c);
	}
}
