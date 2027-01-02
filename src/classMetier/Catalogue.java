package classMetier;

import java.util.ArrayList;
import java.util.Date;

public class Catalogue {
	private String nomCat;
    private String saison;
    private Date dateDebut;
    private Date dateFin;
    private ArrayList<Article> lesArticles = new ArrayList<>();
    
    
    public Catalogue(String leNomCat, String laSaison, Date laDateDebut, Date laDateFin,  ArrayList<Article> desArticles) {
    		this.nomCat = leNomCat;
    		this.saison = laSaison;
    		this.dateDebut = laDateDebut;
    		this.dateFin = laDateFin;
    		this.lesArticles = desArticles;
    }
    
	public String getNomCat() {
		return nomCat;
	}
	
	public void setNomCat(String leNomCat) {
		this.nomCat = leNomCat;
	}
	
	public String getSaison() {
		return this.saison;
	}
	
	public void setSaison(String laSaison) {
		this.saison = laSaison;
	}
	
	public Date getDateDebut() {
		return this.dateDebut;
	}
	
	public void setDateDebut(Date laDateDebut) {
		this.dateDebut = laDateDebut;
	}
	
	public Date getDateFin() {
		return this.dateFin;
	}
	
	public void setDateFin(Date laDateFin) {
		this.dateFin = laDateFin;
	}
	
	public ArrayList<Article> getLesArticles() {
		return this.lesArticles;
	}
	
	public void setLesArticles(ArrayList<Article> desArticles) {
		this.lesArticles = desArticles;
	}

	
	public String toString() {
		return "nomCat=" + nomCat + ", saison=" + saison + ", dateDebut=" + dateDebut + ", dateFin="
				+ dateFin + ".";
	}

	
    
    
    
    
}
