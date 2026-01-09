package AccessModifers;

public class WhatisAccessModifiers {
	
	
	// What is access modifiers 
	// to protect ur datas and methods 
	// we are having access modifers 
	
	// public - A mobile phone without lock key 
	// Anyone can use at any where 
	
	public void pubmethod()
	{
		System.out.println("Public method");
	}
	
	// default - method can be used withn the package 
	// not outside the pacakge 
	void defmetho()
	{
		System.out.println("Default access");
	}
	 
	// protected method can be used withn the package 
	// not outside the pacakge 
	
	protected void protmethd()
	{
		System.out.println("Protected method");
	}

	// final 
	// We cannot oveerride 
	
	public int a= 10 ;
	final int b = 20 ;
	
	// private - U will be learning in encapsulation concept 
	

	public static void main(String[] args) {
		WhatisAccessModifiers w = new WhatisAccessModifiers();
		w.pubmethod();
		w.defmetho();
		w.protmethd();
		System.out.println(w.a);
		w.a = 1000 ;
		System.out.println(w.a);
		//w.b = 2000 ;
		

	}

}
