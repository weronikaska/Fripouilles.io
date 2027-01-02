package Vues;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import Vues.VueAjoutVente;
import Vues.VueAjoutArticle;
import Vues.VueStatVente;


public class VueMenuArticleVente extends JPanel {
	
	private JPanel contenu;
	
	//bouton du menu 
	private JButton nouvVente = new JButton("Nouvelle vente");//secrétaire
	private JButton nouvArt = new JButton("Nouveau article"); //benevole
	private JButton statVente = new JButton("Statistique des vente");// Maire
	
	public VueMenuArticleVente() {
		this.setLayout(new BorderLayout());

		// Barre de boutons en haut
		JPanel barre = new JPanel(new GridLayout(1, 5));
		
		
        
		
		barre.add(nouvVente);
		barre.add(nouvArt);
		barre.add(statVente);
		
		/*nouvVente.addActionListener(this);
		nouvArt.addActionListener(this);
		statVente.addActionListener(this);*/
		this.add(barre, BorderLayout.NORTH);

		// Zone centrale
		contenu = new JPanel();
		contenu.add(new JLabel("Gestion d'article et vente"));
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
	
	
	public JButton getItemAjoutArticle() {
        return nouvArt;   
    }
    
    public JButton getItemNouvVenteV() {
        return nouvVente;   
    }
    
    public JButton getItemStatVente() {
        return statVente;   
    }
	
	
	
}
