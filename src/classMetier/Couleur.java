package classMetier;

public class Couleur {
	private String laCouleur;
	
	
	public Couleur(String uneCouleur) {
		this.laCouleur = uneCouleur;
	}
	
	public String getLaCouleur() {
		return this.laCouleur;
	}
	
	public void setLaCouleur(String uneCouleur) {
		this.laCouleur = uneCouleur;
	}
	
	
	public String tostring() {
		return "la couleur = "+ this.laCouleur + ".";
	}
}