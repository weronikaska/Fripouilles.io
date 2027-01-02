package classMetier;

public abstract class Article {
	private String libelle;
	private float prix;
	private CatArticle laCat;
	private Taille laTaille;
	private Couleur laCouleur;
	private EtatArticle lEtat;
	
	
	public Article(String leLibelle, float lePrix, Taille uneTaille, Couleur uneCouleur, EtatArticle unEtat, CatArticle uneCat, float unPrix ) {
		this.libelle = leLibelle;
		this.prix = lePrix;
		this.laTaille = uneTaille;
		this.laCouleur = uneCouleur;
		this.lEtat = unEtat;
		this.laCat = uneCat;
		this.prix = unPrix;	
	}
	

	
	public String getLibelle() {
		return this.libelle;
	}


	public void setLibelle(String leLibelle) {
		this.libelle = leLibelle;
	}



	public float getPrix() {
		return this.prix;
	}



	public void setPrix(float lePrix) {
		this.prix = lePrix;
	}



	public Taille getLaTaille() {
		return this.laTaille;
	}
	
	
	public void setLaTaille(Taille uneTaille) {
		this.laTaille = uneTaille;
	}
	
	
	public Couleur getLaCouleur() {
		return this.laCouleur;
	}
	
	public void setLaCouleur(Couleur uneCouleur) {
		this.laCouleur = uneCouleur;
	}
	
	
	public EtatArticle getlEtat() {
		return this.lEtat;
	}
	
	public void setlEtat(EtatArticle unEtat) {
		this.lEtat = unEtat;
	}
	
	
	public CatArticle getLaCat() {
		return this.laCat;
	}
	
	public void setLaCat(CatArticle uneCat) {
		this.laCat = uneCat;
	}


	
	
	public String toString() {
		return "libelle=" + libelle + ", prix=" + prix + ", laCat=" + laCat + ", laTaille=" + laTaille
				+ ", laCouleur=" + laCouleur + ", lEtat=" + lEtat + ".";
	}
	
	
	
	
}}