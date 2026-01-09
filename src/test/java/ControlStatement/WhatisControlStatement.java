package ControlStatement;

import java.util.Scanner;

public class WhatisControlStatement {
	
	//if
	// elseif 
	// else if
	// else 
	
	
	public static void amazonpay()
	{
		Scanner s = new Scanner(System.in);

		System.out.println("Enter the payment mode");
		
		String pay = s.nextLine();
		
		if(pay.equalsIgnoreCase("gpay"))
		{
			System.out.println("Gpay opens");
		}
		else if(pay.equalsIgnoreCase("upi"))
		{
			System.out.println("UPI opens");
		}
		else if(pay.equalsIgnoreCase("dc"))
		{
			System.out.println("debit card options");
		}
		else if(pay.equalsIgnoreCase("cc"))
		{
			System.out.println("credit card options");
		}
		else if(pay.equalsIgnoreCase("cod"))
		{
			System.out.println("cash on delivery");
		}
		else
		{
			System.out.println("Payment failed");
		}
	}

	public static void main(String[] args) {
		
		WhatisControlStatement.amazonpay();

	}

}
