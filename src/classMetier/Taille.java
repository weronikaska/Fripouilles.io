package classMetier;

public class Taille {
	private String laTaille;
	
	
	public Taille(String uneTaille) {
		this.laTaille = uneTaille;
	}
	
	public String getLaTaille() {
		return this.laTaille;
	}
	
	public void setLaTaille(String uneTaille) {
		this.laTaille = uneTaille;
	}
	
	public String toString() {
		return "La taille = "+this.laTaille+ ".";
	}

}
