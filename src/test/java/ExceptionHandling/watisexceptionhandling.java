package ExceptionHandling;

import java.util.Scanner;

public class watisexceptionhandling {
	
	// what is exception handling ??
	
	// handling the error is called exception handling 
	
	// THROWS error which we wil get in red color 
	// your execution wil be stopped 
	
	
	// try 
	// catch 
	
	public static void add()
	{
		try
		{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the first number");
		
		int a=  s.nextInt();
		
		System.out.println("Enter the second number");
		
		int b = s.nextInt();
		
		int c = a+b ;
		
		System.out.println(c);
		}
		catch (Exception e) {
			System.out.println(e);
		}
		finally
		{
			System.out.println("Enter only number");
		}
	}
	
	
	public static void sub()
	{
		try
		{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the first number");
		
		int a=  s.nextInt();
		
		System.out.println("Enter the second number");
		
		int b = s.nextInt();
		
		int c = a-b ;
		
		System.out.println(c);
		}
		catch (Exception e) {
			System.out.println(e);
		}
		finally
		{
			System.out.println("Enter only number");
		}
	}
	

	public static void main(String[] args) {
		watisexceptionhandling.add();
		watisexceptionhandling.sub();

	}

}
