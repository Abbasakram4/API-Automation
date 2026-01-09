package ExceptionHandling;

import java.util.Scanner;

public class ATM {
	
	public static void withdraw()
	{
		int bal = 100 ;
		
		Scanner s = new Scanner(System.in);

		System.out.println("Enter the amount to be withdraw");

		int with = s.nextInt();
		try
		{
		if(with > bal)
		{
			throw new InsuffExcpetio();
		}
		}
		catch (Exception e) {
			System.out.println(e);
		}
		
	}

	public static void main(String[] args) {
		ATM.withdraw();

	}

}
