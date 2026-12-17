package classMetier;

public class CatVetement {
	
	private String libelleCat;
	
	
	public CatVetement(String unLibelle) {
		this.libelleCat = unLibelle;
	}
	
	public String getLibelleCat() {
		return this.libelleCat;
	}

	public void setLibelleCat(String unLibelleCat) {
		this.libelleCat = unLibelleCat;
	}
	 
	public String toString() {
		return "la categorie = "+this.libelleCat+ ".";
	}
}
