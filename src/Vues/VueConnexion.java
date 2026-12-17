package Vues;

import Controleurs.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class VueConnexion extends JFrame {
	

	private static final long serialVersionUID = 1L;
	private JTextField utilisateur;
	private JPasswordField motDePasse;
	private JButton boutonConnexion;
	private JPanel panel;


	public VueConnexion() {
		
		this.setTitle("Site Fripouille");

        this.setSize(400, 350);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel = new JPanel(new GridLayout(4, 2, 10, 10)); //organisation en forme de grille -> 4lignes , 2 colonnes, 10 pixels d'espaces horizontal et verticale
		
		panel.add(new JLabel("Utilisateur :")); 
		
		utilisateur = new JTextField();
		
		panel.add(utilisateur);
		
		
		panel.add(new JLabel("Mot de Passe :"));
		
		motDePasse = new JPasswordField();
		
		panel.add(motDePasse);
		
		
		this.boutonConnexion = new JButton("Connexion");
		
		panel.add(new JLabel());
		
		panel.add(boutonConnexion);
		
		this.add(panel);
		
		setVisible(true); 
		
	}

	public void suppressionVue() {
		setVisible(false);
	}
	
	public JButton getConnexionBouton() {
		return this.boutonConnexion;
	}
	
	public JTextField getUser() {
		return this.utilisateur;
	}
	
	public JPasswordField getMDP() {
		return this.motDePasse;
	}
	
}