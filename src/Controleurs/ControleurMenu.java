package Controleurs;

import Vues.*;
import leModele.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;


public class ControleurMenu implements ActionListener {

    private VueMenu laVue;

    public ControleurMenu(VueMenu uneVue) {

        this.laVue = uneVue;

    }

    
    // EQUIVALENT DE IF ELSE AVEC SWITCH POUR 1 CONTROLEUR D AFFICHAGE DE TOUTES LES VUES 
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();
        
        /*
        switch(source) {
        	case "connexion":
        		
        		new ControleurConnexion(new VueConnexion());
        		
        		break;
        		
        		
    		case "catalogue":

    			
    		
        }


        if (source == laVue.getBoutonMarques()) {
            new ControleurMenu(new VueMenu());
        }
        else {
        	if (source == laVue.getBoutonModeles()) {
        		new ControleurModeleVoiture(new VueModeleVoiture());
        	}
        	else {
        		if (source == laVue.getBoutonVoitures()) {
        			new ControleurVoiture(new VueVoiture());
        		}
        		else {
        			if (source == laVue.getBoutonAgences()) {
        				new ControleurAgence(new VueAgence());
        			}
        		}
        	}
        }
        */
    }

	

    // AGIT COMME LE MAIN POUR PERMETTRE L'AFFICHAGE DE LA VUE ET DU MODELE EN MEME TEMPS + VERIF CONNECTION BDD ET DRIVER
    /*
    public static void main(String[] args) {
     

       

        if (Modele.connexion();) {
            new ControleurMenu(new VueMenu());
        }
        else {
            JOptionPane.showMessageDialog(null, "Connexion à la base impossible");
        }

    }
    */
}
