package classMetier;

public class Article {
	private Taille laTaille;
	private Couleur laCouleur;
	private EtatArticle lEtat;
	private CatArticle laCat;
	private Catalogue leCatalogue;
	private float prix;
	
	
	public Article(Taille uneTaille, Couleur uneCouleur, EtatArticle unEtat, CatArticle uneCat, Catalogue unCatalogue, float unPrix ) {
		this.laTaille = uneTaille;
		this.laCouleur = uneCouleur;
		this.lEtat = unEtat;
		this.laCat = uneCat;
		this.leCatalogue = unCatalogue;
		this.prix = unPrix;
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
	
	public Catalogue getLeCatalogue() {
		return this.leCatalogue;
	}
	
	public void setLeCatalogue(Catalogue unCatalogue) {
		this.leCatalogue = unCatalogue;
	}
	
	
}