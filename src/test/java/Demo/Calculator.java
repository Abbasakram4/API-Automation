package Demo;

public class Calculator {
	
	// add
	public void add()
	{
		int a = 10 ;
		int b = 20 ;
		int c = a+b;
		System.out.println(c);
	}
	
	public int add1()
	{
		int a = 10 ;
		int b = 20 ;
		int c = a+b;
		return c ;
	}
	
	// sub 
	// mul 
	// div 


	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add();

	}

}
