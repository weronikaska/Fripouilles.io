import javax.swing.JOptionPane;

import Controleurs.*;
import Vues.*;
import leModele.Modele;

public class Main {

	public static void main(String[] args) {
		
		 Modele.connexion();

	     if (Modele.estConnecte()) {
	    	 new ControleurConnexion(new VueConnexion());
	     }
	     else {
	         JOptionPane.showMessageDialog(null, "Connexion à la base impossible");
	     }

	}

}