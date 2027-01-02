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


public class VueMenuCatalogue extends JPanel implements ActionListener {
	
	private JPanel contenu;
	
	//bouton du menu 
	private JButton affCat = new JButton("Afficher le catalogue");//secrétaire , benevole et Maire
	private JButton HistCat = new JButton("Historique du catalogue"); //secrétaire
	
	
	public VueMenuCatalogue() {
		this.setLayout(new BorderLayout());

		// Barre de boutons en haut
		JPanel barre = new JPanel(new GridLayout(1, 5));
		
		
		barre.add(affCat);
		barre.add(HistCat);
		
		
		affCat.addActionListener(this);
		HistCat.addActionListener(this);
		
		this.add(barre, BorderLayout.NORTH);

		// Zone centrale
		contenu = new JPanel();
		contenu.add(new JLabel("Affichage des catalogues"));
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
	
	
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == affCat) {
			afficherPanel(new VueCatalogue(this));
		}else {
			if(e.getSource() == HistCat) {
				afficherPanel(new VueHistoriqueCatalogue(this));
			}
		}
		
	}
	
}