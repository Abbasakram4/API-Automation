package Encapsulationlearning;

public class RBI {
	
	// Private datas are highly secured datas 
	// we cannot access it directly 
	
	// By getter and setter method 
	
	private String aadharno ;
	
	private String panno ;
	
	private String accno ;
	
	private String bala ;

	public String getAadharno() {
		return aadharno;
	}

	public void setAadharno(String aadharno) {
		this.aadharno = aadharno;
	}

	public String getPanno() {
		return panno;
	}

	public void setPanno(String panno) {
		this.panno = panno;
	}

	public String getAccno() {
		return accno;
	}

	public void setAccno(String accno) {
		this.accno = accno;
	}

	public String getBala() {
		return bala;
	}

	public void setBala(String bala) {
		this.bala = bala;
	}
	
	

}
