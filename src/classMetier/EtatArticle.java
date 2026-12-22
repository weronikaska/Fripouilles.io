package classMetier;

public class EtatArticle {
private String lEtat;
	
	public EtatArticle(String unEtat) {
		this.lEtat = unEtat;
	}
	
	public String getEtatArticle() {
		return this.lEtat;
	}
	
	public void setEtatArticle(String unEtat) {
		this.lEtat = unEtat;
	}
	
	public String toString() {
		return "L'etat = "+this.lEtat+".";
	}
}