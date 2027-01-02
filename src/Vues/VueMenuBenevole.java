package Vues;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Vues.VueAjoutVente;
import Vues.VueAjoutArticle;
import Vues.VueStatVente;


public class VueMenuBenevole extends JPanel {
	
	private JPanel contenu;
	
	//bouton du menu 
	private JButton bene = new JButton("Ajouter un nouveau benevole"); //secrétaire
	
	
	public VueMenuBenevole() {
		this.setLayout(new BorderLayout());

		// Barre de boutons en haut
		JPanel barre = new JPanel(new GridLayout(1, 5));
		
		
		barre.add(bene);
		
		
		
		this.add(barre, BorderLayout.NORTH);

		// Zone centrale
		contenu = new JPanel();
		contenu.add(new JLabel("Gestion des benevoles"));
		this.add(contenu, BorderLayout.CENTER);
	}

	// Change uniquement la zone centrale du panel
	public void afficherPanel(JPanel nouveauPanel) {
		this.remove(contenu);
		contenu = nouveauPanel;
		this.add(contenu, BorderLayout.CENTER);
		this.revalidate();
		this.repaint();
	}
	
	 public JButton getItemBene() {
	        return bene;   
	 }
}
	
	/*public void actionPerformed(ActionEvent e) {
		if(e.getSource() == bene) {
			afficherPanel(new VueAjoutBenevole(this));
		}
		
	}*/
	
