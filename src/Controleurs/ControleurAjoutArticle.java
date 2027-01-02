package Controleurs;


import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.util.ArrayList;

import Vues.VueAjoutArticle;
import Vues.VueMenu;
import classMetier.Taille;
import classMetier.CatArticle;
import classMetier.Couleur;
import classMetier.EtatArticle;
import leModele.Modele;

public class ControleurAjoutArticle implements ActionListener {
	
	
	//permet a la vue d'acceder au liste qui ce trouve dans le modele 
	public static ArrayList<CatArticle> getCatArticle(){
		return Modele.getCatArticle();
	}
	
	public static ArrayList<Taille> getTaille(){
		return Modele.getTaille();
	}
	
	public static ArrayList<Couleur> getCouleur(){
		return Modele.getLesCouleurs();
	}
	
	public static ArrayList<EtatArticle> getEtat(){
		return Modele.getLesEtatArticle();
	}
	
	//ecoute le bouton de la vue et revoir les infos vers le modele
	
	private VueAjoutArticle vue;
	
	public ControleurAjoutArticle(VueAjoutArticle laVue) {
		this.vue = laVue;
		vue.getValider().addActionListener(this);
	}
	
	
	public void actionPerformed(ActionEvent e) {
		
		//recupere les info de la vue 
		String libelle = vue.getLibelle().trim();  // trim enleve les espace
		String lePrixEnTexte = vue.getPrix().trim().replace(",", "."); //remplace le champs qui est String en double 
		int cat = vue.getCat().getIdCat();
		int laCouleur = vue.getCouleur().getIdCouleur();
		int laTaille = vue.getTaille().getIdTaille();
		int unEtat = vue.getEtat().getIdEtat();
		
		double lePrix = 0;
		try {
			lePrix = Double.parseDouble(lePrixEnTexte);
		} catch (NumberFormatException erreur) {
			JOptionPane.showMessageDialog(vue, "Le prix doit être un nombre");
			
		}
		
		
		if(libelle.isEmpty() || lePrixEnTexte.isEmpty()) {
			JOptionPane.showMessageDialog(vue, "Remplissez le libellé et le prix");
			
		}else {
			if(lePrix <= 0) {
				JOptionPane.showMessageDialog(vue, "Le prix doit être supérieur à 0");
				
			}else {
				//pour revoyé vers la vue + message si l'insertion a etais effectuer
				if (Modele.ajoutArticle(libelle, lePrix, cat, laTaille, laCouleur, unEtat)) {
					JOptionPane.showMessageDialog(vue, "L'article a bien etait ajouter");
				}else {
					JOptionPane.showMessageDialog(vue, "Probleme avec l'insertion de l'article");
				}
			}
		}
		
		
	}
}