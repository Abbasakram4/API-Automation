package Encapsulationlearning;

public class ICICI {
	
	public String aadharno = "1212ubiBU31";
	
	public String pano = "VUY1VY12";
	
	public String accno = "12121213";
	
	public String bal = "10000RS";
	

	public static void main(String[] args) {
		RBI r = new RBI();
		ICICI i = new ICICI();
		
		r.setAadharno(i.aadharno);
		
		System.out.println(r.getAadharno());
		
		r.setAccno(i.accno);
		
		System.out.println(r.getAccno());
		
		r.setBala(i.bal);
		
		System.out.println(r.getBala());
		
		r.setPanno(i.pano);
		
		System.out.println(r.getPanno());

	}

}
