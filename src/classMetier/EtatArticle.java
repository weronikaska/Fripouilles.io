package classMetier;

public class EtatArticle {
	private int idEtat;
	private String lEtat;
	
	public EtatArticle(int unIdEtat, String unEtat) {
		this.idEtat = unIdEtat;
		this.lEtat = unEtat;
	}
	
	
	
	public int getIdEtat() {
		return this.idEtat;
	}

	public void setIdEtat(int unIdEtat) {
		this.idEtat = unIdEtat;
	}



	public String getEtatArticle() {
		return this.lEtat;
	}
	
	public void setEtatArticle(String unEtat) {
		this.lEtat = unEtat;
	}
	
	public String toString() {
		return this.lEtat;
	}
}