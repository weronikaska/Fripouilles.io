package classMetier;

public class CatArticle {
	private int idCat;
	private String libelleCat;
	
	
	public CatArticle(int id, String unLibelle) {
		this.idCat = id;
		this.libelleCat = unLibelle;
	}
	
	
	
	public int getIdCat() {
		return this.idCat;
	}

	public void setIdCat(int id) {
		this.idCat = id;
	}



	public String getLibelleCat() {
		return this.libelleCat;
	}

	public void setLibelleCat(String unLibelleCat) {
		this.libelleCat = unLibelleCat;
	}
	 
	public String toString() {
		return this.libelleCat;
	}
}