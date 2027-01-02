package classMetier;

public class Taille {
	private int  idTaille;
	private String laTaille;
	
	
	public Taille(int lIdTaille, String uneTaille) {
		this.idTaille = lIdTaille;
		this.laTaille = uneTaille;
	}
	
	
	
	public int getIdTaille() {
		return this.idTaille;
	}



	public void setIdTaille(int lIdTaille) {
		this.idTaille = lIdTaille;
	}
	

	public String getLaTaille() {
		return this.laTaille;
	}
	
	
	public void setLaTaille(String uneTaille) {
		this.laTaille = uneTaille;
	}
	
	
	public String toString() {
		return this.laTaille;
	}

}
