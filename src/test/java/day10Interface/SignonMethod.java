package day10Interface;

public class SignonMethod implements OfficeRules,Caferules {

	public void wearid() {
		System.out.println("Signn to wear id");
		
	}

	public void dresscode() {
		System.out.println("Signn to follow dresscode");
		
	}

	public void norashdriving() {
		System.out.println("Signn to say no to rash driving");
		
	}

	

	public void maintainclean() {
		System.out.println("Signn to maintainclean");
		
	}

	public void maintainsilence() {
		System.out.println("Signn to maintainsilence");
		
	}
	
	public static void main(String[] args) {
		SignonMethod s =new SignonMethod();
		s.dresscode();
		s.norashdriving();
		s.maintainclean();
		s.maintainsilence();
		s.wearid();

	}
	
	
	// EDUCATION MINISTRY
	// NEET / JEE TRANING 
	// GIVE LEAVES ON SAT AND SUNDY
	
	// GOVERMENT OF EDUCATION
	// MAINTAIN CLEAN SCHOOL 
	// GOOD REL WITH STUDENTS 
	
	// HOLY CROSS MATRIC 


	
}
