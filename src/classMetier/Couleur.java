package classMetier;

public class Couleur {
	private int idCouleur;
	private String laCouleur;
	
	
	public Couleur( int lIdCouleur, String uneCouleur) {
		this.idCouleur = lIdCouleur;
		this.laCouleur = uneCouleur;
	}
	
	
	
	public int getIdCouleur() {
		return this.idCouleur;
	}



	public void setIdCouleur(int lIdCouleur) {
		this.idCouleur = lIdCouleur;
	}



	public String getLaCouleur() {
		return this.laCouleur;
	}
	
	public void setLaCouleur(String uneCouleur) {
		this.laCouleur = uneCouleur;
	}
	
	
	public String toString() {
	    return this.getLaCouleur();
	}
}