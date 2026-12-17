package Controleurs;

import Vues.*;
import leModele.Modele;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class ControleurConnexion implements ActionListener {

	VueConnexion vue;
	
    public ControleurConnexion(VueConnexion uneVue) {
        
    	this.vue = uneVue;
    	
    	vue.getConnexionBouton().addActionListener(this);

    }
    
    public void actionPerformed(ActionEvent e) {
		
		// APPEL DU MODELE POUR RECUPERATION MDP ET NOM UTILISATEUR POUR COMPARAISON
		Object source = e.getSource();
		String user = null;
		String MDP;
    	
		if(source == vue.getConnexionBouton())
			user = vue.getUser().getText();
			MDP = new String(vue.getMDP().getPassword()); 
			//le new string dans le string MDP permet de transformer le motdepasse en string sinon, 
			//il peut pas etre mis dans un strign car c'est un char
			
			
			// MODIFICATION IF AVEC INFO DU MODELE / DE LA BDD
			if (Modele.verifUser(user, MDP)) {
				//this.ControleurConnexion = new ControleurMenu(/* A COMPLETER */);
				System.out.println("Correcte");
			}
			else {
				JOptionPane.showMessageDialog(null,"Identifiants incorrectes, veuillez réessayer");
			}
			
	}
    
}