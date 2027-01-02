package Vues;
import javax.swing.*;

import Controleurs.ControleurAjoutArticle;
import classMetier.CatArticle;
import classMetier.Couleur;
import classMetier.EtatArticle;
import classMetier.Taille;

import java.awt.*;
import java.awt.FlowLayout;

public class VueAjoutArticle extends JPanel {
	
	private JTextField libelle;
	private JTextField prix;
    private JComboBox <CatArticle> listeCat;
    private JComboBox <Taille> listeTaille;
    private JComboBox <Couleur> listeCouleur;
    private JComboBox<EtatArticle> listeEtat; 
    private JButton boutonValider;
	
	public VueAjoutArticle (VueMenuArticleVente menu) {
		this.setLayout(new FlowLayout());
		
		
		//-------libelle de l'article------------
		this.add(new JLabel("Libelle : "));
		libelle = new JTextField(10);
		this.add(libelle);
		
		//-------le prix de l'article------------
		this.add(new JLabel("Prix : "));
		prix = new JTextField(10);
		this.add(prix);
		
		//-------liste deroulante des categorie pour l'article------------
		listeCat = new JComboBox<>();
		for(CatArticle uneCat : ControleurAjoutArticle.getCatArticle()) {
			listeCat.addItem(uneCat);
		}
		
		//-------liste deroulante des taille pour l'article------------
		listeTaille = new JComboBox<>();
		for(Taille uneTaille : ControleurAjoutArticle.getTaille()) {
			listeTaille.addItem(uneTaille);
		}
		
		//-------liste deroulante des couleur pour l'article------------
		listeCouleur = new JComboBox<>();
		for(Couleur uneCouleur : ControleurAjoutArticle.getCouleur()) {
			listeCouleur.addItem(uneCouleur);
		}
		
		//-------liste deroulante des etats pour l'article------------
		listeEtat = new JComboBox<>();
		for(EtatArticle unEtat : ControleurAjoutArticle.getEtat()) {
			listeEtat.addItem(unEtat);
		}
		
		//affiche les boutons
		this.add(listeCat);
		this.add(listeTaille);
		this.add(listeCouleur);
		this.add(listeEtat);
		
		//le boutton Valider
		this.boutonValider = new JButton("Valider");
		this.add(boutonValider);
		setVisible(true);
	}
	
	
	public JButton getValider() {
		return this.boutonValider;
	}
	
	public String getLibelle() {
		return this.libelle.getText();
	}
	
	public String getPrix() {
		return this.prix.getText();
	}
	
	public CatArticle getCat() {
		return (CatArticle) listeCat.getSelectedItem();
	}
	
	public Couleur getCouleur() {
		return (Couleur) listeCouleur.getSelectedItem();
	}
	
	public Taille getTaille() {
		return (Taille) listeTaille.getSelectedItem();
	}
	
	public EtatArticle getEtat() {
		return (EtatArticle) listeEtat.getSelectedItem();
	}

}
